package net.xtale.talelib.utils;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import net.fabricmc.loader.api.FabricLoader;
import net.xtale.talelib.api.TalelibAPI;
import net.xtale.talelib.config.impl.TalelibConfig;
import net.xtale.talelib.config.impl.TalelibConfigScreen;

import java.util.Collections;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * This class is used to integrate mods that use talelib with Mod Menu.
 */
public class ModMenuRegistrar implements ModMenuApi {

    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return TalelibConfigScreen::new;
    }

    @Override
    public Map<String, ConfigScreenFactory<?>> getProvidedConfigScreenFactories() {
        if (!TalelibConfig.get().isModMenuIntegration())
            return Collections.emptyMap();

        return FabricLoader.getInstance().getEntrypointContainers("talelib", TalelibAPI.class).stream()
                .filter(c -> c.getEntrypoint().enableModMenuIntegration() && c.getEntrypoint().supplyConfigScreen() != null)
                .collect(Collectors.toMap(c -> c.getProvider().getMetadata().getId(), c -> parent -> c.getEntrypoint().supplyConfigScreen().apply(parent)));
    }

    /**
     * Empty default constructor, required for the entrypoint to be constructed. See #18
     */
    public ModMenuRegistrar() {
        // see javadoc
    }
}
