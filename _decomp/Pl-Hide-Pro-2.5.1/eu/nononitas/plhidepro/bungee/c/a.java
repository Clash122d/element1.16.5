// 
// Decompiled by Procyon v0.6.0
// 

package eu.nononitas.plhidepro.bungee.c;

import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.config.ConfigurationProvider;
import net.md_5.bungee.config.YamlConfiguration;
import java.io.InputStream;
import java.io.OutputStream;
import com.google.common.io.ByteStreams;
import java.io.FileOutputStream;
import java.io.IOException;
import eu.nononitas.plhidepro.bungee.PlHideProBungee;
import net.md_5.bungee.config.Configuration;
import java.io.File;

public class a
{
    private final File a;
    private final File b;
    private Configuration c;
    
    public a(final String s) {
        this(s, PlHideProBungee.f().getDataFolder());
    }
    
    public a(String string, final File file) {
        this.b = file;
        if (!file.exists()) {
            file.mkdirs();
        }
        if (!string.endsWith(".yml")) {
            string += ".yml";
        }
        this.a = new File(file, string);
    }
    
    public void a() {
        try {
            if (!this.a.exists()) {
                this.a.createNewFile();
            }
        }
        catch (final IOException ex) {
            ex.printStackTrace();
        }
    }
    
    public void b() {
        this.a();
        try (final InputStream resourceAsStream = PlHideProBungee.f().getResourceAsStream("config-bungee.yml");
             final FileOutputStream fileOutputStream = new FileOutputStream(this.a)) {
            ByteStreams.copy(resourceAsStream, (OutputStream)fileOutputStream);
        }
        catch (final IOException ex) {
            ex.printStackTrace();
        }
    }
    
    public boolean c() {
        return this.b.exists() && this.a.exists();
    }
    
    public void d() {
        try {
            ConfigurationProvider.getProvider((Class)YamlConfiguration.class).save(this.c, this.a);
        }
        catch (final IOException ex) {
            ex.printStackTrace();
        }
    }
    
    public void e() {
        try {
            this.c = ConfigurationProvider.getProvider((Class)YamlConfiguration.class).load(this.a);
        }
        catch (final IOException ex) {
            ex.printStackTrace();
        }
    }
    
    public String a(final String s) {
        return ChatColor.translateAlternateColorCodes('&', this.c.getString(s));
    }
    
    public Configuration f() {
        return this.c;
    }
}
