// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.spi.BeanContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.spi.ContainedBeanImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.BeanInstanceProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.spi.BeanLifecycleStrategy;
import jakarta.enterprise.inject.spi.BeanManager;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.spi.AbstractCdiBeanContainer;

public class CdiBeanContainerImmediateAccessImpl extends AbstractCdiBeanContainer
{
    private static final Logger log;
    private final BeanManager beanManager;
    
    private CdiBeanContainerImmediateAccessImpl(final BeanManager beanManager) {
        CdiBeanContainerImmediateAccessImpl.log.debugf("Standard access requested to CDI BeanManager : %s", beanManager);
        this.beanManager = beanManager;
    }
    
    @Override
    public BeanManager getUsableBeanManager() {
        return this.beanManager;
    }
    
    @Override
    protected <B> ContainedBeanImplementor<B> createBean(final Class<B> beanType, final BeanLifecycleStrategy lifecycleStrategy, final BeanInstanceProducer fallbackProducer) {
        final ContainedBeanImplementor<B> bean = lifecycleStrategy.createBean(beanType, fallbackProducer, this);
        bean.initialize();
        return bean;
    }
    
    @Override
    protected <B> ContainedBeanImplementor<B> createBean(final String name, final Class<B> beanType, final BeanLifecycleStrategy lifecycleStrategy, final BeanInstanceProducer fallbackProducer) {
        final ContainedBeanImplementor<B> bean = lifecycleStrategy.createBean(name, beanType, fallbackProducer, this);
        bean.initialize();
        return bean;
    }
    
    static {
        log = Logger.getLogger(CdiBeanContainerImmediateAccessImpl.class);
    }
}
