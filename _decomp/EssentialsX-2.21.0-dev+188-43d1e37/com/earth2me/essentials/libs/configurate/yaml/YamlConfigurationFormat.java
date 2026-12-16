// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.configurate.yaml;

import com.earth2me.essentials.libs.configurate.util.UnmodifiableCollections;
import java.util.Set;
import com.earth2me.essentials.libs.configurate.CommentedConfigurationNode;
import com.earth2me.essentials.libs.configurate.loader.AbstractConfigurationFormat;

public class YamlConfigurationFormat extends AbstractConfigurationFormat<CommentedConfigurationNode, YamlConfigurationLoader, YamlConfigurationLoader.Builder>
{
    private static final Set<String> SUPPORTED_EXTENSIONS;
    
    public YamlConfigurationFormat() {
        super("yaml", YamlConfigurationLoader::builder, YamlConfigurationFormat.SUPPORTED_EXTENSIONS);
    }
    
    static {
        SUPPORTED_EXTENSIONS = UnmodifiableCollections.toSet("yaml", "yml");
    }
}
