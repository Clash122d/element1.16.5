// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.config;

import java.io.OutputStream;
import com.google.common.io.ByteStreams;
import java.io.FileOutputStream;
import java.io.File;
import java.util.Iterator;
import java.io.InputStream;
import java.io.IOException;
import java.io.Reader;
import java.io.InputStreamReader;
import org.bukkit.configuration.file.YamlConfiguration;
import me.jasperjh.animatedscoreboard.AnimatedScoreboard;

public class PluginConfig extends BasicConfig
{
    public PluginConfig(final AnimatedScoreboard plugin, final String name) {
        super(plugin, name);
    }
    
    @Override
    public void loadConfig(final YamlConfiguration configuration, final boolean newFile) {
        if (newFile) {
            return;
        }
        try (final InputStream inputStream = this.plugin.getResource(this.fileName)) {
            if (inputStream != null) {
                try (final InputStreamReader reader = new InputStreamReader(inputStream)) {
                    final YamlConfiguration defaultsConfig = YamlConfiguration.loadConfiguration((Reader)reader);
                    boolean changes = false;
                    for (final String key : defaultsConfig.getKeys(false)) {
                        if (!configuration.contains(key)) {
                            configuration.set(key, defaultsConfig.get(key));
                            changes = true;
                        }
                    }
                    if (changes) {
                        this.saveConfig();
                    }
                }
            }
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public void loadFile(final File configFile, final boolean newFile) {
        if (!newFile) {
            return;
        }
        try (final InputStream in = this.plugin.getResource(this.fileName)) {
            if (in != null) {
                try (final OutputStream out = new FileOutputStream(configFile)) {
                    ByteStreams.copy(in, out);
                }
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
}
