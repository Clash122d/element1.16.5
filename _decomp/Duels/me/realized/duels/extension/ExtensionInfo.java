// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.extension;

import lombok.Generated;
import org.bukkit.configuration.file.FileConfiguration;
import java.util.jar.JarEntry;
import java.io.Reader;
import org.bukkit.configuration.file.YamlConfiguration;
import java.io.InputStreamReader;
import java.util.zip.ZipEntry;
import java.util.jar.JarFile;
import java.io.File;
import java.util.List;

public class ExtensionInfo
{
    private final String name;
    private final String version;
    private final String main;
    private final String apiVersion;
    private final String description;
    private final String website;
    private final List<String> depends;
    private final List<String> authors;
    
    ExtensionInfo(final File file) throws Exception {
        try (final JarFile jar = new JarFile(file)) {
            final JarEntry entry = jar.getJarEntry("extension.yml");
            if (entry == null) {
                throw new RuntimeException("No extension.yml found");
            }
            try (final InputStreamReader reader = new InputStreamReader(jar.getInputStream(entry))) {
                final FileConfiguration config = (FileConfiguration)YamlConfiguration.loadConfiguration((Reader)reader);
                this.name = this.getOrThrow(config, "name");
                this.version = this.getOrThrow(config, "version");
                this.main = this.getOrThrow(config, "main");
                this.apiVersion = config.getString("api-version");
                this.description = config.getString("description", "not specified");
                this.website = config.getString("description", "not specified");
                this.depends = config.getStringList("depends");
                this.authors = config.getStringList("authors");
            }
        }
    }
    
    private String getOrThrow(final FileConfiguration config, final String path) {
        final String result = config.getString(path);
        if (result == null) {
            throw new RuntimeException("No " + path + " specified in extension.yml");
        }
        return result;
    }
    
    @Generated
    public String getName() {
        return this.name;
    }
    
    @Generated
    public String getVersion() {
        return this.version;
    }
    
    @Generated
    public String getMain() {
        return this.main;
    }
    
    @Generated
    public String getApiVersion() {
        return this.apiVersion;
    }
    
    @Generated
    public String getDescription() {
        return this.description;
    }
    
    @Generated
    public String getWebsite() {
        return this.website;
    }
    
    @Generated
    public List<String> getDepends() {
        return this.depends;
    }
    
    @Generated
    public List<String> getAuthors() {
        return this.authors;
    }
}
