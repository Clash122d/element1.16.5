// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.beans;

import java.beans.BeanInfo;
import java.beans.IntrospectionException;
import java.lang.reflect.InvocationTargetException;
import java.beans.Introspector;

public class BeanInfoHelper
{
    private final Class beanClass;
    private final Class stopClass;
    
    public BeanInfoHelper(final Class beanClass) {
        this(beanClass, Object.class);
    }
    
    public BeanInfoHelper(final Class beanClass, final Class stopClass) {
        this.beanClass = beanClass;
        this.stopClass = stopClass;
    }
    
    public void applyToBeanInfo(final Object bean, final BeanInfoDelegate delegate) {
        if (!this.beanClass.isInstance(bean)) {
            throw new BeanIntrospectionException("Bean [" + bean + "] was not of declared bean type [" + this.beanClass.getName());
        }
        visitBeanInfo(this.beanClass, this.stopClass, delegate);
    }
    
    public static void visitBeanInfo(final Class<?> beanClass, final BeanInfoDelegate delegate) {
        visitBeanInfo(beanClass, Object.class, delegate);
    }
    
    public static void visitBeanInfo(final Class beanClass, final Class stopClass, final BeanInfoDelegate delegate) {
        try {
            final BeanInfo info = Introspector.getBeanInfo(beanClass, stopClass);
            try {
                delegate.processBeanInfo(info);
            }
            catch (final RuntimeException e) {
                throw e;
            }
            catch (final InvocationTargetException e2) {
                throw new BeanIntrospectionException("Error delegating bean info use", e2.getTargetException());
            }
            catch (final Exception e3) {
                throw new BeanIntrospectionException("Error delegating bean info use", e3);
            }
            finally {
                Introspector.flushFromCaches(beanClass);
            }
        }
        catch (final IntrospectionException e4) {
            throw new BeanIntrospectionException("Unable to determine bean info from class [" + beanClass.getName(), (Throwable)e4);
        }
    }
    
    public static <T> T visitBeanInfo(final Class beanClass, final ReturningBeanInfoDelegate<T> delegate) {
        return visitBeanInfo(beanClass, null, delegate);
    }
    
    public static <T> T visitBeanInfo(final Class beanClass, final Class stopClass, final ReturningBeanInfoDelegate<T> delegate) {
        try {
            final BeanInfo info = Introspector.getBeanInfo(beanClass, stopClass);
            try {
                return delegate.processBeanInfo(info);
            }
            catch (final RuntimeException e) {
                throw e;
            }
            catch (final InvocationTargetException e2) {
                throw new BeanIntrospectionException("Error delegating bean info use", e2.getTargetException());
            }
            catch (final Exception e3) {
                throw new BeanIntrospectionException("Error delegating bean info use", e3);
            }
            finally {
                Introspector.flushFromCaches(beanClass);
            }
        }
        catch (final IntrospectionException e4) {
            throw new BeanIntrospectionException("Unable to determine bean info from class [" + beanClass.getName(), (Throwable)e4);
        }
    }
    
    public interface ReturningBeanInfoDelegate<T>
    {
        T processBeanInfo(final BeanInfo p0) throws Exception;
    }
    
    public interface BeanInfoDelegate
    {
        void processBeanInfo(final BeanInfo p0) throws Exception;
    }
}
