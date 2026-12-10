package net.xtale.talelib.neoforge;

import net.minecraft.resources.Identifier;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLLoadCompleteEvent;
import net.neoforged.neoforge.client.event.AddClientReloadListenersEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.xtale.talelib.config.ConfigManagerReloader;
import net.xtale.talelib.config.impl.TalelibConfigScreen;
import net.xtale.talelib.utils.TaleUtils;

@Mod(value = "talelib", dist = Dist.CLIENT)
public class TalelibNeoForge {
    public TalelibNeoForge(IEventBus modEventBus, ModContainer container) {
        modEventBus.register(this);
        container.registerExtensionPoint(IConfigScreenFactory.class, (_, screen) -> new TalelibConfigScreen(screen));
    }

    @SubscribeEvent
    public void registerBindings(RegisterKeyMappingsEvent event) {
        TaleUtils.getKeybindings().keySet().forEach(event::register);
    }

    @SubscribeEvent
    public void addClientReloadListeners(AddClientReloadListenersEvent event) {
        event.addListener(Identifier.fromNamespaceAndPath("talelib", "config_reloader"), new ConfigManagerReloader());
    }

    @SubscribeEvent
    public void onFinishedLoading(FMLLoadCompleteEvent event) {
        NeoForgePlatformTaleUtils.getContainers().forEach((container, screenFactory) ->
                container.registerExtensionPoint(IConfigScreenFactory.class, (_, screen) -> screenFactory.apply(screen)));
    }
}
