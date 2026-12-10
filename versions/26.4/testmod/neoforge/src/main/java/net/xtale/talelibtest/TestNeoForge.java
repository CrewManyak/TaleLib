package net.xtale.talelibtest;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.xtale.talelib.neoforge.TalelibNFProvider;

@Mod(value = "talelib_test", dist = Dist.CLIENT)
public class TestNeoForge {
    public TestNeoForge(ModContainer container) {
        container.registerExtensionPoint(TalelibNFProvider.class, TestTalelibIntegration::new);
    }
}
