// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.com.typesafe.config;

public class DefaultConfigLoadingStrategy implements ConfigLoadingStrategy
{
    @Override
    public Config parseApplicationConfig(final ConfigParseOptions parseOptions) {
        return ConfigFactory.parseApplicationReplacement(parseOptions).orElseGet(() -> ConfigFactory.parseResourcesAnySyntax("application", parseOptions));
    }
}
