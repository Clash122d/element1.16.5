// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.utils.config;

import lombok.Generated;
import java.nio.file.Files;
import org.bukkit.configuration.InvalidConfigurationException;
import java.io.IOException;
import eu.decentsoftware.holograms.api.utils.Log;
import org.jetbrains.annotations.NotNull;
import java.io.File;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.configuration.file.YamlConfiguration;

public class FileConfig extends YamlConfiguration
{
    protected final JavaPlugin plugin;
    protected final String path;
    protected final File file;
    
    public FileConfig(@NotNull final JavaPlugin plugin, @NotNull final String path) {
        this.plugin = plugin;
        this.path = path;
        this.file = new File(plugin.getDataFolder(), path);
        this.createFile();
        this.reload();
    }
    
    public FileConfig(@NotNull final JavaPlugin plugin, @NotNull final File file) {
        this.plugin = plugin;
        this.path = file.getName();
        this.file = file;
        this.createFile();
        this.reload();
    }
    
    public void createFile() {
        if (!this.file.exists()) {
            this.plugin.getDataFolder().mkdirs();
            if (this.plugin.getResource(this.path) == null) {
                try {
                    this.file.createNewFile();
                }
                catch (final IOException e) {
                    Log.warn("Failed to create config file at path '%s'.", e, this.path);
                }
            }
            else {
                this.plugin.saveResource(this.path, false);
            }
        }
    }
    
    public void saveData() {
        try {
            this.save(this.file);
        }
        catch (final IOException e) {
            Log.warn("Failed to save config file at path '%s'.", e, this.path);
        }
    }
    
    public void reload() {
        try {
            this.load(this.file);
        }
        catch (final IOException | InvalidConfigurationException e) {
            Log.warn("Failed to reload config file at path '%s'.", this.path);
        }
    }
    
    public void delete() {
        if (this.file.exists()) {
            try {
                Files.delete(this.file.toPath());
            }
            catch (final IOException e) {
                Log.warn("Failed to delete config file at path '%s'.", e, this.path);
            }
        }
    }
    
    @Generated
    public JavaPlugin getPlugin() {
        return this.plugin;
    }
    
    @Generated
    public String getPath() {
        return this.path;
    }
    
    @Generated
    public File getFile() {
        return this.file;
    }
}
