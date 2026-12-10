package net.xtale.talelib.fabric;

import com.mojang.blaze3d.platform.NativeImage;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.fabricmc.loader.api.metadata.ModMetadata;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.server.packs.resources.IoSupplier;
import net.xtale.talelib.api.TalelibAPI;
import net.xtale.talelib.utils.ModMeta;
import net.xtale.talelib.utils.PlatformTaleUtils;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.UnaryOperator;

public class FabricPlatformTaleUtils implements PlatformTaleUtils {
    @Override
    public Path getConfigPath(String name) {
        return FabricLoader.getInstance().getConfigDir().resolve(name);
    }

    @Override
    public void registerKeyBindingInternal(KeyMapping keyMapping) {
        KeyMappingHelper.registerKeyMapping(keyMapping);
    }

    @Override
    public Map<ModMeta, UnaryOperator<Screen>> getConfigMods() {
        Map<ModMeta, UnaryOperator<Screen>> mods = new LinkedHashMap<>();

        FabricLoader.getInstance().getEntrypointContainers("talelib", TalelibAPI.class)
                .forEach(entry -> {
                    if (entry.getEntrypoint().supplyConfigScreen() != null)
                        mods.put(containerToMeta(entry.getProvider()), entry.getEntrypoint().supplyConfigScreen());

                    entry.getEntrypoint().getProvidedConfigScreens().forEach((modId, screen) -> {
                        if (screen != null) {
                            FabricLoader.getInstance().getModContainer(modId).ifPresent(c -> mods.put(containerToMeta(c), screen));
                        }
                    });
                });

        return mods;
    }

    private static ModMeta containerToMeta(ModContainer container) {
        ModMetadata metadata = container.getMetadata();
        Optional<IoSupplier<NativeImage>> logo = metadata.getIconPath(32).flatMap(container::findPath).map(p -> () -> NativeImage.read(Files.newInputStream(p)));
        return new ModMeta(metadata.getId(), metadata.getName(), metadata.getDescription(), logo);
    }
}
