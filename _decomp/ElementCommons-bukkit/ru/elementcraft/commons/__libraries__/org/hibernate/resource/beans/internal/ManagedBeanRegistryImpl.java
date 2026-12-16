// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.spi.ContainedBean;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.spi.FallbackContainedBean;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.BeanInstanceProducer;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBean;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.Stoppable;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.spi.BeanContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBeanRegistry;

public class ManagedBeanRegistryImpl implements ManagedBeanRegistry, BeanContainer.LifecycleOptions, Stoppable
{
    private final Map<String, ManagedBean<?>> registrations;
    private final BeanContainer beanContainer;
    
    public ManagedBeanRegistryImpl(final BeanContainer beanContainer) {
        this.registrations = new HashMap<String, ManagedBean<?>>();
        this.beanContainer = beanContainer;
    }
    
    @Override
    public BeanContainer getBeanContainer() {
        return this.beanContainer;
    }
    
    @Override
    public boolean canUseCachedReferences() {
        return true;
    }
    
    @Override
    public boolean useJpaCompliantCreation() {
        return true;
    }
    
    @Override
    public <T> ManagedBean<T> getBean(final Class<T> beanClass) {
        return this.getBean(beanClass, FallbackBeanInstanceProducer.INSTANCE);
    }
    
    @Override
    public <T> ManagedBean<T> getBean(final Class<T> beanClass, final BeanInstanceProducer fallbackBeanInstanceProducer) {
        final ManagedBean<?> existing = this.registrations.get(beanClass.getName());
        if (existing != null) {
            return (ManagedBean<T>)existing;
        }
        ManagedBean<T> bean;
        if (this.beanContainer == null) {
            bean = new FallbackContainedBean<T>(beanClass, fallbackBeanInstanceProducer);
        }
        else {
            final ContainedBean<T> containedBean = this.beanContainer.getBean(beanClass, this, fallbackBeanInstanceProducer);
            if (containedBean instanceof ManagedBean) {
                bean = (ManagedBean)containedBean;
            }
            else {
                bean = new ContainedBeanManagedBeanAdapter<T>(beanClass, containedBean);
            }
        }
        this.registrations.put(beanClass.getName(), bean);
        return bean;
    }
    
    @Override
    public <T> ManagedBean<T> getBean(final String beanName, final Class<T> beanContract) {
        return this.getBean(beanName, beanContract, FallbackBeanInstanceProducer.INSTANCE);
    }
    
    @Override
    public <T> ManagedBean<T> getBean(final String beanName, final Class<T> beanContract, final BeanInstanceProducer fallbackBeanInstanceProducer) {
        final String key = beanContract.getName() + ":" + beanName;
        final ManagedBean<?> existing = this.registrations.get(key);
        if (existing != null) {
            return (ManagedBean<T>)existing;
        }
        ManagedBean<T> bean;
        if (this.beanContainer == null) {
            bean = new FallbackContainedBean<T>(beanName, beanContract, fallbackBeanInstanceProducer);
        }
        else {
            final ContainedBean<T> containedBean = this.beanContainer.getBean(beanName, beanContract, this, fallbackBeanInstanceProducer);
            if (containedBean instanceof ManagedBean) {
                bean = (ManagedBean)containedBean;
            }
            else {
                bean = new ContainedBeanManagedBeanAdapter<T>(beanContract, containedBean);
            }
        }
        this.registrations.put(key, bean);
        return bean;
    }
    
    @Override
    public void stop() {
        if (this.beanContainer != null) {
            this.beanContainer.stop();
        }
        this.registrations.clear();
    }
    
    private static class ContainedBeanManagedBeanAdapter<B> implements ManagedBean<B>
    {
        private final Class<B> beanClass;
        private final ContainedBean<B> containedBean;
        
        private ContainedBeanManagedBeanAdapter(final Class<B> beanClass, final ContainedBean<B> containedBean) {
            this.beanClass = beanClass;
            this.containedBean = containedBean;
        }
        
        @Override
        public Class<B> getBeanClass() {
            return this.beanClass;
        }
        
        @Override
        public B getBeanInstance() {
            return this.containedBean.getBeanInstance();
        }
    }
}
