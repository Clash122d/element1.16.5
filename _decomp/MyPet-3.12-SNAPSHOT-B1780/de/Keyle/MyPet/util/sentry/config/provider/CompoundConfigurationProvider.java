// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.config.provider;

import de.Keyle.MyPet.util.sentry.util.Nullable;
import java.util.Iterator;
import java.util.Collection;

public class CompoundConfigurationProvider implements ConfigurationProvider
{
    private final Collection<ConfigurationProvider> providers;
    
    public CompoundConfigurationProvider(final Collection<ConfigurationProvider> providers) {
        this.providers = providers;
    }
    
    @Nullable
    @Override
    public String getProperty(final String key) {
        for (final ConfigurationProvider p : this.providers) {
            final String val = p.getProperty(key);
            if (val != null) {
                return val;
            }
        }
        return null;
    }
}
