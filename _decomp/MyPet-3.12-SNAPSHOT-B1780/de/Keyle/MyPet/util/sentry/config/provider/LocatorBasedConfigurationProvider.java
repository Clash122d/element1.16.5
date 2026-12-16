// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.config.provider;

import java.io.IOException;
import java.nio.charset.Charset;
import de.Keyle.MyPet.util.sentry.config.location.ConfigurationResourceLocator;
import de.Keyle.MyPet.util.sentry.config.ResourceLoader;

public class LocatorBasedConfigurationProvider extends ResourceLoaderConfigurationProvider
{
    public LocatorBasedConfigurationProvider(final ResourceLoader rl, final ConfigurationResourceLocator locator, final Charset charset) throws IOException {
        super(rl, locator.getConfigurationResourcePath(), charset);
    }
}
