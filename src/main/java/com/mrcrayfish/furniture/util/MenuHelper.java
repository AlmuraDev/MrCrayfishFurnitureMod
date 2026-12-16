package com.mrcrayfish.furniture.util;

import net.minecraft.core.BlockPos;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;

import java.util.function.Consumer;

/**
 * Opens menus with extra data for the client. NeoForge 26.4 dropped the openMenu overloads that took the data, so the
 * provider writes it instead.
 */
public final class MenuHelper
{
    private MenuHelper() {}

    public static void openMenu(Player player, MenuProvider provider, BlockPos pos)
    {
        openMenu(player, provider, buffer -> buffer.writeBlockPos(pos));
    }

    public static void openMenu(Player player, MenuProvider provider, Consumer<RegistryFriendlyByteBuf> extraData)
    {
        player.openMenu(new MenuProvider()
        {
            @Override
            public Component getDisplayName()
            {
                return provider.getDisplayName();
            }

            @Override
            public AbstractContainerMenu createMenu(int id, Inventory inventory, Player menuPlayer)
            {
                return provider.createMenu(id, inventory, menuPlayer);
            }

            @Override
            public boolean shouldTriggerClientSideContainerClosingOnOpen()
            {
                return provider.shouldTriggerClientSideContainerClosingOnOpen();
            }

            @Override
            public void writeClientSideData(ServerPlayer target, AbstractContainerMenu menu, RegistryFriendlyByteBuf buffer)
            {
                provider.writeClientSideData(target, menu, buffer);
                extraData.accept(buffer);
            }
        });
    }
}
