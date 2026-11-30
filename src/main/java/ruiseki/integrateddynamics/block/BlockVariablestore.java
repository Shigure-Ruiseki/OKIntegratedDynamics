package ruiseki.integrateddynamics.block;

import net.minecraftforge.common.util.ForgeDirection;

import ruiseki.integrateddynamics.core.block.BlockContainerGuiCabled;
import ruiseki.integrateddynamics.tileentity.TileVariablestore;
import ruiseki.okcore.block.state.BlockStateContainer;
import ruiseki.okcore.block.state.property.listed.DirectionProperty;

/**
 * A block that can hold defined variables so that they can be referred to elsewhere in the network.
 *
 * @author rubensworks
 */
public class BlockVariablestore extends BlockContainerGuiCabled {

    public static final DirectionProperty FACING = DirectionProperty.create();

    /**
     * Make a new block instance.
     */
    public BlockVariablestore() {
        super(TileVariablestore.class);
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
