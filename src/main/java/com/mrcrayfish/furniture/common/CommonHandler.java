package com.mrcrayfish.furniture.common;

import com.mojang.serialization.MapCodec;
import com.mrcrayfish.furniture.Reference;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.List;

/**
 * Author: MrCrayfish
 */
public class CommonHandler
{
    /**
     * Dispenser behaviours are data on 26.4: the type is registered here and data/cfm/dispense_behavior/spatula.json uses it.
     */
    public static final DeferredRegister<MapCodec<? extends DispenseBehavior>> DISPENSE_BEHAVIOR_TYPES = DeferredRegister.create(Registries.DISPENSE_BEHAVIOR_TYPE, Reference.MOD_ID);

    static
    {
        DISPENSE_BEHAVIOR_TYPES.register("flip_grill", () -> SpatulaDispenseBehavior.MAP_CODEC);
    }

    /** What a dispenser holding a spatula does */
    public static final ResourceKey<List<DispenseBehavior>> SPATULA_DISPENSE = ResourceKey.create(Registries.DISPENSE_BEHAVIOR, Identifier.fromNamespaceAndPath(Reference.MOD_ID, "spatula"));
}
