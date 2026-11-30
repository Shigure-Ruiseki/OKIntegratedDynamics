package ruiseki.integrateddynamics.core.block;

import java.util.List;

import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

import ruiseki.okcore.block.BlockBase;
import ruiseki.okcore.block.state.BlockStateContainer;
import ruiseki.okcore.block.state.property.listed.DirectionProperty;

/**
 * A block that is not visible to the player.
 * Just used for providing models, until a better way for doing this comes around.
 *
 * @author rubensworks
 */
public class IgnoredBlock extends BlockBase {

    public static final DirectionProperty FACING = DirectionProperty.create();

    /**
     * Make a new blockState instance.
     */
    public IgnoredBlock() {
        super(Material.glass);
    }

    @Override
    public void createBlockStateDefinition(BlockStateContainer.Builder builder) {
        super.createBlockStateDefinition(builder);
        builder.add(FACING);
    }

    @Override
    public void getSubBlocks(Item itemIn, CreativeTabs tab, List<ItemStack> list) {
        // Don't show block in creative tab
    }
}
