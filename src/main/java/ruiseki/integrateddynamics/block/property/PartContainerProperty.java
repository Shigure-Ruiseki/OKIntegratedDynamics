package ruiseki.integrateddynamics.block.property;

import java.util.Optional;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

import ruiseki.integrateddynamics.api.part.IPartContainer;
import ruiseki.integrateddynamics.core.tileentity.TileMultipartTicking;
import ruiseki.okcore.block.state.property.unlisted.AbstractUnlistedProperty;
import ruiseki.okcore.datastructure.BlockPos;
import ruiseki.okcore.helper.TileHelpers;

public class PartContainerProperty extends AbstractUnlistedProperty<IPartContainer> {

    public PartContainerProperty(String name, Class<IPartContainer> type) {
        super(name, type, null);
    }

    @Override
    public IPartContainer getValue(IBlockAccess world, BlockPos pos) {
        return TileHelpers.get(world, pos, TileMultipartTicking.class)
            .map(TileMultipartTicking::getPartContainer)
            .orElse(null);
    }

    @Override
    public void setValue(World world, BlockPos pos, IPartContainer value) {

    }

    @Override
    public IPartContainer getValue(ItemStack stack, IBlockAccess world, EntityLivingBase livingBase) {
        return null;
    }

    @Override
    public void setValue(ItemStack stack, World world, EntityLivingBase livingBase, IPartContainer value) {

    }

    @Override
    public String valueToString(IPartContainer value) {
        return "";
    }

    @Override
    public Optional<IPartContainer> parseValue(String value) {
        return Optional.empty();
    }
}
