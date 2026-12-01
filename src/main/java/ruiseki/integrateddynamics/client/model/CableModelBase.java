package ruiseki.integrateddynamics.client.model;

import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.concurrent.TimeUnit;

import net.minecraft.client.Minecraft;
import net.minecraft.util.IIcon;
import net.minecraftforge.client.ForgeHooksClient;
import net.minecraftforge.common.util.ForgeDirection;

import org.apache.commons.lang3.tuple.Triple;
import org.joml.Matrix4f;
import org.joml.Vector3d;
import org.joml.Vector3f;
import org.joml.Vector4f;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import com.google.common.collect.Lists;
import com.gtnewhorizon.gtnhlib.client.model.BakedModelQuadContext;
import com.gtnewhorizon.gtnhlib.client.model.baked.BakedModel;
import com.gtnewhorizon.gtnhlib.client.model.loading.ModelDeserializer;
import com.gtnewhorizon.gtnhlib.client.renderer.cel.model.quad.ModelQuad;
import com.gtnewhorizon.gtnhlib.client.renderer.cel.model.quad.ModelQuadView;
import com.gtnewhorizon.gtnhlib.client.renderer.cel.model.quad.properties.ModelQuadFacing;

import ruiseki.integrateddynamics.GeneralConfig;
import ruiseki.integrateddynamics.Reference;
import ruiseki.integrateddynamics.api.part.PartRenderPosition;
import ruiseki.okcore.block.state.IBlockState;
import ruiseki.okcore.client.model.ModelRegistry;
import ruiseki.okcore.client.model.dynamic.DelegatingDynamicItemAndBlockModel;
import ruiseki.okcore.helper.ModelQuadHelpers;

/**
 * A base dynamic model for cables.
 *
 * @author rubensworks
 */
public abstract class CableModelBase extends DelegatingDynamicItemAndBlockModel {

    private static final Cache<Triple<IRenderState, ModelQuadFacing, Integer>, List<ModelQuadView>> CACHE_QUADS = CacheBuilder
        .newBuilder()
        .expireAfterAccess(1, TimeUnit.MINUTES)
        .build();

    private static final int RADIUS = 4;
    private static final int TEXTURE_SIZE = 16;

    private static final int LENGTH_CONNECTION = (TEXTURE_SIZE - RADIUS) / 2;
    private static final int LENGTH_CONNECTION_LIMITED = 1;
    private static final int INV_LENGTH_CONNECTION = TEXTURE_SIZE - LENGTH_CONNECTION;
    public static final float MIN = (float) LENGTH_CONNECTION / (float) TEXTURE_SIZE;
    public static final float MAX = 1.0F - MIN;
    private static final PartRenderPosition CABLE_RENDERPOSITION = new PartRenderPosition(
        -1,
        (((float) TEXTURE_SIZE - (float) RADIUS) / 2 / (float) TEXTURE_SIZE),
        (float) RADIUS / (float) TEXTURE_SIZE,
        (float) RADIUS / (float) TEXTURE_SIZE);

    private final float[][][] quadVertexes = makeQuadVertexes(MIN, MAX, 1.00F);

    protected CableModelBase() {
        super();
    }

    protected CableModelBase(BakedModelQuadContext.World context) {
        super(context);
    }

    protected CableModelBase(BakedModelQuadContext.Item context) {
        super(context);
    }

    protected static float[][][] makeQuadVertexes(float min, float max, float length) {
        return new float[][][] { { { min, length, min }, { max, length, min }, { max, max, min }, { min, max, min }, },
            { { min, max, min }, { min, max, max }, { min, length, max }, { min, length, min }, },
            { { min, max, max }, { max, max, max }, { max, length, max }, { min, length, max }, },
            { { max, length, min }, { max, length, max }, { max, max, max }, { max, max, min }, } };
    }

    private ForgeDirection getSideFromVecs(Vector3d a, Vector3d b, Vector3d c) {
        int dir = a.y == b.y && b.y == c.y ? 0 : (a.x == b.x && b.x == c.x ? 2 : 4);
        if (dir == 0) {
            dir += (c.y >= 0.5) ? 1 : 0;
        } else if (dir == 2) {
            dir += (c.x >= 0.5) ? 1 : 0;
        } else if (dir == 4) {
            dir += (c.z >= 0.5) ? 1 : 0;
        }
        return ForgeDirection.getOrientation(dir);
    }

    public List<ModelQuadView> getFacadeQuads(IBlockState blockState, ForgeDirection side,
        PartRenderPosition partRenderPosition, BakedModelQuadContext context) {
        Random rand = new Random();
        List<ModelQuadView> ret = Lists.newLinkedList();
        BakedModel model = ModelRegistry.getBakedModel(blockState);
        ModelQuadView originalQuad = model.getQuads(context)
            .getFirst();
        if (partRenderPosition == PartRenderPosition.NONE) {
            addFacadeQuad(ret, originalQuad, 0, 0, 1f, 1f, side);
        } else {
            float w = partRenderPosition.getWidthFactorSide();
            float h = partRenderPosition.getHeightFactorSide();
            float u0 = 0f;
            float v0 = 0f;
            float u1 = (1f - w) / 2;
            float v1 = (1f - h) / 2;
            float u2 = u1 + w;
            float v2 = v1 + h;
            float u3 = 1f;
            float v3 = 1f;
            /*
             * We render the following eight boxes, excluding the part box in the middle.
             * -------
             * |1|2|3|
             * -------
             * |4|P|5|
             * -------
             * |6|7|8|
             * -------
             */
            addFacadeQuad(ret, originalQuad, u0, v0, u1, v1, side); // 1
            addFacadeQuad(ret, originalQuad, u1, v0, u2, v1, side); // 2
            addFacadeQuad(ret, originalQuad, u2, v0, u3, v1, side); // 3
            addFacadeQuad(ret, originalQuad, u0, v1, u1, v2, side); // 4
            addFacadeQuad(ret, originalQuad, u2, v1, u3, v2, side); // 5
            addFacadeQuad(ret, originalQuad, u0, v2, u1, v3, side); // 6
            addFacadeQuad(ret, originalQuad, u1, v2, u2, v3, side); // 7
            addFacadeQuad(ret, originalQuad, u2, v2, u3, v3, side); // 8
        }
        return ret;
    }

    private void addFacadeQuad(List<ModelQuadView> quads, ModelQuadView originalQuad, float u0, float v0, float u1,
        float v1, ForgeDirection side) {
        Vector3f from = new Vector3f(u0, v0, 0.0F);
        Vector3f to = new Vector3f(u1, v1, 0.0F);
        Vector4f uv = new Vector4f((1.0F - u1) * 16.0F, (1.0F - v1) * 16.0F, (1.0F - u0) * 16.0F, (1.0F - v0) * 16.0F);
        ModelDeserializer.ModelElement.Face face = new ModelDeserializer.ModelElement.Face(
            ForgeDirection.NORTH,
            uv,
            "",
            ForgeDirection.UNKNOWN,
            0,
            -1);
        Matrix4f modelRotation = getFacadeRotation(side);
        boolean UV_LOCKED = true;
        boolean APPLY_SHADING = true;
        quads.add(
            ModelQuadHelpers.makeBakedQuad(
                from,
                to,
                face,
                (IIcon) originalQuad.celeritas$getSprite(),
                modelRotation,
                null,
                UV_LOCKED,
                APPLY_SHADING,
                true));
    }

    private Matrix4f getFacadeRotation(ForgeDirection side) {
        Matrix4f rotation = new Matrix4f();
        switch (side) {
            case DOWN -> rotation.rotateX((float) Math.PI);
            case NORTH -> rotation.rotateY((float) Math.PI);
            case SOUTH -> {}
            case WEST -> rotation.rotateY(((float) Math.PI / 2F));
            case EAST -> rotation.rotateY((-(float) Math.PI / 2F));
            case UP -> rotation.rotateX((-(float) Math.PI / 2F));
            default -> throw new IllegalArgumentException("Unsupported facade side: " + String.valueOf(side));
        }

        return rotation;
    }

    protected abstract boolean isRealCable();

    protected abstract Optional<IBlockState> getFacade();

    protected abstract boolean isConnected(ForgeDirection side);

    protected abstract boolean hasPart(ForgeDirection side);

    protected abstract PartRenderPosition getPartRenderPosition(ForgeDirection side);

    protected abstract boolean shouldRenderParts();

    protected abstract BakedModel getPartModel(ForgeDirection side);

    protected abstract IRenderState getRenderState();

    @Override
    protected List<ModelQuadView> getGeneralQuads(BakedModelQuadContext context) {
        Triple<IRenderState, ModelQuadFacing, Integer> cacheKey = null;
        List<ModelQuadView> cachedQuads = null;
        if (GeneralConfig.cacheCableModels && !this.isItemStack()) {
            IRenderState renderState = this.getRenderState();
            if (renderState != null) {
                cacheKey = Triple.of(renderState, this.facing, ForgeHooksClient.getWorldRenderPass());
                cachedQuads = CACHE_QUADS.getIfPresent(cacheKey);
            }
        }
        if (cachedQuads == null) {
            List<ModelQuadView> ret = Lists.newLinkedList();
            IIcon texture = this.getParticle(context);
            Optional<IBlockState> blockStateHolder = getFacade();
            boolean renderCable = this.isItemStack()
                || (isRealCable() && ForgeHooksClient.getWorldRenderPass() == 0 && !blockStateHolder.isPresent());
            for (ModelQuadFacing side : ModelQuadFacing.DIRECTIONS) {
                ForgeDirection direction = side.toForgeDir();
                boolean isConnected = this.isItemStack()
                    ? direction == ForgeDirection.EAST || direction == ForgeDirection.WEST
                    : isConnected(direction);
                boolean hasPart = !this.isItemStack() && this.hasPart(direction);
                if (hasPart && this.shouldRenderParts()) {
                    try {
                        ret.addAll(getPartModel(direction).getQuads(context));
                    } catch (Exception e) {
                        // Skip rendering this part, could occur when the player is still logging in.
                    }
                }
                if (renderCable) {
                    if (isConnected || hasPart) {
                        int i = 0;
                        float[][][] quadVertexes = this.quadVertexes;
                        if (hasPart) {
                            PartRenderPosition partRenderPosition = this.getPartRenderPosition(direction);
                            float depthFactor = partRenderPosition == PartRenderPosition.NONE ? 0F
                                : partRenderPosition.getDepthFactor();
                            quadVertexes = makeQuadVertexes(MIN, MAX, 1F - depthFactor);
                        }
                        for (float[][] v : quadVertexes) {
                            Vector3d v1 = rotate(new Vector3d(v[0][0] - .5, v[0][1] - .5, v[0][2] - .5), direction)
                                .add(.5, .5, .5);
                            Vector3d v2 = rotate(new Vector3d(v[1][0] - .5, v[1][1] - .5, v[1][2] - .5), direction)
                                .add(.5, .5, .5);
                            Vector3d v3 = rotate(new Vector3d(v[2][0] - .5, v[2][1] - .5, v[2][2] - .5), direction)
                                .add(.5, .5, .5);
                            Vector3d v4 = rotate(new Vector3d(v[3][0] - .5, v[3][1] - .5, v[3][2] - .5), direction)
                                .add(.5, .5, .5);
                            ForgeDirection realSide = getSideFromVecs(v1, v2, v3);

                            boolean invert = i == 2 || i == 1;
                            int length = hasPart ? LENGTH_CONNECTION_LIMITED : LENGTH_CONNECTION;

                            ModelQuad quad = new ModelQuad();

                            vertexToQuad(quad, 0, v1, texture, LENGTH_CONNECTION, invert ? length : 0, -1);
                            vertexToQuad(quad, 1, v2, texture, INV_LENGTH_CONNECTION, invert ? length : 0, -1);
                            vertexToQuad(quad, 2, v3, texture, INV_LENGTH_CONNECTION, invert ? 0 : length, -1);
                            vertexToQuad(quad, 3, v4, texture, LENGTH_CONNECTION, invert ? 0 : length, -1);

                            quad.setColorIndex(-1);
                            quad.setSprite(texture);
                            quad.setLightFace(ModelQuadFacing.fromForgeDir(realSide));
                            quad.setDirectionalShading(true);
                            quad.setHasAmbientOcclusion(true);

                            int normal = ModelQuadFacing.fromForgeDir(realSide)
                                .getPackedNormal();
                            for (int vertex = 0; vertex < 4; vertex++) {
                                quad.setForgeNormal(vertex, normal);
                            }

                            i++;
                            ret.add(quad);
                        }
                    } else {
                        addBakedQuad(ret, MIN, MAX, MIN, MAX, MAX, texture, direction);
                    }
                }
            }

            if (blockStateHolder.isPresent() && this.shouldRenderParts()) {
                for (ForgeDirection side : ForgeDirection.VALID_DIRECTIONS) {
                    boolean isConnected = this.isItemStack()
                        ? side == ForgeDirection.EAST || side == ForgeDirection.WEST
                        : isConnected(side);
                    PartRenderPosition partRenderPosition = PartRenderPosition.NONE;
                    boolean hasPart = !this.isItemStack() && this.hasPart(side);
                    if (hasPart) partRenderPosition = this.getPartRenderPosition(side);
                    else if (isConnected) partRenderPosition = CABLE_RENDERPOSITION;
                    ret.addAll(getFacadeQuads(blockStateHolder.get(), side, partRenderPosition, context));
                }
            }

            // Close the cable connections for items
            if (this.isItemStack()) {
                addBakedQuad(ret, MIN, MAX, MIN, MAX, 1, texture, ForgeDirection.EAST);
                addBakedQuad(ret, MIN, MAX, MIN, MAX, 1, texture, ForgeDirection.WEST);
            }
            cachedQuads = ret;
            if (cacheKey != null) {
                CACHE_QUADS.put(cacheKey, cachedQuads);
            }
        }
        return cachedQuads;
    }

    @Override
    public IIcon getParticle(BakedModelQuadContext context) {
        return Minecraft.getMinecraft()
            .getTextureMapBlocks()
            .getAtlasSprite(Reference.MOD_ID + ":cable");
    }

    @Override
    public ModelDeserializer.Position.ModelDisplay getDisplay(ModelDeserializer.Position pos,
        BakedModelQuadContext context) {
        return ModelDeserializer.Position.ModelDisplay.DEFAULT;
    }
}
