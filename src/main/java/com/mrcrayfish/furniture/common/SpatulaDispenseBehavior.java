package com.mrcrayfish.furniture.common;

import com.mojang.serialization.MapCodec;
import com.mrcrayfish.furniture.tileentity.GrillBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.DispenserBlock;

/**
 * A dispenser holding a spatula flips the items on the grill in front of it, one block down. The spatula stays in the dispenser.
 */
public final class SpatulaDispenseBehavior implements DispenseBehavior
{
    public static final SpatulaDispenseBehavior INSTANCE = new SpatulaDispenseBehavior();
    public static final MapCodec<SpatulaDispenseBehavior> MAP_CODEC = MapCodec.unit(INSTANCE);

    private SpatulaDispenseBehavior() {}

    @Override
    public DispenseResult execute(BlockSource source, ItemStack dispensed)
    {
        Direction direction = source.state().getValue(DispenserBlock.FACING);
        BlockPos pos = source.pos().relative(direction).below();
        if(source.level().getBlockEntity(pos) instanceof GrillBlockEntity grill)
        {
            grill.flipItems();
            return DispenseResult.success(dispensed);
        }
        return DispenseResult.stoppingFailure();
    }

    @Override
    public MapCodec<SpatulaDispenseBehavior> codec()
    {
        return MAP_CODEC;
    }
}
