// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.config.provider;

import de.Keyle.MyPet.api.util.logger.slf4j.LoggerFactory;
import de.Keyle.MyPet.util.sentry.util.Nullable;
import de.Keyle.MyPet.api.util.logger.slf4j.Logger;

public class SystemPropertiesConfigurationProvider implements ConfigurationProvider
{
    public static final String DEFAULT_SYSTEM_PROPERTY_PREFIX = "sentry.";
    private static final Logger logger;
    private final String prefix;
    
    public SystemPropertiesConfigurationProvider() {
        this("sentry.");
    }
    
    public SystemPropertiesConfigurationProvider(final String systemPropertyPrefix) {
        this.prefix = systemPropertyPrefix;
    }
    
    @Nullable
    @Override
    public String getProperty(final String key) {
        final String ret = System.getProperty(this.prefix + key.toLowerCase());
        if (ret != null) {
            SystemPropertiesConfigurationProvider.logger.debug("Found {}={} in Java System Properties.", key, ret);
        }
        return ret;
    }
    
    static {
        logger = LoggerFactory.getLogger(SystemPropertiesConfigurationProvider.class);
    }
}
