// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.config;

import de.Keyle.MyPet.api.util.logger.slf4j.LoggerFactory;
import de.Keyle.MyPet.util.sentry.util.Nullable;
import de.Keyle.MyPet.util.sentry.dsn.Dsn;
import java.io.IOException;
import de.Keyle.MyPet.util.sentry.config.provider.LocatorBasedConfigurationProvider;
import java.nio.charset.Charset;
import de.Keyle.MyPet.util.sentry.config.location.CompoundResourceLocator;
import de.Keyle.MyPet.util.sentry.Sentry;
import de.Keyle.MyPet.util.sentry.config.provider.EnvironmentConfigurationProvider;
import de.Keyle.MyPet.util.sentry.config.provider.SystemPropertiesConfigurationProvider;
import de.Keyle.MyPet.util.sentry.config.provider.JndiConfigurationProvider;
import java.util.ArrayList;
import de.Keyle.MyPet.util.sentry.config.provider.JndiSupport;
import java.util.Arrays;
import de.Keyle.MyPet.util.sentry.config.location.StaticFileLocator;
import de.Keyle.MyPet.util.sentry.config.location.EnvironmentBasedLocator;
import de.Keyle.MyPet.util.sentry.config.location.SystemPropertiesBasedLocator;
import de.Keyle.MyPet.util.sentry.config.location.ConfigurationResourceLocator;
import java.util.List;
import de.Keyle.MyPet.util.sentry.config.provider.CompoundConfigurationProvider;
import java.util.Collection;
import java.util.Collections;
import de.Keyle.MyPet.util.sentry.config.provider.ConfigurationProvider;
import de.Keyle.MyPet.api.util.logger.slf4j.Logger;

public final class Lookup
{
    private static final Logger logger;
    private final ConfigurationProvider highPriorityProvider;
    private final ConfigurationProvider lowPriorityProvider;
    
    public Lookup(final ConfigurationProvider highPriorityProvider, final ConfigurationProvider lowPriorityProvider) {
        this.highPriorityProvider = highPriorityProvider;
        this.lowPriorityProvider = lowPriorityProvider;
    }
    
    public static Lookup getDefault() {
        return new Lookup(new CompoundConfigurationProvider(getDefaultHighPriorityConfigurationProviders((Collection<ConfigurationProvider>)Collections.emptyList())), new CompoundConfigurationProvider(getDefaultLowPriorityConfigurationProviders((Collection<ConfigurationProvider>)Collections.emptyList())));
    }
    
    public static Lookup getDefaultWithAdditionalProviders(final Collection<ConfigurationProvider> highPriorityProviders, final Collection<ConfigurationProvider> lowPriorityProviders) {
        return new Lookup(new CompoundConfigurationProvider(getDefaultHighPriorityConfigurationProviders(highPriorityProviders)), new CompoundConfigurationProvider(getDefaultLowPriorityConfigurationProviders(lowPriorityProviders)));
    }
    
    private static List<ConfigurationResourceLocator> getDefaultResourceLocators() {
        return Arrays.asList(new SystemPropertiesBasedLocator(), new EnvironmentBasedLocator(), new StaticFileLocator());
    }
    
    private static List<ConfigurationProvider> getDefaultHighPriorityConfigurationProviders(final Collection<ConfigurationProvider> additionalProviders) {
        final boolean jndiPresent = JndiSupport.isAvailable();
        final int providersCount = jndiPresent ? (3 + additionalProviders.size()) : (2 + additionalProviders.size());
        final List<ConfigurationProvider> providers = new ArrayList<ConfigurationProvider>(providersCount);
        providers.addAll(additionalProviders);
        if (jndiPresent) {
            providers.add(new JndiConfigurationProvider());
        }
        providers.add(new SystemPropertiesConfigurationProvider());
        providers.add(new EnvironmentConfigurationProvider());
        return providers;
    }
    
    private static List<ResourceLoader> getDefaultResourceLoaders() {
        final ResourceLoader sentryLoader = Sentry.getResourceLoader();
        return (sentryLoader == null) ? Arrays.asList(new FileResourceLoader(), new ContextClassLoaderResourceLoader()) : Arrays.asList(new FileResourceLoader(), sentryLoader, new ContextClassLoaderResourceLoader());
    }
    
    private static List<ConfigurationProvider> getDefaultLowPriorityConfigurationProviders(final Collection<ConfigurationProvider> additionalProviders) {
        final List<ConfigurationProvider> providers = new ArrayList<ConfigurationProvider>(additionalProviders.size());
        providers.addAll(additionalProviders);
        try {
            providers.add(new LocatorBasedConfigurationProvider(new CompoundResourceLoader(getDefaultResourceLoaders()), new CompoundResourceLocator(getDefaultResourceLocators()), Charset.defaultCharset()));
        }
        catch (final IOException e) {
            Lookup.logger.debug("Failed to instantiate resource locator-based configuration provider.", e);
        }
        return providers;
    }
    
    @Deprecated
    public static String lookup(final String key) {
        return lookup(key, null);
    }
    
    @Deprecated
    public static String lookup(final String key, final Dsn dsn) {
        return getDefault().get(key, dsn);
    }
    
    @Nullable
    public String get(final String key) {
        return this.get(key, null);
    }
    
    @Nullable
    public String get(final String key, @Nullable final Dsn dsn) {
        String val = this.highPriorityProvider.getProperty(key);
        if (val == null && dsn != null) {
            val = dsn.getOptions().get(key);
            if (val != null) {
                Lookup.logger.debug("Found {}={} in DSN.", key, val);
            }
        }
        if (val == null) {
            val = this.lowPriorityProvider.getProperty(key);
        }
        return (val == null) ? null : val.trim();
    }
    
    static {
        logger = LoggerFactory.getLogger(Lookup.class);
    }
}
