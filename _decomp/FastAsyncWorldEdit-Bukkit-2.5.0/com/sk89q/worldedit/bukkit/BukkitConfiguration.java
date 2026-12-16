// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit;

import java.nio.file.Path;
import java.io.File;
import com.sk89q.worldedit.WorldEdit;
import org.apache.logging.log4j.LogManager;
import com.sk89q.util.yaml.YAMLProcessor;
import com.sk89q.worldedit.util.report.Unreported;
import com.sk89q.worldedit.util.YAMLConfiguration;

public class BukkitConfiguration extends YAMLConfiguration
{
    @Unreported
    private final WorldEditPlugin plugin;
    public boolean noOpPermissions;
    public boolean commandBlockSupport;
    public boolean unsupportedVersionEditing;
    
    public BukkitConfiguration(final YAMLProcessor config, final WorldEditPlugin plugin) {
        super(config, LogManager.getLogger(plugin.getLogger().getName()));
        this.noOpPermissions = false;
        this.commandBlockSupport = false;
        this.unsupportedVersionEditing = false;
        this.plugin = plugin;
    }
    
    @Override
    public void load() {
        super.load();
        this.noOpPermissions = this.config.getBoolean("no-op-permissions", false);
        this.commandBlockSupport = this.config.getBoolean("command-block-support", false);
        this.unsupportedVersionEditing = "I accept that I will receive no support with this flag enabled.".equals(this.config.getString("allow-editing-on-unsupported-versions", "false"));
        if (this.unsupportedVersionEditing) {
            WorldEdit.logger.warn("Editing without a Bukkit adapter has been enabled. You will not receive support for any issues that arise as a result.");
        }
        this.migrateLegacyFolders();
    }
    
    private void migrateLegacyFolders() {
        this.migrate(this.scriptsDir, "craftscripts");
        this.migrate(this.saveDir, "schematics");
        this.migrate("drawings", "draw.js images");
    }
    
    private void migrate(final String file, final String name) {
        final File fromDir = new File(".", file);
        final File toDir = new File(this.getWorkingDirectoryPath().toFile(), file);
        if (fromDir.exists() & !toDir.exists()) {
            if (fromDir.renameTo(toDir)) {
                this.plugin.getLogger().info("Migrated " + name + " folder '" + file + "' from server root to plugin data folder.");
            }
            else {
                this.plugin.getLogger().warning("Error while migrating " + name + " folder!");
            }
        }
    }
    
    @Override
    public Path getWorkingDirectoryPath() {
        return this.plugin.getDataFolder().toPath();
    }
}
