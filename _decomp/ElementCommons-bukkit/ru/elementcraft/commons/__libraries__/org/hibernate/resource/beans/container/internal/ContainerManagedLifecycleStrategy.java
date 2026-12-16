// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.internal;

import java.lang.annotation.Annotation;
import jakarta.enterprise.context.ContextNotActiveException;
import jakarta.enterprise.inject.Instance;
import jakarta.enterprise.inject.spi.BeanManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.spi.ContainedBeanImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.spi.BeanContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.BeanInstanceProducer;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.spi.BeanLifecycleStrategy;

public class ContainerManagedLifecycleStrategy implements BeanLifecycleStrategy
{
    private static final Logger log;
    public static final ContainerManagedLifecycleStrategy INSTANCE;
    
    private ContainerManagedLifecycleStrategy() {
    }
    
    @Override
    public <B> ContainedBeanImplementor<B> createBean(final Class<B> beanClass, final BeanInstanceProducer fallbackProducer, final BeanContainer beanContainer) {
        return new BeanImpl<B>(beanClass, fallbackProducer, ((CdiBasedBeanContainer)beanContainer).getUsableBeanManager());
    }
    
    @Override
    public <B> ContainedBeanImplementor<B> createBean(final String beanName, final Class<B> beanClass, final BeanInstanceProducer fallbackProducer, final BeanContainer beanContainer) {
        return new NamedBeanImpl<B>(beanName, beanClass, fallbackProducer, ((CdiBasedBeanContainer)beanContainer).getUsableBeanManager());
    }
    
    static {
        log = Logger.getLogger(ContainerManagedLifecycleStrategy.class);
        INSTANCE = new ContainerManagedLifecycleStrategy();
    }
    
    private abstract static class AbstractBeanImpl<B> implements ContainedBeanImplementor<B>
    {
        final Class<B> beanType;
        BeanInstanceProducer fallbackProducer;
        BeanManager beanManager;
        Instance<B> instance;
        B beanInstance;
        
        private AbstractBeanImpl(final Class<B> beanType, final BeanInstanceProducer fallbackProducer, final BeanManager beanManager) {
            this.beanType = beanType;
            this.fallbackProducer = fallbackProducer;
            this.beanManager = beanManager;
        }
        
        @Override
        public B getBeanInstance() {
            if (this.beanInstance == null) {
                this.initialize();
            }
            return this.beanInstance;
        }
        
        @Override
        public void initialize() {
            if (this.beanInstance != null) {
                return;
            }
            try {
                this.instance = this.resolveContainerInstance();
                this.beanInstance = (B)this.instance.get();
            }
            catch (final NotYetReadyException e) {
                throw e;
            }
            catch (final Exception e2) {
                ContainerManagedLifecycleStrategy.log.debug("Error resolving CDI bean - using fallback");
                this.beanInstance = this.produceFallbackInstance();
                this.instance = null;
            }
            this.beanManager = null;
        }
        
        protected abstract Instance<B> resolveContainerInstance();
        
        @Override
        public void release() {
            if (this.beanInstance == null) {
                return;
            }
            try {
                if (this.instance == null) {
                    return;
                }
                this.instance.destroy((Object)this.beanInstance);
            }
            catch (final ContextNotActiveException e) {
                ContainerManagedLifecycleStrategy.log.debugf("Error destroying managed bean instance [%s] - the context is not active anymore. The instance must have been destroyed already - ignoring.", this.instance, e);
            }
            finally {
                this.beanInstance = null;
                this.instance = null;
                this.beanManager = null;
                this.fallbackProducer = null;
            }
        }
        
        protected abstract B produceFallbackInstance();
    }
    
    private static class BeanImpl<B> extends AbstractBeanImpl<B>
    {
        private BeanImpl(final Class<B> beanType, final BeanInstanceProducer fallbackProducer, final BeanManager beanManager) {
            super(beanType, fallbackProducer, beanManager);
        }
        
        @Override
        protected Instance<B> resolveContainerInstance() {
            Instance<Object> root;
            try {
                root = (Instance<Object>)this.beanManager.createInstance();
            }
            catch (final Exception e) {
                throw new NotYetReadyException(e);
            }
            try {
                return (Instance<B>)root.select((Class)this.beanType, new Annotation[0]);
            }
            catch (final Exception e) {
                throw new NoSuchBeanException("Bean class not known to CDI : " + this.beanType.getName(), (Throwable)e);
            }
        }
        
        @Override
        protected B produceFallbackInstance() {
            return this.fallbackProducer.produceBeanInstance(this.beanType);
        }
    }
    
    private static class NamedBeanImpl<B> extends AbstractBeanImpl<B>
    {
        private final String beanName;
        
        private NamedBeanImpl(final String beanName, final Class<B> beanType, final BeanInstanceProducer fallbackProducer, final BeanManager beanManager) {
            super(beanType, fallbackProducer, beanManager);
            this.beanName = beanName;
        }
        
        @Override
        protected Instance<B> resolveContainerInstance() {
            Instance root;
            try {
                root = this.beanManager.createInstance();
            }
            catch (final Exception e) {
                throw new NotYetReadyException(e);
            }
            try {
                return (Instance<B>)root.select((Class)this.beanType, new Annotation[] { new NamedBeanQualifier(this.beanName) });
            }
            catch (final Exception e) {
                throw new NoSuchBeanException("Bean class not known to CDI : " + this.beanType.getName(), (Throwable)e);
            }
        }
        
        @Override
        protected B produceFallbackInstance() {
            return this.fallbackProducer.produceBeanInstance(this.beanName, this.beanType);
        }
    }
}
