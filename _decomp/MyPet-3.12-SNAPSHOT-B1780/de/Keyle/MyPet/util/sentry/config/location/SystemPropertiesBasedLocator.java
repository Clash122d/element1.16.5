// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.config.location;

import de.Keyle.MyPet.util.sentry.util.Nullable;

public class SystemPropertiesBasedLocator implements ConfigurationResourceLocator
{
    public static final String DEFAULT_PROPERTY_NAME = "sentry.properties.file";
    private final String propertyName;
    
    public SystemPropertiesBasedLocator() {
        this("sentry.properties.file");
    }
    
    public SystemPropertiesBasedLocator(final String propertyName) {
        this.propertyName = propertyName;
    }
    
    @Nullable
    @Override
    public String getConfigurationResourcePath() {
        return System.getProperty(this.propertyName);
    }
}
