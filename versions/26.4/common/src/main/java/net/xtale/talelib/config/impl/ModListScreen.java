package net.xtale.talelib.config.impl;

import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.layouts.HeaderAndFooterLayout;
import net.minecraft.client.gui.layouts.LinearLayout;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.xtale.talelib.config.screen.CloseableScreen;
import net.xtale.talelib.utils.PlatformTaleUtils;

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
        entrypointList.addAll(PlatformTaleUtils.INSTANCE.getConfigMods(), this);

        LinearLayout footer = this.layout.addToFooter(LinearLayout.horizontal().spacing(8));
        footer.addChild(Button.builder(Component.translatable("talelib.config.title"), _ -> this.minecraft.gui.setScreen(new TalelibConfigScreen(this))).build());
        footer.addChild(Button.builder(CommonComponents.GUI_DONE, _ -> this.onClose()).build());

        this.layout.visitWidgets(this::addRenderableWidget);
        this.repositionElements();
    }

    @Override
    public void removed() {
        if (entrypointList != null) entrypointList.releaseTextures();
        super.removed();
    }

    @Override
    protected void repositionElements() {
        this.layout.arrangeElements();
        this.entrypointList.updateSize(this.width, this.layout);
    }
}
