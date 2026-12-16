// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.configuration;

import org.by1337.blib.BLib;
import org.bukkit.configuration.InvalidConfigurationException;
import java.io.IOException;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.configuration.MemorySection;
import org.jetbrains.annotations.NotNull;
import java.io.File;

public class YamlConfig extends YamlContext
{
    private final File file;
    
    public YamlConfig(@NotNull final File file) throws IOException, InvalidConfigurationException {
        super(null);
        this.file = file;
        final YamlConfiguration yamlConfiguration = new YamlConfiguration();
        yamlConfiguration.load(file);
        this.setSection((MemorySection)yamlConfiguration);
    }
    
    public void save(@NotNull final File file) throws IOException {
        ((YamlConfiguration)this.getHandle()).save(file);
    }
    
    public void save() throws IOException {
        ((YamlConfiguration)this.getHandle()).save(this.file);
    }
    
    public void trySave() {
        try {
            this.save(this.file);
        }
        catch (final IOException e) {
            BLib.getApi().getMessage().error(e);
        }
    }
    
    @NotNull
    public File getFile() {
        return this.file;
    }
    
    @Deprecated
    @NotNull
    public YamlContext getContext() {
        return this;
    }
    
    public void setYamlConfiguration(@NotNull final YamlConfiguration configuration) {
        this.setSection((MemorySection)configuration);
    }
}
