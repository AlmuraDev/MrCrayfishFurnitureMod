package com.mrcrayfish.furniture.client;

import com.mrcrayfish.furniture.client.renderer.SeatRenderer;
import com.mrcrayfish.furniture.client.renderer.tileentity.ApplianceItemsRenderer;
import com.mrcrayfish.furniture.client.renderer.tileentity.BlenderBlockEntityRenderer;
import com.mrcrayfish.furniture.client.renderer.tileentity.CeilingFanBlockEntityRenderer;
import com.mrcrayfish.furniture.client.renderer.tileentity.ChristmasTreeBlockEntityRenderer;
import com.mrcrayfish.furniture.client.renderer.tileentity.CookieJarBlockEntityRenderer;
import com.mrcrayfish.furniture.client.renderer.tileentity.CupBlockEntityRenderer;
import com.mrcrayfish.furniture.client.renderer.tileentity.DisplayItemBlockEntityRenderer;
import com.mrcrayfish.furniture.client.renderer.tileentity.DigitalClockBlockEntityRenderer;
import com.mrcrayfish.furniture.client.renderer.tileentity.DoorMatBlockEntityRenderer;
import com.mrcrayfish.furniture.client.renderer.tileentity.ScreenBlockEntityRenderer;
import com.mrcrayfish.furniture.client.renderer.tileentity.GrillBlockEntityRenderer;
import com.mrcrayfish.furniture.client.renderer.tileentity.KitchenSinkBlockEntityRenderer;
import com.mrcrayfish.furniture.core.ModBlockEntities;
import com.mrcrayfish.furniture.core.ModEntities;
import net.neoforged.bus.api.IEventBus;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.RegisterEvent;

/**
 * Registers the furniture's entity and block entity renderers (client only). Hedges follow the leaves graphics option through
 * {@link com.mrcrayfish.furniture.mixin.client.ModelBlockRendererMixin}.
 */
public class RenderSetup
{
    public static void register(IEventBus modBus)
    {
        modBus.addListener(RenderSetup::onRegisterRenderers);
    }

    /**
     * Entity and block entity renderers are client registries on 26.4, keyed by the entity or block entity type's id.
     */
    private static void onRegisterRenderers(RegisterEvent event)
    {
        event.register(ClientRegistries.ENTITY_RENDERER, helper -> {
            entity(helper, ModEntities.SEAT.get(), SeatRenderer::new);
        });
        event.register(ClientRegistries.BLOCK_ENTITY_RENDERER, helper -> {
            blockEntity(helper, ModBlockEntities.GRILL.get(), GrillBlockEntityRenderer::new);
            blockEntity(helper, ModBlockEntities.DOOR_MAT.get(), DoorMatBlockEntityRenderer::new);
            blockEntity(helper, ModBlockEntities.KITCHEN_SINK.get(), KitchenSinkBlockEntityRenderer::new);
            blockEntity(helper, ModBlockEntities.OVEN.get(), ApplianceItemsRenderer.Oven::new);
            blockEntity(helper, ModBlockEntities.MICROWAVE.get(), ApplianceItemsRenderer.Microwave::new);
            blockEntity(helper, ModBlockEntities.TOASTER.get(), ApplianceItemsRenderer.Toaster::new);
            blockEntity(helper, ModBlockEntities.WASHING_MACHINE.get(), ApplianceItemsRenderer.WashingMachine::new);
            blockEntity(helper, ModBlockEntities.BLENDER.get(), BlenderBlockEntityRenderer::new);
            blockEntity(helper, ModBlockEntities.CUP.get(), CupBlockEntityRenderer::new);
            blockEntity(helper, ModBlockEntities.TV.get(), ScreenBlockEntityRenderer::new);
            blockEntity(helper, ModBlockEntities.PHOTO_FRAME.get(), ScreenBlockEntityRenderer::new);
            blockEntity(helper, ModBlockEntities.DIGITAL_CLOCK.get(), DigitalClockBlockEntityRenderer::new);
            blockEntity(helper, ModBlockEntities.CHRISTMAS_TREE.get(), ChristmasTreeBlockEntityRenderer::new);
            blockEntity(helper, ModBlockEntities.PLATE.get(), DisplayItemBlockEntityRenderer::plate);
            blockEntity(helper, ModBlockEntities.CHOPPING_BOARD.get(), DisplayItemBlockEntityRenderer::choppingBoard);
            blockEntity(helper, ModBlockEntities.COOKIE_JAR.get(), CookieJarBlockEntityRenderer::new);
            blockEntity(helper, ModBlockEntities.CEILING_FAN.get(), CeilingFanBlockEntityRenderer::new);
        });
    }

    private static <T extends Entity> void entity(RegisterEvent.RegisterHelper<EntityRendererProvider<?>> helper, EntityType<T> type, EntityRendererProvider<T> provider)
    {
        helper.register(BuiltInRegistries.ENTITY_TYPE.getKey(type), provider);
    }

    private static <T extends BlockEntity, S extends BlockEntityRenderState> void blockEntity(RegisterEvent.RegisterHelper<BlockEntityRendererProvider<?, ?>> helper, BlockEntityType<? extends T> type, BlockEntityRendererProvider<T, S> provider)
    {
        helper.register(BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(type), provider);
    }
}
