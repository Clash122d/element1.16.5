// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.typesafe.config;

public final class ConfigResolveOptions
{
    private final boolean useSystemEnvironment;
    private final boolean allowUnresolved;
    private final ConfigResolver resolver;
    private static final ConfigResolver NULL_RESOLVER;
    
    private ConfigResolveOptions(final boolean useSystemEnvironment, final boolean allowUnresolved, final ConfigResolver resolver) {
        this.useSystemEnvironment = useSystemEnvironment;
        this.allowUnresolved = allowUnresolved;
        this.resolver = resolver;
    }
    
    public static ConfigResolveOptions defaults() {
        return new ConfigResolveOptions(true, false, ConfigResolveOptions.NULL_RESOLVER);
    }
    
    public static ConfigResolveOptions noSystem() {
        return defaults().setUseSystemEnvironment(false);
    }
    
    public ConfigResolveOptions setUseSystemEnvironment(final boolean value) {
        return new ConfigResolveOptions(value, this.allowUnresolved, this.resolver);
    }
    
    public boolean getUseSystemEnvironment() {
        return this.useSystemEnvironment;
    }
    
    public ConfigResolveOptions setAllowUnresolved(final boolean value) {
        return new ConfigResolveOptions(this.useSystemEnvironment, value, this.resolver);
    }
    
    public ConfigResolveOptions appendResolver(final ConfigResolver value) {
        if (value == null) {
            throw new ConfigException.BugOrBroken("null resolver passed to appendResolver");
        }
        if (value == this.resolver) {
            return this;
        }
        return new ConfigResolveOptions(this.useSystemEnvironment, this.allowUnresolved, this.resolver.withFallback(value));
    }
    
    public ConfigResolver getResolver() {
        return this.resolver;
    }
    
    public boolean getAllowUnresolved() {
        return this.allowUnresolved;
    }
    
    static {
        NULL_RESOLVER = new ConfigResolver() {
            @Override
            public ConfigValue lookup(final String path) {
                return null;
            }
            
            @Override
            public ConfigResolver withFallback(final ConfigResolver fallback) {
                return fallback;
            }
        };
    }
}
