// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.config;

import com.sk89q.worldedit.util.formatting.text.Component;
import java.util.HashMap;
import java.util.Map;

public class ConfigHolder
{
    private final Map<String, Config<?>> configs;
    
    public static ConfigHolder create() {
        return new ConfigHolder(Config.defaultInstances);
    }
    
    private ConfigHolder(final Map<String, Config<?>> configs) {
        (this.configs = new HashMap<String, Config<?>>()).putAll(configs);
    }
    
    public Map<String, Config<?>> getConfigs() {
        return this.configs;
    }
    
    public <T> Config<T> getConfig(final Config<T> defaultValue) {
        final Config<T> c = (Config<T>)this.configs.computeIfAbsent(defaultValue.getKey(), k -> defaultValue);
        return c;
    }
    
    public void addConfig(final Config<?> config) {
        this.configs.put(config.getKey(), config);
    }
    
    @Deprecated
    public Component replace(final Component input) {
        return ConfigRenderer.getInstance().render(input, this);
    }
    
    static {
        ColorConfig.mainText();
        TextConfig.commandPrefix();
    }
}
