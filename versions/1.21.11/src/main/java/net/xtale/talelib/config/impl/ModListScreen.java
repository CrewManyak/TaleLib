package net.xtale.talelib.config.impl;

import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.layouts.HeaderAndFooterLayout;
import net.minecraft.client.gui.layouts.LinearLayout;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.xtale.talelib.api.TalelibAPI;
import net.xtale.talelib.config.screen.CloseableScreen;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.UnaryOperator;

/**
 * Talelib's config screen. Shows all the mods that have integrated with Talelib.
 */
public final class ModListScreen extends CloseableScreen {
    private EntrypointList entrypointList;
    private final HeaderAndFooterLayout layout = new HeaderAndFooterLayout(this);

    /**
     * Creates a config screen.
     *
     * @param parent The parent screen
     */
    public ModListScreen(Screen parent) {
        super("Talelib Config", parent);
    }

    @Override
    protected void init() {
        super.init();

        this.layout.addTitleHeader(this.title, this.font);

        entrypointList = this.layout.addToContents(new EntrypointList(this.minecraft, this.width, this.layout));
        Map<ModContainer, UnaryOperator<Screen>> containers = new LinkedHashMap<>();

        FabricLoader.getInstance().getEntrypointContainers("talelib", TalelibAPI.class)
                .forEach(entry -> {
                    if (entry.getEntrypoint().supplyConfigScreen() != null)
                        containers.put(entry.getProvider(), entry.getEntrypoint().supplyConfigScreen());

                    entry.getEntrypoint().getProvidedConfigScreens().forEach((modId, screen) -> {
                        if (screen != null) {
                            FabricLoader.getInstance().getModContainer(modId).ifPresent(c -> containers.put(c, screen));
                        }
                    });
                });

        entrypointList.addAll(containers, this);

        LinearLayout footer = this.layout.addToFooter(LinearLayout.horizontal().spacing(8));
        footer.addChild(Button.builder(Component.translatable("talelib.config.title"), button -> this.minecraft.setScreen(new TalelibConfigScreen(this))).build());
        footer.addChild(Button.builder(CommonComponents.GUI_DONE, button -> this.onClose()).build());

        this.layout.visitWidgets(this::addRenderableWidget);
        this.repositionElements();
    }

    @Override
    protected void repositionElements() {
        this.layout.arrangeElements();
        this.entrypointList.updateSize(this.width, this.layout);
    }
}
