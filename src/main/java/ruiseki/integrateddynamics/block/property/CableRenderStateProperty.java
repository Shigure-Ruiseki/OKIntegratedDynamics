package ruiseki.integrateddynamics.block.property;

import java.util.Optional;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

import ruiseki.integrateddynamics.api.block.cable.ICableFakeable;
import ruiseki.integrateddynamics.client.model.CableRenderState;
import ruiseki.integrateddynamics.core.helper.PartHelpers;
import ruiseki.integrateddynamics.core.tileentity.TileMultipartTicking;
import ruiseki.okcore.block.state.property.unlisted.AbstractUnlistedProperty;
import ruiseki.okcore.datastructure.BlockPos;
import ruiseki.okcore.datastructure.EnumFacingMap;
import ruiseki.okcore.helper.TileHelpers;

public class CableRenderStateProperty extends AbstractUnlistedProperty<CableRenderState> {

    public CableRenderStateProperty(String name, Class<CableRenderState> type) {
        super(name, type, null);
    }

    @Override
    public CableRenderState getValue(IBlockAccess world, BlockPos pos) {
        return TileHelpers.get(world, pos, TileMultipartTicking.class)
            .map(tile -> {
                ICableFakeable realCable = tile.getCableFakeable();
                EnumFacingMap<Boolean> connected = tile.getConnected();
                EnumFacingMap<PartHelpers.PartStateHolder<?, ?>> partData = EnumFacingMap.newMap(
                    tile.getPartContainer()
                        .getPartData());
                NBTTagCompound facadeBlockTag = tile.getFacadeBlockTag();
                return new CableRenderState(realCable.isRealCable(), connected, partData, facadeBlockTag);
            })
            .orElse(null);
    }

    @Override
    public void setValue(World world, BlockPos pos, CableRenderState value) {

    }

    @Override
    public CableRenderState getValue(ItemStack stack, IBlockAccess world, EntityLivingBase livingBase) {
        return null;
    }

    @Override
    public void setValue(ItemStack stack, World world, EntityLivingBase livingBase, CableRenderState value) {

    }

    @Override
    public String valueToString(CableRenderState value) {
        return "";
    }

    @Override
    public Optional<CableRenderState> parseValue(String value) {
        return Optional.empty();
    }
}
