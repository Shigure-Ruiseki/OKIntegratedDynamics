package ruiseki.integrateddynamics.block;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;

import ruiseki.integrateddynamics.core.block.BlockContainerGuiCabled;
import ruiseki.integrateddynamics.tileentity.TileMaterializer;
import ruiseki.okcore.block.state.BlockStateContainer;
import ruiseki.okcore.block.state.IBlockState;
import ruiseki.okcore.block.state.property.listed.DirectionProperty;
import ruiseki.okcore.datastructure.BlockPos;
import ruiseki.okcore.helper.DirectionHelpers;

/**
 * A block that can materialize any variable to its raw value.
 *
 * @author rubensworks
 */
public class BlockMaterializer extends BlockContainerGuiCabled {

    public static final DirectionProperty FACING = DirectionProperty.create();

    public BlockMaterializer() {
        super(TileMaterializer.class);
    }

    @Override
    public void createBlockStateDefinition(BlockStateContainer.Builder builder) {
        super.createBlockStateDefinition(builder);
        builder.add(FACING);
    }

    @Override
    public IBlockState getStateForPlacement(World world, BlockPos pos, ForgeDirection facing, float hitX, float hitY,
        float hitZ, int meta, EntityLivingBase placer) {
        return super.getStateForPlacement(world, pos, facing, hitX, hitY, hitZ, meta, placer)
            .withProperty(FACING, DirectionHelpers.yawToDirection4(placer));
    }

    @Override
    public boolean saveNBTToDroppedItem() {
        return false;
    }
}
