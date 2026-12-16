// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.configurate.loader;

import java.net.URL;
import com.earth2me.essentials.libs.configurate.ConfigurationNode;
import com.earth2me.essentials.libs.configurate.BasicConfigurationNode;
import java.nio.file.Path;
import java.util.Set;

public interface ConfigurationFormat
{
    default ConfigurationFormat forExtension(final String extension) {
        final ConfigurationFormats.Holder holder = ConfigurationFormats.BY_EXTENSION.get(extension);
        return (holder == null) ? null : holder.get();
    }
    
    default Set<ConfigurationFormat> supportedFormats() {
        return ConfigurationFormats.unwrappedFormats();
    }
    
    String id();
    
    Set<String> supportedExtensions();
    
    default ConfigurationLoader<?> create(final Path file) {
        return this.create(file, BasicConfigurationNode.factory().createNode());
    }
    
    ConfigurationLoader<?> create(final Path file, final ConfigurationNode options);
    
    default ConfigurationLoader<?> create(final URL url) {
        return this.create(url, BasicConfigurationNode.factory().createNode());
    }
    
    ConfigurationLoader<?> create(final URL url, final ConfigurationNode options);
}
