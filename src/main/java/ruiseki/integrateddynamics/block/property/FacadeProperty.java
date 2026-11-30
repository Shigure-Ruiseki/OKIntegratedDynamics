package ruiseki.integrateddynamics.block.property;

import java.util.Optional;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

import ruiseki.integrateddynamics.capability.facadeable.FacadeableConfig;
import ruiseki.integrateddynamics.core.tileentity.TileMultipartTicking;
import ruiseki.okcore.block.state.property.unlisted.AbstractUnlistedProperty;
import ruiseki.okcore.datastructure.BlockPos;
import ruiseki.okcore.helper.TileHelpers;

public class FacadeProperty extends AbstractUnlistedProperty<Optional> {

    public FacadeProperty(String name, Class<Optional> type, Optional defaultValue) {
        super(name, type, defaultValue);
    }

    @Override
    public Optional getValue(IBlockAccess world, BlockPos pos) {
        return TileHelpers.get(world, pos, TileMultipartTicking.class)
            .flatMap(
                tile -> tile.getCapability(FacadeableConfig.CAPABILITY, null)
                    .map(facadeable -> facadeable.hasFacade() ? Optional.of(facadeable.getFacade()) : Optional.empty())
                    .orElse(Optional.empty()));
    }

    @Override
    public void setValue(World world, BlockPos pos, Optional value) {

    }

    @Override
    public Optional getValue(ItemStack stack, IBlockAccess world, EntityLivingBase livingBase) {
        return Optional.empty();
    }

    @Override
    public void setValue(ItemStack stack, World world, EntityLivingBase livingBase, Optional value) {

    }

    @Override
    public String valueToString(Optional value) {
        return "";
    }

    @Override
    public Optional<Optional> parseValue(String value) {
        return Optional.empty();
    }
}
