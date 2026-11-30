package ruiseki.integrateddynamics.block;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;

import ruiseki.integrateddynamics.core.block.BlockContainerGuiCabled;
import ruiseki.integrateddynamics.tileentity.TileCoalGenerator;
import ruiseki.okcore.block.state.BlockStateContainer;
import ruiseki.okcore.block.state.IBlockState;
import ruiseki.okcore.block.state.property.listed.BooleanProperty;
import ruiseki.okcore.block.state.property.listed.DirectionProperty;
import ruiseki.okcore.datastructure.BlockPos;
import ruiseki.okcore.helper.DirectionHelpers;
import ruiseki.okcore.helper.TileHelpers;

/**
 * A block that can generate energy from coal.
 *
 * @author rubensworks
 */
public class BlockCoalGenerator extends BlockContainerGuiCabled {

    public static final DirectionProperty FACING = DirectionProperty.create();
    public static final BooleanProperty ON = BooleanProperty.create("lit");

    /**
     * Make a new block instance.
     */
    public BlockCoalGenerator() {
        super(TileCoalGenerator.class);
    }

    @Override
    public void createBlockStateDefinition(BlockStateContainer.Builder builder) {
        super.createBlockStateDefinition(builder);
        builder.add(FACING, ON);
    }

    @Override
    public IBlockState getStateForPlacement(World world, BlockPos pos, ForgeDirection facing, float hitX, float hitY,
        float hitZ, int meta, EntityLivingBase placer) {
        return super.getStateForPlacement(world, pos, facing, hitX, hitY, hitZ, meta, placer)
            .withProperty(FACING, DirectionHelpers.yawToDirection4(placer));
    }

    @Override
    public void onBlockPlacedBy(World world, int x, int y, int z, EntityLivingBase placer, ItemStack stack) {
        super.onBlockPlacedBy(world, x, y, z, placer, stack);
        TileHelpers.get(world, x, y, z, TileCoalGenerator.class)
            .ifPresent(TileCoalGenerator::updateBlockState);
    }

    @Override
    protected boolean isPickBlockPersistData() {
        return true;
    }
}
