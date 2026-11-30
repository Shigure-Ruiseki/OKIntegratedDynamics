package ruiseki.integrateddynamics.block.property;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

import ruiseki.integrateddynamics.core.tileentity.TileMultipartTicking;
import ruiseki.okcore.block.state.property.unlisted.BooleanUnlistedProperty;
import ruiseki.okcore.datastructure.BlockPos;
import ruiseki.okcore.helper.TileHelpers;

public class RealCableProperty extends BooleanUnlistedProperty {

    public RealCableProperty(String name) {
        super(name, false);
    }

    @Override
    public Boolean getValue(IBlockAccess world, BlockPos pos) {
        return TileHelpers.get(world, pos, TileMultipartTicking.class)
            .map(
                tile -> tile.getCableFakeable()
                    .isRealCable())
            .orElse(false);
    }

    @Override
    public void setValue(World world, BlockPos pos, Boolean value) {

    }

    @Override
    public Boolean getValue(ItemStack stack, IBlockAccess world, EntityLivingBase livingBase) {
        return true;
    }

    @Override
    public void setValue(ItemStack stack, World world, EntityLivingBase livingBase, Boolean value) {

    }
}
