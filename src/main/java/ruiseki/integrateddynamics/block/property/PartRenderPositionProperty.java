package ruiseki.integrateddynamics.block.property;

import java.util.Optional;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;

import ruiseki.integrateddynamics.api.part.IPartContainer;
import ruiseki.integrateddynamics.api.part.PartRenderPosition;
import ruiseki.integrateddynamics.core.tileentity.TileMultipartTicking;
import ruiseki.okcore.block.state.property.unlisted.AbstractUnlistedProperty;
import ruiseki.okcore.datastructure.BlockPos;
import ruiseki.okcore.helper.TileHelpers;

public class PartRenderPositionProperty extends AbstractUnlistedProperty<PartRenderPosition> {

    private final ForgeDirection side;

    public PartRenderPositionProperty(String name, Class<PartRenderPosition> type, PartRenderPosition defaultValue,
        ForgeDirection side) {
        super(name, type, defaultValue);
        this.side = side;
    }

    @Override
    public PartRenderPosition getValue(IBlockAccess world, BlockPos pos) {
        return TileHelpers.get(world, pos, TileMultipartTicking.class)
            .map(tile -> {
                IPartContainer partContainer = tile.getPartContainer();
                return partContainer.hasPart(side) ? partContainer.getPart(side)
                    .getPartRenderPosition() : PartRenderPosition.NONE;
            })
            .orElse(this.getDefaultValue());
    }

    @Override
    public void setValue(World world, BlockPos pos, PartRenderPosition value) {

    }

    @Override
    public PartRenderPosition getValue(ItemStack stack, IBlockAccess world, EntityLivingBase livingBase) {
        return null;
    }

    @Override
    public void setValue(ItemStack stack, World world, EntityLivingBase livingBase, PartRenderPosition value) {

    }

    @Override
    public String valueToString(PartRenderPosition value) {
        return "";
    }

    @Override
    public Optional<PartRenderPosition> parseValue(String value) {
        return Optional.empty();
    }
}
