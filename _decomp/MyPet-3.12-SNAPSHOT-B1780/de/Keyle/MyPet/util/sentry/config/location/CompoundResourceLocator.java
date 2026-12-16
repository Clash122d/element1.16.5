// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.config.location;

import de.Keyle.MyPet.util.sentry.util.Nullable;
import java.util.Iterator;
import java.util.Collection;

public class CompoundResourceLocator implements ConfigurationResourceLocator
{
    private final Collection<ConfigurationResourceLocator> locators;
    
    public CompoundResourceLocator(final Collection<ConfigurationResourceLocator> locators) {
        this.locators = locators;
    }
    
    @Nullable
    @Override
    public String getConfigurationResourcePath() {
        for (final ConfigurationResourceLocator l : this.locators) {
            final String path = l.getConfigurationResourcePath();
            if (path != null) {
                return path;
            }
        }
        return null;
    }
}
