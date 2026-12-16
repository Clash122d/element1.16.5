// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.config;

import org.bukkit.configuration.ConfigurationSection;
import java.util.Collections;
import java.util.Map;
import java.util.List;
import java.io.InputStream;
import java.nio.file.StandardCopyOption;
import java.io.IOException;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.CopyOption;
import java.io.File;
import org.bukkit.configuration.file.YamlConfiguration;
import com.froobworld.saml.Saml;

public class SamlConfiguration
{
    public static final int CONFIG_CURRENT_VERSION = 8;
    public static final int ADVANCED_CONFIG_CURRENT_VERSION = 2;
    public static final int CUSTOM_GROUPS_CURRENT_VERSION = 1;
    public static final int NERFER_GOALS_CURRENT_VERSION = 1;
    public static final int MESSAGES_CURRENT_VERSION = 2;
    private Saml saml;
    private int currentVersion;
    private String fileName;
    private String fileNameDashed;
    private YamlConfiguration config;
    private boolean loaded;
    
    public SamlConfiguration(final Saml saml, final int currentVersion, final String fileName) {
        this.saml = saml;
        this.currentVersion = currentVersion;
        this.fileName = fileName;
        this.fileNameDashed = fileName.replaceAll("\\.", "-");
        this.loaded = false;
    }
    
    public synchronized void loadFromFile() {
        this.loaded = true;
        this.saml.getLogger().info("Loading " + this.fileName + "...");
        final File configFile = new File(this.saml.getDataFolder(), this.fileName);
        if (!configFile.exists()) {
            Saml.logger().info("Couldn't find existing " + this.fileName + ", copying default from jar...");
            try {
                this.saml.getDataFolder().mkdirs();
                Files.copy(this.saml.getResource("resources/" + this.fileName), configFile.toPath(), new CopyOption[0]);
            }
            catch (final IOException e) {
                Saml.logger().warning("There was a problem copying the default " + this.fileName + ":");
                this.config = YamlConfiguration.loadConfiguration((Reader)new BufferedReader(new InputStreamReader(this.saml.getResource("resources/" + this.fileName))));
                e.printStackTrace();
                Saml.logger().info("We may still be able to run...");
                return;
            }
        }
        this.config = YamlConfiguration.loadConfiguration(configFile);
        Saml.logger().info("Successfully loaded " + this.fileName + ".");
        if (this.config.contains("version")) {
            final int version = this.config.getInt("version");
            if (version > this.currentVersion) {
                Saml.logger().warning("You're using a " + this.fileName + " for a higher version. This may lead to some issues.");
                Saml.logger().info("You may wish to regenerate this file by deleting it and reloading.");
            }
            if (version < this.currentVersion) {
                Saml.logger().info("Your " + this.fileName + " is out of date. Will attempt to perform upgrades...");
                for (int i = version; i < this.currentVersion; ++i) {
                    if (!this.backup()) {
                        Saml.logger().warning("Failed to create a backup for " + this.fileName + ", will proceed anyway.");
                    }
                    final InputStream patchInputStream = this.saml.getResource("resources/" + this.fileNameDashed + "-updates/" + i);
                    if (patchInputStream != null) {
                        if (!ConfigUpdater.update(configFile, patchInputStream, i)) {
                            Saml.logger().warning("Failed to apply changes for " + this.fileName + " version " + i + " to " + (i + 1) + ".");
                            return;
                        }
                        Saml.logger().info("Applied changes for " + this.fileName + " version " + i + " to " + (i + 1) + ".");
                    }
                    else {
                        Saml.logger().info("Regenerating " + this.fileName + " to the latest version...");
                        this.saml.getDataFolder().mkdirs();
                        try {
                            Files.copy(this.saml.getResource("resources/" + this.fileName), configFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
                            Saml.logger().info("Successfully regenerated " + this.fileName + ".");
                        }
                        catch (final IOException e2) {
                            Saml.logger().warning("There was a problem regenerating " + this.fileName + ":");
                            e2.printStackTrace();
                            return;
                        }
                    }
                }
                Saml.logger().info("Successfully updated " + this.fileName + "!");
                this.config = YamlConfiguration.loadConfiguration(configFile);
            }
        }
        else {
            Saml.logger().warning("Your " + this.fileName + " either hasn't loaded properly or is not versioned. This may lead to problems.");
        }
    }
    
    private boolean backup() {
        final File configFile = new File(this.saml.getDataFolder(), this.fileName);
        final int version = this.config.getInt("version");
        final String backupDirPath = configFile.getParent() + File.separator + this.fileNameDashed + "-backups";
        try {
            new File(backupDirPath).mkdirs();
            Files.copy(configFile.toPath(), new File(backupDirPath, configFile.getName() + "." + version + ".bak").toPath(), StandardCopyOption.REPLACE_EXISTING);
            return true;
        }
        catch (final IOException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean isLoaded() {
        return this.loaded;
    }
    
    public boolean keyExists(final String key) {
        return this.config.contains(key);
    }
    
    public String getString(final String key) {
        return this.config.getString(key);
    }
    
    public Boolean getBoolean(final String key) {
        return this.config.getBoolean(key);
    }
    
    public Double getDouble(final String key) {
        return this.config.getDouble(key);
    }
    
    public Long getLong(final String key) {
        return this.config.getLong(key);
    }
    
    public List<String> getStringList(final String key) {
        return this.config.getStringList(key);
    }
    
    public Map<String, Object> getSection(final String key) {
        final ConfigurationSection section = this.config.getConfigurationSection(key);
        return (section != null) ? section.getValues(true) : Collections.emptyMap();
    }
}
