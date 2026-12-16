// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.api.extension;

import org.bukkit.configuration.file.YamlConfiguration;
import org.jetbrains.annotations.Nullable;
import java.net.URLConnection;
import java.net.URL;
import java.io.OutputStream;
import java.io.InputStream;
import java.io.IOException;
import java.io.FileOutputStream;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import org.bukkit.configuration.file.FileConfiguration;
import java.io.File;
import me.realized.duels.api.Duels;

public abstract class DuelsExtension
{
    protected Duels api;
    private String name;
    private File folder;
    private File file;
    private File dataFolder;
    private boolean enabled;
    private File configFile;
    private FileConfiguration config;
    
    final void init(final Duels api, final String name, final File folder, final File file) {
        this.api = api;
        this.name = name;
        this.folder = folder;
        this.file = file;
        this.dataFolder = new File(folder, name);
        this.configFile = new File(this.dataFolder, "config.yml");
    }
    
    @NotNull
    public Duels getApi() {
        return this.api;
    }
    
    @NotNull
    public final String getName() {
        return this.name;
    }
    
    @NotNull
    public File getFolder() {
        return this.folder;
    }
    
    @NotNull
    public File getFile() {
        return this.file;
    }
    
    @NotNull
    public File getDataFolder() {
        return this.dataFolder;
    }
    
    public boolean isEnabled() {
        return this.enabled;
    }
    
    public final void setEnabled(final boolean enabled) {
        if (this.enabled == enabled) {
            return;
        }
        if (enabled) {
            this.onEnable();
        }
        else {
            this.onDisable();
        }
        this.enabled = enabled;
    }
    
    public void saveResource(@NotNull String resourcePath) {
        Objects.requireNonNull(resourcePath, "resourcePath");
        resourcePath = resourcePath.replace('\\', '/');
        try (final InputStream in = this.getResource(resourcePath)) {
            if (in == null) {
                throw new IllegalArgumentException("The embedded resource '" + resourcePath + "' cannot be found in " + String.valueOf(this.file));
            }
            if (!this.dataFolder.exists()) {
                this.dataFolder.mkdir();
            }
            final File outFile = new File(this.dataFolder, resourcePath);
            final int lastIndex = resourcePath.lastIndexOf(47);
            final File outDir = new File(this.dataFolder, resourcePath.substring(0, Math.max(lastIndex, 0)));
            if (!outDir.exists()) {
                outDir.mkdirs();
            }
            try (final OutputStream out = new FileOutputStream(outFile)) {
                final byte[] buf = new byte[1024];
                int len;
                while ((len = in.read(buf)) > 0) {
                    out.write(buf, 0, len);
                }
            }
        }
        catch (final IOException ex) {
            this.api.error("Could not save resource '" + resourcePath, (Throwable)ex);
        }
    }
    
    @Nullable
    public InputStream getResource(@NotNull final String filename) {
        Objects.requireNonNull(filename, "filename");
        try {
            final URL url = this.getClass().getClassLoader().getResource(filename);
            if (url == null) {
                return null;
            }
            final URLConnection connection = url.openConnection();
            connection.setUseCaches(false);
            return connection.getInputStream();
        }
        catch (final IOException ex) {
            this.api.error("Could not find resource with filename '" + filename, (Throwable)ex);
            return null;
        }
    }
    
    public FileConfiguration getConfig() {
        if (this.config == null) {
            this.reloadConfig();
        }
        return this.config;
    }
    
    public void reloadConfig() {
        if (!this.configFile.exists()) {
            this.saveResource("config.yml");
        }
        this.config = (FileConfiguration)YamlConfiguration.loadConfiguration(this.configFile);
    }
    
    public void saveConfig() {
        try {
            this.getConfig().save(this.configFile);
        }
        catch (final IOException ex) {
            this.api.error("Failed to save config", ex);
        }
    }
    
    public void onEnable() {
    }
    
    public void onDisable() {
    }
    
    @Deprecated
    @Nullable
    public String getRequiredVersion() {
        return null;
    }
}
