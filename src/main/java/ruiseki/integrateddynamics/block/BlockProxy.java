package ruiseki.integrateddynamics.block;

import net.minecraftforge.common.util.ForgeDirection;

import ruiseki.integrateddynamics.core.block.BlockContainerGuiCabled;
import ruiseki.integrateddynamics.tileentity.TileProxy;
import ruiseki.okcore.block.state.BlockStateContainer;
import ruiseki.okcore.block.state.property.listed.DirectionProperty;

/**
 * A block that can expose variables.
 *
 * @author rubensworks
 */
public class BlockProxy extends BlockContainerGuiCabled {

    public static final DirectionProperty FACING = DirectionProperty.create();

    /**
     * Make a new block instance.
     */
    public BlockProxy() {
        super(TileProxy.class);
        this.registerDefaultState(
            this.getStateContainer()
                .getBaseState()
                .withProperty(FACING, ForgeDirection.NORTH));
    }

    @Override
    public void createBlockStateDefinition(BlockStateContainer.Builder builder) {
        super.createBlockStateDefinition(builder);
        builder.add(FACING);
    }
}
