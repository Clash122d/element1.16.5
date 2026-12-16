// 
// Decompiled by Procyon v0.6.0
// 

package ru.abstractcoder.abstractcooldown.yml;

import org.bukkit.configuration.file.FileConfiguration;
import java.io.IOException;
import java.io.File;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.configuration.file.YamlConfiguration;

public class YmlConfig
{
    final YamlConfiguration yml;
    private final JavaPlugin plugin;
    private final File file;
    
    YmlConfig(final JavaPlugin plugin, final String name, final boolean isResource) {
        this.plugin = plugin;
        this.file = new File(plugin.getDataFolder(), name + ".yml");
        this.file.getParentFile().mkdirs();
        if (!this.file.exists()) {
            if (isResource) {
                plugin.saveResource(name + ".yml", false);
            }
            else {
                try {
                    this.file.createNewFile();
                }
                catch (final IOException e) {
                    e.printStackTrace();
                }
            }
        }
        this.yml = YamlConfiguration.loadConfiguration(this.file);
    }
    
    public FileConfiguration getFileConfiguration() {
        return (FileConfiguration)this.yml;
    }
    
    public void save() {
        try {
            this.yml.save(this.file);
        }
        catch (final Exception e) {
            this.plugin.getLogger().severe("\u041d\u0435 \u0443\u0434\u0430\u043b\u043e\u0441\u044c \u0441\u043e\u0445\u0440\u0430\u043d\u0438\u0442\u044c " + this.file.getName());
            e.printStackTrace();
        }
    }
    
    public void reload() {
        try {
            this.yml.load(this.file);
        }
        catch (final Exception e) {
            this.plugin.getLogger().severe("\u041d\u0435 \u0443\u0434\u0430\u043b\u043e\u0441\u044c \u043e\u0431\u043d\u043e\u0432\u0438\u0442\u044c " + this.file.getName());
            e.printStackTrace();
        }
    }
}
