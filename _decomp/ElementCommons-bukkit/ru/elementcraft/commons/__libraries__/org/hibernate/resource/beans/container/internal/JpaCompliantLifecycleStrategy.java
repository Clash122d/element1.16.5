// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.internal;

import java.util.Set;
import java.lang.reflect.Type;
import java.lang.annotation.Annotation;
import jakarta.enterprise.context.spi.Contextual;
import jakarta.enterprise.inject.spi.Bean;
import jakarta.enterprise.inject.spi.AnnotatedType;
import jakarta.enterprise.context.spi.CreationalContext;
import jakarta.enterprise.inject.spi.InjectionTarget;
import jakarta.enterprise.inject.spi.BeanManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.spi.ContainedBeanImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.spi.BeanContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.BeanInstanceProducer;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.spi.BeanLifecycleStrategy;

public class JpaCompliantLifecycleStrategy implements BeanLifecycleStrategy
{
    private static final Logger log;
    public static final JpaCompliantLifecycleStrategy INSTANCE;
    
    private JpaCompliantLifecycleStrategy() {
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
        log = Logger.getLogger(JpaCompliantLifecycleStrategy.class);
        INSTANCE = new JpaCompliantLifecycleStrategy();
    }
    
    private static class BeanImpl<B> implements ContainedBeanImplementor<B>
    {
        private final Class<B> beanType;
        private final BeanInstanceProducer fallbackProducer;
        private BeanManager beanManager;
        private InjectionTarget<B> injectionTarget;
        private CreationalContext<B> creationalContext;
        private B beanInstance;
        
        public BeanImpl(final Class<B> beanType, final BeanInstanceProducer fallbackProducer, final BeanManager beanManager) {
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
            if (this.beanManager == null) {
                try {
                    this.beanInstance = this.fallbackProducer.produceBeanInstance(this.beanType);
                    return;
                }
                catch (final Exception e) {
                    throw new IllegalStateException("CDI BeanManager is not known to be ready for use and the fallback-producer was unable to create the bean", new NotYetReadyException(e));
                }
            }
            AnnotatedType<B> annotatedType;
            try {
                annotatedType = (AnnotatedType<B>)this.beanManager.createAnnotatedType((Class)this.beanType);
            }
            catch (final Exception e2) {
                throw new IllegalStateException(new NotYetReadyException(e2));
            }
            try {
                this.injectionTarget = (InjectionTarget<B>)this.beanManager.getInjectionTargetFactory((AnnotatedType)annotatedType).createInjectionTarget((Bean)null);
                this.creationalContext = (CreationalContext<B>)this.beanManager.createCreationalContext((Contextual)null);
                this.beanInstance = (B)this.injectionTarget.produce((CreationalContext)this.creationalContext);
                this.injectionTarget.inject((Object)this.beanInstance, (CreationalContext)this.creationalContext);
                this.injectionTarget.postConstruct((Object)this.beanInstance);
            }
            catch (final NotYetReadyException e3) {
                throw e3;
            }
            catch (final Exception e2) {
                JpaCompliantLifecycleStrategy.log.debugf("Error resolving CDI bean [%s] - using fallback", this.beanType.getName());
                this.beanInstance = this.fallbackProducer.produceBeanInstance(this.beanType);
                try {
                    if (this.creationalContext != null) {
                        this.creationalContext.release();
                    }
                }
                catch (final Exception ex) {}
                this.creationalContext = null;
                this.injectionTarget = null;
            }
            this.beanManager = null;
        }
        
        @Override
        public void release() {
            if (this.beanInstance == null) {
                return;
            }
            try {
                if (this.injectionTarget == null) {
                    return;
                }
                this.injectionTarget.preDestroy((Object)this.beanInstance);
                this.injectionTarget.dispose((Object)this.beanInstance);
                this.creationalContext.release();
            }
            catch (final Exception ex) {}
            finally {
                this.beanInstance = null;
                this.creationalContext = null;
                this.injectionTarget = null;
            }
        }
    }
    
    private static class NamedBeanImpl<B> implements ContainedBeanImplementor<B>
    {
        private final Class<B> beanType;
        private final String beanName;
        private final BeanInstanceProducer fallbackProducer;
        private BeanManager beanManager;
        private Bean<B> bean;
        private CreationalContext<B> creationalContext;
        private B beanInstance;
        
        private NamedBeanImpl(final String beanName, final Class<B> beanType, final BeanInstanceProducer fallbackProducer, final BeanManager beanManager) {
            this.beanName = beanName;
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
            if (this.beanManager == null) {
                try {
                    this.beanInstance = this.fallbackProducer.produceBeanInstance(this.beanType);
                    return;
                }
                catch (final Exception e) {
                    throw new IllegalStateException("CDI BeanManager is not known to be ready for use and the fallback-producer was unable to create the bean", new NotYetReadyException(e));
                }
            }
            try {
                this.creationalContext = (CreationalContext<B>)this.beanManager.createCreationalContext((Contextual)null);
            }
            catch (final Exception e) {
                throw new NotYetReadyException(e);
            }
            try {
                final Set<Bean<?>> beans = this.beanManager.getBeans((Type)this.beanType, new Annotation[] { new NamedBeanQualifier(this.beanName) });
                this.bean = (Bean<B>)this.beanManager.resolve((Set)beans);
                this.beanInstance = (B)this.bean.create((CreationalContext)this.creationalContext);
            }
            catch (final Exception e) {
                JpaCompliantLifecycleStrategy.log.debugf("Error resolving CDI bean [%s] - using fallback", this.beanName);
                this.beanInstance = this.fallbackProducer.produceBeanInstance(this.beanName, this.beanType);
                try {
                    if (this.creationalContext != null) {
                        this.creationalContext.release();
                    }
                }
                catch (final Exception ex) {}
                this.creationalContext = null;
                this.bean = null;
            }
        }
        
        @Override
        public void release() {
            if (this.beanInstance == null) {
                return;
            }
            try {
                if (this.bean == null) {
                    return;
                }
                this.bean.destroy((Object)this.beanInstance, (CreationalContext)this.creationalContext);
            }
            catch (final Exception ex) {}
            finally {
                if (this.creationalContext != null) {
                    try {
                        this.creationalContext.release();
                    }
                    catch (final Exception ex2) {}
                }
                this.beanInstance = null;
                this.creationalContext = null;
                this.bean = null;
                this.beanManager = null;
            }
        }
    }
}
