package ruiseki.integrateddynamics.block;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;

import ruiseki.integrateddynamics.core.block.BlockContainerGuiCabled;
import ruiseki.integrateddynamics.tileentity.TileMechanicalDryingBasin;
import ruiseki.okcore.block.state.BlockStateContainer;
import ruiseki.okcore.block.state.property.listed.BooleanProperty;
import ruiseki.okcore.datastructure.BlockPos;
import ruiseki.okcore.helper.FluidHelpers;

/**
 * A block that can expose variables.
 *
 * @author rubensworks
 */
public class BlockMechanicalDryingBasin extends BlockContainerGuiCabled {

    public static final BooleanProperty LIT = BooleanProperty.create("lit");

    public BlockMechanicalDryingBasin() {
        super(TileMechanicalDryingBasin.class);
        this.registerDefaultState(
            this.getStateContainer()
                .getBaseState()
                .withProperty(LIT, false));
    }

    @Override
    public void createBlockStateDefinition(BlockStateContainer.Builder builder) {
        super.createBlockStateDefinition(builder);
        builder.add(LIT);
    }

    @Override
    public boolean isOpaqueCube() {
        return false;
    }

    @Override
    public boolean onBlockActivated(World world, int x, int y, int z, EntityPlayer player, int sideInt, float subX,
        float subY, float subZ) {
        BlockPos blockPos = new BlockPos(x, y, z);
        return FluidHelpers.interactWithFluidHandler(player, world, blockPos, ForgeDirection.UP)
            || FluidHelpers.interactWithFluidHandler(player, world, blockPos, ForgeDirection.DOWN)
            || super.onBlockActivated(world, x, y, z, player, sideInt, subX, subY, subZ);
    }

    @Override
    protected boolean isPickBlockPersistData() {
        return true;
    }
}
