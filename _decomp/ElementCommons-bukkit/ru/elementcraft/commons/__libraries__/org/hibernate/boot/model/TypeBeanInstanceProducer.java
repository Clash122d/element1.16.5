// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model;

import java.util.Map;
import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.org.hibernate.InstantiationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ReflectHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.config.spi.ConfigurationService;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeBootstrapContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.BeanInstanceProducer;

@Internal
public class TypeBeanInstanceProducer implements BeanInstanceProducer, TypeBootstrapContext
{
    private final ConfigurationService configurationService;
    
    public TypeBeanInstanceProducer(final ConfigurationService configurationService) {
        this.configurationService = configurationService;
    }
    
    @Override
    public <B> B produceBeanInstance(final Class<B> beanType) {
        final Constructor<B> bootstrapContextAwareConstructor = ReflectHelper.getConstructorOrNull(beanType, TypeBootstrapContext.class);
        if (bootstrapContextAwareConstructor != null) {
            try {
                return bootstrapContextAwareConstructor.newInstance(this);
            }
            catch (final Exception e) {
                throw new InstantiationException("Could not instantiate type", beanType, e);
            }
        }
        final Constructor<B> constructor = ReflectHelper.getConstructorOrNull(beanType, (Class<?>[])new Class[0]);
        if (constructor != null) {
            try {
                return constructor.newInstance(new Object[0]);
            }
            catch (final Exception e2) {
                throw new InstantiationException("Could not instantiate type", beanType, e2);
            }
        }
        throw new InstantiationException("No appropriate constructor for type", beanType);
    }
    
    @Override
    public <B> B produceBeanInstance(final String name, final Class<B> beanType) {
        return this.produceBeanInstance(beanType);
    }
    
    @Override
    public Map<String, Object> getConfigurationSettings() {
        return this.configurationService.getSettings();
    }
}
