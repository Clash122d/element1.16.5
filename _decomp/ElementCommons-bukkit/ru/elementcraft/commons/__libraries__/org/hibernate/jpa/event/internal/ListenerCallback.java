// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.jpa.event.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.event.spi.Callback;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBeanRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.event.spi.CallbackDefinition;
import java.lang.reflect.InvocationTargetException;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.event.spi.CallbackType;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBean;
import java.lang.reflect.Method;

class ListenerCallback extends AbstractCallback
{
    private final Method callbackMethod;
    private final ManagedBean<?> listenerManagedBean;
    
    ListenerCallback(final ManagedBean<?> listenerManagedBean, final Method callbackMethod, final CallbackType callbackType) {
        super(callbackType);
        this.listenerManagedBean = listenerManagedBean;
        this.callbackMethod = callbackMethod;
    }
    
    @Override
    public boolean performCallback(final Object entity) {
        try {
            this.callbackMethod.invoke(this.listenerManagedBean.getBeanInstance(), entity);
            return true;
        }
        catch (final InvocationTargetException e) {
            if (e.getTargetException() instanceof RuntimeException) {
                throw (RuntimeException)e.getTargetException();
            }
            throw new RuntimeException(e.getTargetException());
        }
        catch (final RuntimeException e2) {
            throw e2;
        }
        catch (final Exception e3) {
            throw new RuntimeException(e3);
        }
    }
    
    public static class Definition implements CallbackDefinition
    {
        private final Class<?> listenerClass;
        private final Method callbackMethod;
        private final CallbackType callbackType;
        
        public Definition(final Class<?> listenerClass, final Method callbackMethod, final CallbackType callbackType) {
            this.listenerClass = listenerClass;
            this.callbackMethod = callbackMethod;
            this.callbackType = callbackType;
        }
        
        @Override
        public Callback createCallback(final ManagedBeanRegistry beanRegistry) {
            return new ListenerCallback(beanRegistry.getBean(this.listenerClass), this.callbackMethod, this.callbackType);
        }
    }
}
