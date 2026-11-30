package ruiseki.integrateddynamics.block;

import ruiseki.integrateddynamics.core.block.BlockContainerGuiCabled;
import ruiseki.integrateddynamics.tileentity.TileDelay;
import ruiseki.okcore.block.state.BlockStateContainer;
import ruiseki.okcore.block.state.property.listed.DirectionProperty;

/**
 * A block that can delay variables.
 *
 * @author rubensworks
 */
public class BlockDelay extends BlockContainerGuiCabled {

    public static final DirectionProperty FACING = DirectionProperty.create();

    /**
     * Make a new block instance.
     */
    public BlockDelay() {
        super(TileDelay.class);
    }

    @Override
    public void createBlockStateDefinition(BlockStateContainer.Builder builder) {
        super.createBlockStateDefinition(builder);
        builder.add(FACING);
    }
}
