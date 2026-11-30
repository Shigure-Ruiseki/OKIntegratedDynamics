package ruiseki.integrateddynamics.client.model;

import java.util.Optional;

import net.minecraftforge.client.ForgeHooksClient;
import net.minecraftforge.common.util.ForgeDirection;

import com.gtnewhorizon.gtnhlib.client.model.BakedModelQuadContext;
import com.gtnewhorizon.gtnhlib.client.model.baked.BakedModel;

import ruiseki.integrateddynamics.api.part.IPartContainer;
import ruiseki.integrateddynamics.api.part.PartRenderPosition;
import ruiseki.integrateddynamics.block.BlockCable;
import ruiseki.okcore.block.state.IBlockState;
import ruiseki.okcore.client.model.ModelRegistry;

/**
 * A dynamic model for cables.
 *
 * @author rubensworks
 */
public class CableModel extends CableModelBase {

    public CableModel(BakedModelQuadContext.World context) {
        super(context);
    }

    public CableModel(BakedModelQuadContext.Item context) {
        super(context);
    }

    public CableModel() {
        super();
    }

    @Override
    protected boolean isRealCable() {
        if (blockState == null) return false;
        return blockState.getValue(BlockCable.REALCABLE);
    }

    @Override
    protected Optional<IBlockState> getFacade() {
        if (blockState == null) return Optional.empty();
        return blockState.getValue(BlockCable.FACADE);
    }

    @Override
    protected boolean isConnected(ForgeDirection side) {
        if (blockState == null) return false;
        return blockState.getValue(BlockCable.CONNECTED[side.ordinal()]);
    }

    @Override
    protected boolean hasPart(ForgeDirection side) {
        if (blockState == null) return false;
        return getPartRenderPosition(side) != PartRenderPosition.NONE;
    }

    @Override
    protected PartRenderPosition getPartRenderPosition(ForgeDirection side) {
        if (blockState == null) return null;
        return blockState.getValue(BlockCable.PART_RENDERPOSITIONS[side.ordinal()]);
    }

    @Override
    protected boolean shouldRenderParts() {
        if (blockState == null) return false;
        return ForgeHooksClient.getWorldRenderPass() == 1 && blockState.getValue(BlockCable.PARTCONTAINER) != null;
    }

    @Override
    protected BakedModel getPartModel(ForgeDirection side) {
        if (blockState == null) return null;
        IPartContainer partContainer = blockState.getValue(BlockCable.PARTCONTAINER);
        IBlockState blockState = partContainer != null && partContainer.hasPart(side) ? partContainer.getPart(side)
            .getBlockState(partContainer, side) : null;
        return ModelRegistry.getBakedModel(blockState);
    }

    @Override
    protected IRenderState getRenderState() {
        if (blockState == null) return null;
        return blockState.getValue(BlockCable.RENDERSTATE);
    }

    @Override
    protected BakedModel handleBlockState(BakedModelQuadContext.World context) {
        return new CableModel(context);
    }

    @Override
    protected BakedModel handleItemState(BakedModelQuadContext.Item context) {
        return new CableModel(context);
    }
}
