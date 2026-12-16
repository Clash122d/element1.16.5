// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.internal.BeansMessageLogger;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.internal.ContainerManagedLifecycleStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.internal.JpaCompliantLifecycleStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.internal.Helper;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.BeanInstanceProducer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.internal.CdiBasedBeanContainer;

public abstract class AbstractCdiBeanContainer implements CdiBasedBeanContainer
{
    private Map<String, ContainedBeanImplementor<?>> beanCache;
    private List<ContainedBeanImplementor<?>> registeredBeans;
    
    public AbstractCdiBeanContainer() {
        this.beanCache = new HashMap<String, ContainedBeanImplementor<?>>();
        this.registeredBeans = new ArrayList<ContainedBeanImplementor<?>>();
    }
    
    @Override
    public <B> ContainedBean<B> getBean(final Class<B> beanType, final BeanContainer.LifecycleOptions lifecycleOptions, final BeanInstanceProducer fallbackProducer) {
        if (lifecycleOptions.canUseCachedReferences()) {
            return (ContainedBean<B>)this.getCacheableBean((Class<Object>)beanType, lifecycleOptions, fallbackProducer);
        }
        return this.createBean(beanType, lifecycleOptions, fallbackProducer);
    }
    
    private <B> ContainedBean<B> getCacheableBean(final Class<B> beanType, final BeanContainer.LifecycleOptions lifecycleOptions, final BeanInstanceProducer fallbackProducer) {
        final String beanCacheKey = Helper.determineBeanCacheKey(beanType);
        final ContainedBeanImplementor existing = this.beanCache.get(beanCacheKey);
        if (existing != null) {
            return existing;
        }
        final ContainedBeanImplementor bean = this.createBean(beanType, lifecycleOptions, fallbackProducer);
        this.beanCache.put(beanCacheKey, bean);
        return bean;
    }
    
    private <B> ContainedBeanImplementor<B> createBean(final Class<B> beanType, final BeanContainer.LifecycleOptions lifecycleOptions, final BeanInstanceProducer fallbackProducer) {
        final ContainedBeanImplementor bean = this.createBean(beanType, lifecycleOptions.useJpaCompliantCreation() ? JpaCompliantLifecycleStrategy.INSTANCE : ContainerManagedLifecycleStrategy.INSTANCE, fallbackProducer);
        this.registeredBeans.add(bean);
        return bean;
    }
    
    protected abstract <B> ContainedBeanImplementor<B> createBean(final Class<B> p0, final BeanLifecycleStrategy p1, final BeanInstanceProducer p2);
    
    @Override
    public <B> ContainedBean<B> getBean(final String beanName, final Class<B> beanType, final BeanContainer.LifecycleOptions lifecycleOptions, final BeanInstanceProducer fallbackProducer) {
        if (lifecycleOptions.canUseCachedReferences()) {
            return this.getCacheableBean(beanName, beanType, lifecycleOptions, fallbackProducer);
        }
        return this.createBean(beanName, beanType, lifecycleOptions, fallbackProducer);
    }
    
    private <B> ContainedBeanImplementor<B> getCacheableBean(final String beanName, final Class<B> beanType, final BeanContainer.LifecycleOptions lifecycleOptions, final BeanInstanceProducer fallbackProducer) {
        final String beanCacheKey = Helper.determineBeanCacheKey(beanName, beanType);
        final ContainedBeanImplementor existing = this.beanCache.get(beanCacheKey);
        if (existing != null) {
            return existing;
        }
        final ContainedBeanImplementor bean = this.createBean(beanName, (Class<Object>)beanType, lifecycleOptions, fallbackProducer);
        this.beanCache.put(beanCacheKey, bean);
        return bean;
    }
    
    private <B> ContainedBeanImplementor<B> createBean(final String beanName, final Class<B> beanType, final BeanContainer.LifecycleOptions lifecycleOptions, final BeanInstanceProducer fallbackProducer) {
        final ContainedBeanImplementor bean = this.createBean(beanName, beanType, lifecycleOptions.useJpaCompliantCreation() ? JpaCompliantLifecycleStrategy.INSTANCE : ContainerManagedLifecycleStrategy.INSTANCE, fallbackProducer);
        this.registeredBeans.add(bean);
        return bean;
    }
    
    protected abstract <B> ContainedBeanImplementor<B> createBean(final String p0, final Class<B> p1, final BeanLifecycleStrategy p2, final BeanInstanceProducer p3);
    
    protected final void forEachBean(final Consumer<ContainedBeanImplementor<?>> consumer) {
        this.registeredBeans.forEach(consumer);
    }
    
    @Override
    public final void stop() {
        BeansMessageLogger.BEANS_MSG_LOGGER.stoppingBeanContainer(this);
        this.forEachBean(ContainedBeanImplementor::release);
        this.registeredBeans.clear();
        this.beanCache.clear();
    }
}
