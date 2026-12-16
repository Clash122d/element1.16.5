// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.config.provider;

import de.Keyle.MyPet.api.util.logger.slf4j.LoggerFactory;
import de.Keyle.MyPet.util.sentry.util.Nullable;
import de.Keyle.MyPet.api.util.logger.slf4j.Logger;

public class EnvironmentConfigurationProvider implements ConfigurationProvider
{
    public static final String DEFAULT_ENV_VAR_PREFIX = "SENTRY_";
    private static final Logger logger;
    private final String prefix;
    
    public EnvironmentConfigurationProvider() {
        this("SENTRY_");
    }
    
    public EnvironmentConfigurationProvider(final String envVarPrefix) {
        this.prefix = envVarPrefix;
    }
    
    @Nullable
    @Override
    public String getProperty(final String key) {
        final String ret = System.getenv(this.prefix + key.replace(".", "_").toUpperCase());
        if (ret != null) {
            EnvironmentConfigurationProvider.logger.debug("Found {}={} in System Environment Variables.", key, ret);
        }
        return ret;
    }
    
    static {
        logger = LoggerFactory.getLogger(EnvironmentConfigurationProvider.class);
    }
}
