// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.internal;

import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.org.hibernate.InstantiationException;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.BeanInstanceProducer;

public class FallbackBeanInstanceProducer implements BeanInstanceProducer
{
    private static final Logger log;
    public static final FallbackBeanInstanceProducer INSTANCE;
    
    private FallbackBeanInstanceProducer() {
    }
    
    @Override
    public <B> B produceBeanInstance(final Class<B> beanType) {
        FallbackBeanInstanceProducer.log.tracef("Creating ManagedBean(%s) using direct instantiation", beanType.getName());
        try {
            final Constructor<B> constructor = beanType.getDeclaredConstructor((Class<?>[])new Class[0]);
            constructor.setAccessible(true);
            return constructor.newInstance(new Object[0]);
        }
        catch (final Exception e) {
            throw new InstantiationException("Could not instantiate managed bean directly", beanType, e);
        }
    }
    
    @Override
    public <B> B produceBeanInstance(final String name, final Class<B> beanType) {
        return this.produceBeanInstance(beanType);
    }
    
    static {
        log = Logger.getLogger(FallbackBeanInstanceProducer.class);
        INSTANCE = new FallbackBeanInstanceProducer();
    }
}
