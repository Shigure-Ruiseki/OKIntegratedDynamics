package ruiseki.integrateddynamics.block;

import java.util.List;
import java.util.Random;

import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import ruiseki.okcore.block.BlockBase;
import ruiseki.okcore.block.state.BlockStateContainer;
import ruiseki.okcore.block.state.property.listed.IntegerProperty;
import ruiseki.okcore.helper.BlockStateHelpers;

/**
 * An invisible light source with variable intensity.
 *
 * @author rubensworks
 */
public class BlockInvisibleLight extends BlockBase {

    public static final IntegerProperty LIGHT = IntegerProperty.create("light", 0, 15);

    /**
     * Make a new block instance.
     */
    public BlockInvisibleLight() {
        super(Material.air);

        setHardness(3.0F);
        setStepSound(soundTypeMetal);

        this.registerDefaultState(
            this.getStateContainer()
                .getBaseState()
                .withProperty(LIGHT, 0));
    }

    @Override
    public void createBlockStateDefinition(BlockStateContainer.Builder builder) {
        super.createBlockStateDefinition(builder);
        builder.add(LIGHT);
    }

    @Override
    public boolean isOpaqueCube() {
        return false;
    }

    @Override
    public boolean renderAsNormalBlock() {
        return false;
    }

    @Override
    public boolean canCollideCheck(int metadata, boolean hitIfLiquid) {
        return false;
    }

    @Override
    public int getRenderType() {
        return -1;
    }

    @Override
    public Item getItemDropped(int metadata, Random random, int fortune) {
        return null;
    }

    @Override
    public int getMobilityFlag() {
        return 0;
    }

    @Override
    public boolean isReplaceable(IBlockAccess world, int x, int y, int z) {
        return true;
    }

    @Override
    public AxisAlignedBB getCollisionBoundingBoxFromPool(World world, int x, int y, int z) {
        return null;
    }

    @SideOnly(Side.CLIENT)
    @Override
    public void getSubBlocks(Item item, CreativeTabs tab, List list) {
        // Do not appear in creative tab
    }

    @Override
    public int getLightValue(IBlockAccess world, int x, int y, int z) {
        return BlockStateHelpers.getBlockState(world, x, y, z)
            .getValue(LIGHT);
    }

    @Override
    public int getLightValue() {
        return 15; // Required for light update when this block is removed
    }
}
