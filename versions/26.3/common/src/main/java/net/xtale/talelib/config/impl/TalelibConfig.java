package net.xtale.talelib.config.impl;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import net.xtale.talelib.config.ConfigManager;

import java.io.Serializable;

/**
 * The config class for talelib
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TalelibConfig implements Serializable {
    @Getter
    private static final ConfigManager<TalelibConfig> manager = ConfigManager.createDefault(TalelibConfig.class, "talelib");

    /**
     * The config instance
     *
     * @return The config
     */
    public static TalelibConfig get() {
        return manager.getConfig();
    }

    /**
     * Whether to show the button in the options menu
     */
    private boolean buttonInOptions = true;

    /**
     * Whether to enable the automatic mod menu integration
     */
    private boolean modMenuIntegration = true;

    /**
     * The UUID of the head used in the options screen button
     */
    private String headName = "xtale";
}
