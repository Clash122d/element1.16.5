// 
// Decompiled by Procyon v0.6.0
// 

package eu.nononitas.plhidepro.spigot.c;

import org.bukkit.configuration.InvalidConfigurationException;
import java.io.IOException;
import org.bukkit.configuration.file.YamlConfiguration;
import eu.nononitas.plhidepro.spigot.PlHideProSpigot;
import org.bukkit.configuration.file.FileConfiguration;
import java.io.File;

public class a
{
    private final File a;
    private final FileConfiguration b;
    private final PlHideProSpigot c;
    
    public a(String string, final PlHideProSpigot c) {
        this.c = c;
        if (!string.endsWith(".yml")) {
            string += ".yml";
        }
        this.a = new File(c.getDataFolder(), string);
        this.b = (FileConfiguration)YamlConfiguration.loadConfiguration(this.a);
    }
    
    public boolean a() {
        return this.c.getDataFolder().exists() && this.a.exists();
    }
    
    public void b() {
        try {
            if (!this.c.getDataFolder().exists()) {
                this.a.getParentFile().mkdirs();
            }
            if (!this.a.exists()) {
                this.a.createNewFile();
            }
            this.b.save(this.a);
        }
        catch (final IOException ex) {
            ex.printStackTrace();
        }
    }
    
    public void c() {
        try {
            this.b.load(this.a);
        }
        catch (final IOException | InvalidConfigurationException ex) {
            ((Throwable)ex).printStackTrace();
        }
    }
    
    public File d() {
        return this.a;
    }
    
    public FileConfiguration e() {
        return this.b;
    }
}
