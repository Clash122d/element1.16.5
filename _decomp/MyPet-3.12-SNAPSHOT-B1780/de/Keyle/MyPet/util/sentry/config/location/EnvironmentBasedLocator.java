// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.config.location;

import de.Keyle.MyPet.util.sentry.util.Nullable;

public class EnvironmentBasedLocator implements ConfigurationResourceLocator
{
    public static final String DEFAULT_ENV_VAR_NAME = "SENTRY_PROPERTIES_FILE";
    private final String envVarName;
    
    public EnvironmentBasedLocator() {
        this("SENTRY_PROPERTIES_FILE");
    }
    
    public EnvironmentBasedLocator(final String envVarName) {
        this.envVarName = envVarName;
    }
    
    @Nullable
    @Override
    public String getConfigurationResourcePath() {
        return System.getenv(this.envVarName);
    }
}
