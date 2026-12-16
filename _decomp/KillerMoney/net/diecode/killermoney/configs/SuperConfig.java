// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney.configs;

import org.bukkit.configuration.file.YamlConfiguration;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.CopyOption;
import net.diecode.killermoney.BukkitMain;
import org.bukkit.configuration.file.FileConfiguration;
import java.io.File;

public abstract class SuperConfig
{
    private final String fileName;
    private final File file;
    private FileConfiguration config;
    
    public SuperConfig(final String fileName) {
        this.fileName = fileName;
        this.file = new File(BukkitMain.getInstance().getDataFolder(), this.fileName);
        try {
            if (!this.file.exists()) {
                this.file.getParentFile().mkdirs();
                Files.copy(BukkitMain.getInstance().getResource("resources/" + this.fileName), this.file.toPath(), new CopyOption[0]);
            }
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
        this.config = (FileConfiguration)YamlConfiguration.loadConfiguration(this.file);
    }
    
    public void saveConfig() {
        try {
            this.getConfig().save(this.getFile());
        }
        catch (final IOException ioex) {
            ioex.printStackTrace();
        }
    }
    
    public File getFile() {
        return this.file;
    }
    
    public FileConfiguration getConfig() {
        return this.config;
    }
    
    public abstract void load();
    
    public void reload() {
        this.config = (FileConfiguration)YamlConfiguration.loadConfiguration(this.file);
    }
}
