// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.config.internal;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoadingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryAwareService;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.config.spi.ConfigurationService;

public class ConfigurationServiceImpl implements ConfigurationService, ServiceRegistryAwareService
{
    private static final CoreMessageLogger LOG;
    private final Map<String, Object> settings;
    private ServiceRegistryImplementor serviceRegistry;
    
    public ConfigurationServiceImpl(final Map<String, Object> settings) {
        this.settings = Collections.unmodifiableMap((Map<? extends String, ?>)settings);
    }
    
    @Override
    public Map<String, Object> getSettings() {
        return this.settings;
    }
    
    @Override
    public void injectServices(final ServiceRegistryImplementor serviceRegistry) {
        this.serviceRegistry = serviceRegistry;
    }
    
    @Override
    public <T> T getSetting(final String name, final Converter<T> converter) {
        return this.getSetting(name, converter, (T)null);
    }
    
    @Override
    public <T> T getSetting(final String name, final Converter<T> converter, final T defaultValue) {
        final Object value = this.settings.get(name);
        if (value == null) {
            return defaultValue;
        }
        return converter.convert(value);
    }
    
    @Override
    public <T> T getSetting(final String name, final Class<T> expected, final T defaultValue) {
        final Object value = this.settings.get(name);
        final T target = this.cast(expected, value);
        return (target != null) ? target : defaultValue;
    }
    
    public <T> T cast(final Class<T> expected, final Object candidate) {
        if (candidate == null) {
            return null;
        }
        if (expected.isInstance(candidate)) {
            return (T)candidate;
        }
        Class<T> target;
        if (candidate instanceof Class) {
            target = (Class)candidate;
        }
        else {
            try {
                target = this.serviceRegistry.requireService(ClassLoaderService.class).classForName(candidate.toString());
            }
            catch (final ClassLoadingException e) {
                ConfigurationServiceImpl.LOG.debugf("Unable to locate %s implementation class %s", expected.getName(), candidate.toString());
                target = null;
            }
        }
        if (target != null) {
            try {
                return target.newInstance();
            }
            catch (final Exception e2) {
                ConfigurationServiceImpl.LOG.debugf("Unable to instantiate %s class %s", expected.getName(), target.getName());
            }
        }
        return null;
    }
    
    static {
        LOG = Logger.getMessageLogger(CoreMessageLogger.class, ConfigurationServiceImpl.class.getName());
    }
}
