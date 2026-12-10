package net.xtale.talelib.config.impl;

import com.mojang.blaze3d.platform.NativeImage;
import lombok.extern.slf4j.Slf4j;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.ContainerObjectSelectionList;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.layouts.HeaderAndFooterLayout;
import net.minecraft.client.gui.narration.NarratableEntry;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.texture.TextureResources;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.xtale.talelib.utils.ModMeta;
import org.jetbrains.annotations.NotNull;

import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.UnaryOperator;

/**
 * A widget to display the list of mods that have integrated with talelib.
 */
@Slf4j
final class EntrypointList extends ContainerObjectSelectionList<EntrypointList.@NotNull ModEntry> {
    private static final Identifier UNKNOWN_ICON = Identifier.fromNamespaceAndPath("talelib", "unknown.png");

    public EntrypointList(Minecraft client, int width, HeaderAndFooterLayout layout) {
        super(client, width, layout.getContentHeight(), layout.getHeaderHeight(), 36);
        this.centerListVertically = false;
    }

    public void addAll(Map<ModMeta, UnaryOperator<Screen>> containers, Screen parent) {
        containers.entrySet().stream()
                .map(entry -> new ModEntry(entry.getKey(), entry.getValue(), this.width, parent))
                .forEach(this::addEntry);
    }

    public void releaseTextures() {
        for (ModEntry entry : children()) entry.releaseTexture();
    }

    @Override
    public int getRowWidth() {
        return 400;
    }

    @Override
    protected int scrollBarX() {
        return super.scrollBarX() + 32;
    }

    public final class ModEntry extends ContainerObjectSelectionList.Entry<@NotNull ModEntry> {
        private static final int ICON_SIZE = 32;

        private final Button button;
        private final TextureResources iconTexture;

        public ModEntry(ModMeta mod, UnaryOperator<Screen> operator, int width, Screen parent) {
            button = Button.builder(Component.literal(mod.name()), _ -> minecraft.gui.setScreen(operator.apply(parent)))
                    .bounds(width / 2 - 100, 0, 200, ICON_SIZE)
                    .tooltip(Tooltip.create(Component.literal(mod.description())))
                    .build();

            Identifier identifier = Identifier.fromNamespaceAndPath("talelib", mod.id() + "_icon");
            this.iconTexture = mod.icon()
                    .flatMap(icon -> {
                        try (NativeImage image = icon.get()) {
                            return Optional.of(TextureResources.from2dImage(identifier::toString, image));
                        } catch (IOException e) {
                            log.warn("Failed to load icon from mod jar", e);
                            return Optional.empty();
                        }
                    })
                    .orElse(null);
        }

        private void releaseTexture() {
            if (iconTexture != null) iconTexture.close();
        }

        @Override
        public @NotNull List<? extends NarratableEntry> narratables() {
            return Collections.singletonList(button);
        }

        @Override
        public @NotNull List<? extends GuiEventListener> children() {
            return Collections.singletonList(button);
        }

        @Override
        public void extractContent(@NotNull GuiGraphicsExtractor graphics, boolean hovered) {
            int x = (EntrypointList.this.getWidth() - this.button.getWidth()) / 2;
            int iconX = button.getX() - ICON_SIZE - 5;
            int iconY = this.getContentY();
            button.setPosition(x, iconY);
            button.extractRenderState(graphics);

            if (iconTexture == null) {
                graphics.blit(GuiPipeline.TEXTURED, UNKNOWN_ICON, iconX, iconY, 0.0F, 0.0F, ICON_SIZE, ICON_SIZE, ICON_SIZE, ICON_SIZE);
            } else {
                graphics.blit(iconTexture.textureView(), iconTexture.sampler(), iconX, iconY, ICON_SIZE, ICON_SIZE, 0.0F, 0.0F, 1.0F, 1.0F);
            }
        }
    }
}