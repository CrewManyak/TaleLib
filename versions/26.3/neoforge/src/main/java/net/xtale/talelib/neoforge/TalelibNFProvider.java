package net.xtale.talelib.neoforge;

import net.neoforged.fml.IExtensionPoint;
import net.xtale.talelib.api.TalelibAPI;

/**
 * Simple interface to wire {@link TalelibAPI} into NeoForge's {@link IExtensionPoint}
 */
@FunctionalInterface
public interface TalelibNFProvider extends IExtensionPoint {
    /**
     * Supplier for an instance of {@link TalelibAPI}
     * @return the instance
     */
    TalelibAPI get();
}
