package net.xtale.talelib.config.impl;

import net.minecraft.client.gui.screens.Screen;
import net.xtale.talelib.config.option.CyclingOption;
import net.xtale.talelib.config.option.InputOption;
import net.xtale.talelib.config.option.WidgetCreator;
import net.xtale.talelib.config.screen.AbstractConfigScreen;

import java.util.Locale;

/**
 * talelib's config screen.
 */
public class TalelibConfigScreen extends AbstractConfigScreen<TalelibConfig> {
    /**
     * Creates a config screen.
     *
     * @param parent The parent screen
     */
    public TalelibConfigScreen(Screen parent) {
        super("talelib.config.title", parent, TalelibConfig.getManager());
    }

    @Override
    protected WidgetCreator[] getWidgets(TalelibConfig config) {
        return new WidgetCreator[]{
                CyclingOption.ofBoolean("talelib.config.buttonInOptions", config.isButtonInOptions(), config::setButtonInOptions),
                CyclingOption.ofBoolean("talelib.config.modMenuIntegration", config.isModMenuIntegration(), config::setModMenuIntegration),
                new InputOption("talelib.config.headName", config.getHeadName(), config::setHeadName,
                        s -> s.toLowerCase(Locale.ROOT).matches("[a-z0-9_-]+"))
        };
    }
}
