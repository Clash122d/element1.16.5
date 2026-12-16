// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.config.provider;

import de.Keyle.MyPet.api.util.logger.slf4j.LoggerFactory;
import java.io.InputStream;
import java.io.Reader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.nio.charset.Charset;
import de.Keyle.MyPet.util.sentry.config.ResourceLoader;
import de.Keyle.MyPet.util.sentry.util.Nullable;
import java.util.Properties;
import de.Keyle.MyPet.api.util.logger.slf4j.Logger;

public class ResourceLoaderConfigurationProvider implements ConfigurationProvider
{
    private static final Logger logger;
    @Nullable
    private final Properties properties;
    
    public ResourceLoaderConfigurationProvider(final ResourceLoader rl, @Nullable final String filePath, final Charset charset) throws IOException {
        this.properties = loadProperties(rl, filePath, charset);
    }
    
    @Nullable
    private static Properties loadProperties(final ResourceLoader rl, @Nullable final String filePath, final Charset charset) throws IOException {
        if (filePath == null) {
            return null;
        }
        final InputStream is = rl.getInputStream(filePath);
        if (is == null) {
            return null;
        }
        try (final InputStreamReader rdr = new InputStreamReader(is, charset)) {
            final Properties props = new Properties();
            props.load(rdr);
            return props;
        }
    }
    
    @Override
    public String getProperty(final String key) {
        if (this.properties == null) {
            return null;
        }
        final String ret = this.properties.getProperty(key);
        if (ret != null) {
            ResourceLoaderConfigurationProvider.logger.debug("Found {}={} in properties file.", key, ret);
        }
        return ret;
    }
    
    static {
        logger = LoggerFactory.getLogger(ResourceLoaderConfigurationProvider.class);
    }
}
