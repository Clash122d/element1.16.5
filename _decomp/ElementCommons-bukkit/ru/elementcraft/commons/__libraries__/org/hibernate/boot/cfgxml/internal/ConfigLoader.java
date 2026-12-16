// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.cfgxml.internal;

import java.util.Properties;
import java.net.URL;
import java.io.FileNotFoundException;
import java.io.FileInputStream;
import java.io.File;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.cfg.spi.JaxbCfgHibernateConfiguration;
import java.io.InputStream;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.Origin;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.SourceType;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.config.ConfigurationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.cfgxml.spi.LoadedConfig;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ValueHolder;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.BootstrapServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;

public class ConfigLoader
{
    private static final Logger log;
    private final BootstrapServiceRegistry bootstrapServiceRegistry;
    private final ValueHolder<JaxbCfgProcessor> jaxbProcessorHolder;
    
    public ConfigLoader(final BootstrapServiceRegistry bootstrapServiceRegistry) {
        this.jaxbProcessorHolder = new ValueHolder<JaxbCfgProcessor>(new ValueHolder.DeferredInitializer<JaxbCfgProcessor>() {
            @Override
            public JaxbCfgProcessor initialize() {
                return new JaxbCfgProcessor(ConfigLoader.this.bootstrapServiceRegistry.getService(ClassLoaderService.class));
            }
        });
        this.bootstrapServiceRegistry = bootstrapServiceRegistry;
    }
    
    public LoadedConfig loadConfigXmlResource(final String cfgXmlResourceName) {
        final InputStream stream = this.bootstrapServiceRegistry.requireService(ClassLoaderService.class).locateResourceStream(cfgXmlResourceName);
        if (stream == null) {
            throw new ConfigurationException("Could not locate cfg.xml resource [" + cfgXmlResourceName);
        }
        try {
            final JaxbCfgHibernateConfiguration jaxbCfg = this.jaxbProcessorHolder.getValue().unmarshal(stream, new Origin(SourceType.RESOURCE, cfgXmlResourceName));
            return LoadedConfig.consume(jaxbCfg);
        }
        finally {
            try {
                stream.close();
            }
            catch (final IOException e) {
                ConfigLoader.log.debug("Unable to close cfg.xml resource stream", e);
            }
        }
    }
    
    public LoadedConfig loadConfigXmlFile(final File cfgXmlFile) {
        try {
            final JaxbCfgHibernateConfiguration jaxbCfg = this.jaxbProcessorHolder.getValue().unmarshal(new FileInputStream(cfgXmlFile), new Origin(SourceType.FILE, cfgXmlFile.getAbsolutePath()));
            return LoadedConfig.consume(jaxbCfg);
        }
        catch (final FileNotFoundException e) {
            throw new ConfigurationException("Specified cfg.xml file [" + cfgXmlFile.getAbsolutePath() + "] does not exist");
        }
    }
    
    public LoadedConfig loadConfigXmlUrl(final URL url) {
        try {
            final InputStream stream = url.openStream();
            try {
                final JaxbCfgHibernateConfiguration jaxbCfg = this.jaxbProcessorHolder.getValue().unmarshal(stream, new Origin(SourceType.URL, url.toExternalForm()));
                return LoadedConfig.consume(jaxbCfg);
            }
            finally {
                try {
                    stream.close();
                }
                catch (final IOException e) {
                    ConfigLoader.log.debug("Unable to close cfg.xml URL stream", e);
                }
            }
        }
        catch (final IOException e2) {
            throw new ConfigurationException("Could not access given cfg.xml URL input stream", e2);
        }
    }
    
    public Properties loadProperties(final String resourceName) {
        final InputStream stream = this.bootstrapServiceRegistry.requireService(ClassLoaderService.class).locateResourceStream(resourceName);
        if (stream == null) {
            throw new ConfigurationException("Unable to apply settings from properties file [" + resourceName);
        }
        try {
            final Properties properties = new Properties();
            properties.load(stream);
            return properties;
        }
        catch (final IOException e) {
            throw new ConfigurationException("Unable to apply settings from properties file [" + resourceName, (Throwable)e);
        }
        finally {
            try {
                stream.close();
            }
            catch (final IOException e2) {
                ConfigLoader.log.debug(String.format("Unable to close properties file [%s] stream", resourceName), e2);
            }
        }
    }
    
    public Properties loadProperties(final File file) {
        try {
            final InputStream stream = new FileInputStream(file);
            try {
                final Properties properties = new Properties();
                properties.load(stream);
                return properties;
            }
            catch (final IOException e) {
                throw new ConfigurationException("Unable to apply settings from properties file [" + file.getAbsolutePath(), (Throwable)e);
            }
            finally {
                try {
                    stream.close();
                }
                catch (final IOException e2) {
                    ConfigLoader.log.debug(String.format("Unable to close properties file [%s] stream", file.getAbsolutePath()), e2);
                }
            }
        }
        catch (final FileNotFoundException e3) {
            throw new ConfigurationException("Unable to locate specified properties file [" + file.getAbsolutePath(), (Throwable)e3);
        }
    }
    
    static {
        log = Logger.getLogger(ConfigLoader.class);
    }
}
