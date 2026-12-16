// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.spi.ContainedBeanImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.spi.BeanLifecycleStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.spi.ContainedBean;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.BeanInstanceProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.spi.BeanContainer;
import jakarta.enterprise.inject.spi.BeanManager;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.spi.ExtendedBeanManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.spi.AbstractCdiBeanContainer;

public class CdiBeanContainerExtendedAccessImpl extends AbstractCdiBeanContainer implements ExtendedBeanManager.LifecycleListener
{
    private static final Logger log;
    private BeanManager usableBeanManager;
    private final CdiBasedBeanContainer DUMMY_BEAN_CONTAINER;
    
    private CdiBeanContainerExtendedAccessImpl(final ExtendedBeanManager beanManager) {
        this.DUMMY_BEAN_CONTAINER = new CdiBasedBeanContainer() {
            @Override
            public BeanManager getUsableBeanManager() {
                return CdiBeanContainerExtendedAccessImpl.this.usableBeanManager;
            }
            
            @Override
            public <B> ContainedBean<B> getBean(final Class<B> beanType, final BeanContainer.LifecycleOptions lifecycleOptions, final BeanInstanceProducer fallbackProducer) {
                return CdiBeanContainerExtendedAccessImpl.this.getBean(beanType, lifecycleOptions, fallbackProducer);
            }
            
            @Override
            public <B> ContainedBean<B> getBean(final String beanName, final Class<B> beanType, final BeanContainer.LifecycleOptions lifecycleOptions, final BeanInstanceProducer fallbackProducer) {
                return CdiBeanContainerExtendedAccessImpl.this.getBean(beanName, beanType, lifecycleOptions, fallbackProducer);
            }
            
            @Override
            public void stop() {
            }
        };
        beanManager.registerLifecycleListener(this);
        CdiBeanContainerExtendedAccessImpl.log.debugf("Extended access requested to CDI BeanManager : %s", beanManager);
    }
    
    @Override
    protected <B> ContainedBeanImplementor<B> createBean(final Class<B> beanType, final BeanLifecycleStrategy lifecycleStrategy, final BeanInstanceProducer fallbackProducer) {
        if (this.usableBeanManager == null) {
            return new BeanImpl<B>(beanType, lifecycleStrategy, fallbackProducer);
        }
        return lifecycleStrategy.createBean(beanType, fallbackProducer, this);
    }
    
    @Override
    protected <B> ContainedBeanImplementor<B> createBean(final String name, final Class<B> beanType, final BeanLifecycleStrategy lifecycleStrategy, final BeanInstanceProducer fallbackProducer) {
        if (this.usableBeanManager == null) {
            return new NamedBeanImpl<B>(name, beanType, lifecycleStrategy, fallbackProducer);
        }
        return lifecycleStrategy.createBean(name, beanType, fallbackProducer, this);
    }
    
    @Override
    public void beanManagerInitialized(final BeanManager beanManager) {
        this.usableBeanManager = beanManager;
        this.forEachBean(ContainedBeanImplementor::initialize);
    }
    
    @Override
    public void beforeBeanManagerDestroyed(final BeanManager beanManager) {
        this.stop();
        this.usableBeanManager = null;
    }
    
    @Override
    public BeanManager getUsableBeanManager() {
        if (this.usableBeanManager == null) {
            throw new IllegalStateException("ExtendedBeanManager.LifecycleListener callback not yet called: CDI not (yet) usable");
        }
        return this.usableBeanManager;
    }
    
    @Internal
    public BeanManager getBeanManager() {
        return this.usableBeanManager;
    }
    
    static {
        log = Logger.getLogger(CdiBeanContainerExtendedAccessImpl.class);
    }
    
    private class BeanImpl<B> implements ContainedBeanImplementor<B>
    {
        private final Class<B> beanType;
        private final BeanLifecycleStrategy lifecycleStrategy;
        private final BeanInstanceProducer fallbackProducer;
        private ContainedBeanImplementor<B> delegateContainedBean;
        
        private BeanImpl(final Class<B> beanType, final BeanLifecycleStrategy lifecycleStrategy, final BeanInstanceProducer fallbackProducer) {
            this.beanType = beanType;
            this.lifecycleStrategy = lifecycleStrategy;
            this.fallbackProducer = fallbackProducer;
        }
        
        @Override
        public void initialize() {
            if (this.delegateContainedBean == null) {
                this.delegateContainedBean = this.lifecycleStrategy.createBean(this.beanType, this.fallbackProducer, CdiBeanContainerExtendedAccessImpl.this.DUMMY_BEAN_CONTAINER);
            }
            this.delegateContainedBean.initialize();
        }
        
        @Override
        public B getBeanInstance() {
            if (this.delegateContainedBean == null) {
                this.initialize();
            }
            return this.delegateContainedBean.getBeanInstance();
        }
        
        @Override
        public void release() {
            this.delegateContainedBean.release();
            this.delegateContainedBean = null;
        }
    }
    
    private class NamedBeanImpl<B> implements ContainedBeanImplementor<B>
    {
        private final String name;
        private final Class<B> beanType;
        private final BeanLifecycleStrategy lifecycleStrategy;
        private final BeanInstanceProducer fallbackProducer;
        private ContainedBeanImplementor<B> delegateContainedBean;
        
        private NamedBeanImpl(final String name, final Class<B> beanType, final BeanLifecycleStrategy lifecycleStrategy, final BeanInstanceProducer fallbackProducer) {
            this.name = name;
            this.beanType = beanType;
            this.lifecycleStrategy = lifecycleStrategy;
            this.fallbackProducer = fallbackProducer;
        }
        
        @Override
        public void initialize() {
            if (this.delegateContainedBean == null) {
                (this.delegateContainedBean = this.lifecycleStrategy.createBean(this.name, this.beanType, this.fallbackProducer, CdiBeanContainerExtendedAccessImpl.this.DUMMY_BEAN_CONTAINER)).initialize();
            }
        }
        
        @Override
        public B getBeanInstance() {
            if (this.delegateContainedBean == null) {
                this.initialize();
            }
            return this.delegateContainedBean.getBeanInstance();
        }
        
        @Override
        public void release() {
            this.delegateContainedBean.release();
            this.delegateContainedBean = null;
        }
    }
}
