// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.config.upgrade;

import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.ConfigValue;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.Strings;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.exception.ConfigException;
import java.util.Iterator;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.FileConfig;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.Config;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.ConfigSection;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.ConfigType;
import java.nio.file.Path;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.logging.ErrorCollector;
import me.filoghost.holographicdisplays.plugin.config.ConfigManager;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.ConfigLoader;

public class DatabaseLegacyUpgrade extends LegacyUpgrade implements LegacyUpgradeTask
{
    private final ConfigLoader databaseConfigLoader;
    
    public DatabaseLegacyUpgrade(final ConfigManager configManager, final ErrorCollector errorCollector) {
        super(configManager, errorCollector);
        this.databaseConfigLoader = configManager.getConfigLoader("database.yml");
    }
    
    public Path getFile() {
        return this.databaseConfigLoader.getFile();
    }
    
    @Override
    public void run() throws ConfigException {
        if (!this.databaseConfigLoader.fileExists()) {
            return;
        }
        final FileConfig databaseConfig = this.databaseConfigLoader.load();
        boolean changed = false;
        for (final ConfigSection hologramSection : databaseConfig.toMap(ConfigType.SECTION).values()) {
            if (!hologramSection.contains("position")) {
                final String legacySerializedLocation = hologramSection.getString("location");
                if (legacySerializedLocation == null) {
                    continue;
                }
                hologramSection.remove("location");
                hologramSection.setConfigSection("position", this.convertLegacySerializedLocation(legacySerializedLocation));
                changed = true;
            }
        }
        if (changed) {
            this.createBackupFile(this.databaseConfigLoader.getFile());
            this.databaseConfigLoader.save(databaseConfig);
        }
    }
    
    private ConfigSection convertLegacySerializedLocation(final String legacySerializedLocation) {
        final String[] legacyLocationParts = Strings.splitAndTrim(legacySerializedLocation, ",");
        final ConfigSection positionSection = new ConfigSection();
        positionSection.setString("world", legacyLocationParts[0]);
        if (legacyLocationParts.length > 1) {
            positionSection.set("x", getDoubleOrString(legacyLocationParts[1]));
        }
        if (legacyLocationParts.length > 2) {
            positionSection.set("y", getDoubleOrString(legacyLocationParts[2]));
        }
        if (legacyLocationParts.length > 3) {
            positionSection.set("z", getDoubleOrString(legacyLocationParts[3]));
        }
        return positionSection;
    }
    
    private static ConfigValue getDoubleOrString(final String serializedDouble) {
        try {
            return ConfigValue.of(ConfigType.DOUBLE, Double.parseDouble(serializedDouble));
        }
        catch (final NumberFormatException e) {
            return ConfigValue.of(ConfigType.STRING, serializedDouble);
        }
    }
}
