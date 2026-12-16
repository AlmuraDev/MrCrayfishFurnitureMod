package com.mrcrayfish.furniture.client;

import com.mrcrayfish.furniture.client.event.CreativeScreenEvents;
import com.mrcrayfish.furniture.client.gui.screen.inventory.CrateScreen;
import com.mrcrayfish.furniture.client.gui.screen.inventory.BinScreen;
import com.mrcrayfish.furniture.client.gui.screen.inventory.ComputerScreen;
import com.mrcrayfish.furniture.client.gui.screen.inventory.FreezerScreen;
import com.mrcrayfish.furniture.client.gui.screen.inventory.PresentScreen;
import com.mrcrayfish.furniture.client.gui.screen.inventory.PrinterScreen;
import com.mrcrayfish.furniture.client.gui.screen.inventory.MicrowaveScreen;
import com.mrcrayfish.furniture.client.gui.screen.inventory.OvenScreen;
import com.mrcrayfish.furniture.client.gui.screen.inventory.WasherScreen;
import com.mrcrayfish.furniture.inventory.container.DishwasherMenu;
import com.mrcrayfish.furniture.inventory.container.WashingMachineMenu;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import com.mrcrayfish.furniture.client.gui.screen.inventory.MailBoxScreen;
import com.mrcrayfish.furniture.client.gui.screen.inventory.PostBoxScreen;
import com.mrcrayfish.furniture.core.ModContainers;
import net.neoforged.bus.api.IEventBus;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.MenuAccess;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.neoforge.registries.RegisterEvent;
import net.neoforged.neoforge.common.NeoForge;

/**
 * Registers the furniture screens and the creative tab's filters (client only).
 */
public class ScreenSetup
{
    public static void register(IEventBus modBus)
    {
        modBus.addListener(ScreenSetup::onRegisterMenuScreens);
        NeoForge.EVENT_BUS.register(new CreativeScreenEvents());
    }

    /**
     * Menu screens are a client registry on 26.4, keyed by the menu type's id.
     */
    private static void onRegisterMenuScreens(RegisterEvent registerEvent)
    {
        registerEvent.register(ClientRegistries.MENU_SCREEN, ScreenSetup::registerScreens);
    }

    private static <M extends AbstractContainerMenu, U extends Screen & MenuAccess<M>> void register(RegisterEvent.RegisterHelper<MenuScreens.ScreenConstructor<?, ?>> helper, MenuType<M> type, MenuScreens.ScreenConstructor<M, U> constructor)
    {
        helper.register(BuiltInRegistries.MENU.getKey(type), constructor);
    }

    private static void registerScreens(RegisterEvent.RegisterHelper<MenuScreens.ScreenConstructor<?, ?>> event)
    {
        register(event, ModContainers.CRATE.get(), CrateScreen::new);
        register(event, ModContainers.POST_BOX.get(), PostBoxScreen::new);
        register(event, ModContainers.MAIL_BOX.get(), MailBoxScreen::new);
        register(event, ModContainers.FREEZER.get(), FreezerScreen::new);
        register(event, ModContainers.OVEN.get(), OvenScreen::new);
        register(event, ModContainers.MICROWAVE.get(), MicrowaveScreen::new);
        register(event, ModContainers.COMPUTER.get(), ComputerScreen::new);
        register(event, ModContainers.PRINTER.get(), PrinterScreen::new);
        register(event, ModContainers.PRESENT.get(), PresentScreen::new);
        register(event, ModContainers.BIN.get(), BinScreen::new);
        register(event, ModContainers.DISHWASHER.get(), (DishwasherMenu menu, Inventory inventory, Component title) -> new WasherScreen<>(menu, inventory, title, "dishwasher", WasherScreen.Layout.DISHWASHER));
        register(event, ModContainers.WASHING_MACHINE.get(), (WashingMachineMenu menu, Inventory inventory, Component title) -> new WasherScreen<>(menu, inventory, title, "washing_machine", WasherScreen.Layout.WASHING_MACHINE));
    }
}
