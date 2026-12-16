// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.spi.BeanContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.spi.ContainedBeanImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.BeanInstanceProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.spi.BeanLifecycleStrategy;
import jakarta.enterprise.inject.spi.BeanManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.spi.AbstractCdiBeanContainer;

public class CdiBeanContainerDelayedAccessImpl extends AbstractCdiBeanContainer
{
    private final BeanManager beanManager;
    
    private CdiBeanContainerDelayedAccessImpl(final BeanManager beanManager) {
        this.beanManager = beanManager;
    }
    
    @Override
    public BeanManager getUsableBeanManager() {
        return this.beanManager;
    }
    
    @Override
    protected <B> ContainedBeanImplementor<B> createBean(final Class<B> beanType, final BeanLifecycleStrategy lifecycleStrategy, final BeanInstanceProducer fallbackProducer) {
        return new BeanImpl<B>(beanType, lifecycleStrategy, fallbackProducer);
    }
    
    @Override
    protected <B> ContainedBeanImplementor<B> createBean(final String name, final Class<B> beanType, final BeanLifecycleStrategy lifecycleStrategy, final BeanInstanceProducer fallbackProducer) {
        return new NamedBeanImpl<B>(name, beanType, lifecycleStrategy, fallbackProducer);
    }
    
    private class BeanImpl<B> implements ContainedBeanImplementor<B>
    {
        private final Class<B> beanType;
        private final BeanLifecycleStrategy lifecycleStrategy;
        private final BeanInstanceProducer fallbackProducer;
        private ContainedBeanImplementor<B> delegateBean;
        
        private BeanImpl(final Class<B> beanType, final BeanLifecycleStrategy lifecycleStrategy, final BeanInstanceProducer fallbackProducer) {
            this.beanType = beanType;
            this.lifecycleStrategy = lifecycleStrategy;
            this.fallbackProducer = fallbackProducer;
        }
        
        @Override
        public void initialize() {
            if (this.delegateBean == null) {
                this.delegateBean = this.lifecycleStrategy.createBean(this.beanType, this.fallbackProducer, CdiBeanContainerDelayedAccessImpl.this);
            }
        }
        
        @Override
        public B getBeanInstance() {
            if (this.delegateBean == null) {
                this.initialize();
            }
            return this.delegateBean.getBeanInstance();
        }
        
        @Override
        public void release() {
            this.delegateBean.release();
        }
    }
    
    private class NamedBeanImpl<B> implements ContainedBeanImplementor<B>
    {
        private final String name;
        private final Class<B> beanType;
        private final BeanLifecycleStrategy lifecycleStrategy;
        private final BeanInstanceProducer fallbackProducer;
        private ContainedBeanImplementor<B> delegateBean;
        
        private NamedBeanImpl(final String name, final Class<B> beanType, final BeanLifecycleStrategy lifecycleStrategy, final BeanInstanceProducer fallbackProducer) {
            this.name = name;
            this.beanType = beanType;
            this.lifecycleStrategy = lifecycleStrategy;
            this.fallbackProducer = fallbackProducer;
        }
        
        @Override
        public void initialize() {
            if (this.delegateBean == null) {
                this.delegateBean = this.lifecycleStrategy.createBean(this.name, this.beanType, this.fallbackProducer, CdiBeanContainerDelayedAccessImpl.this);
            }
        }
        
        @Override
        public B getBeanInstance() {
            if (this.delegateBean == null) {
                this.initialize();
            }
            return this.delegateBean.getBeanInstance();
        }
        
        @Override
        public void release() {
            this.delegateBean.release();
        }
    }
}
