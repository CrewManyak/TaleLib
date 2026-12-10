package net.xtale.talelibtest;

import net.minecraft.client.gui.screens.Screen;
import net.xtale.talelib.api.TalelibAPI;

import java.util.function.UnaryOperator;

public class TestTalelibIntegration implements TalelibAPI {
    @Override
    public UnaryOperator<Screen> supplyConfigScreen() {
        return TestConfigScreen::new;
    }
}
