// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.jpa.event.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.event.spi.Callback;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBeanRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.event.spi.CallbackDefinition;
import java.lang.reflect.InvocationTargetException;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.event.spi.CallbackType;
import java.lang.reflect.Method;

final class EntityCallback extends AbstractCallback
{
    private final Method callbackMethod;
    
    private EntityCallback(final Method callbackMethod, final CallbackType callbackType) {
        super(callbackType);
        this.callbackMethod = callbackMethod;
    }
    
    @Override
    public boolean performCallback(final Object entity) {
        try {
            this.callbackMethod.invoke(entity, new Object[0]);
            return true;
        }
        catch (final InvocationTargetException e) {
            if (e.getTargetException() instanceof RuntimeException) {
                throw (RuntimeException)e.getTargetException();
            }
            throw new RuntimeException(e.getTargetException());
        }
        catch (final Exception e2) {
            throw new RuntimeException(e2);
        }
    }
    
    public static class Definition implements CallbackDefinition
    {
        private final Method callbackMethod;
        private final CallbackType callbackType;
        
        public Definition(final Method callbackMethod, final CallbackType callbackType) {
            this.callbackMethod = callbackMethod;
            this.callbackType = callbackType;
        }
        
        @Override
        public Callback createCallback(final ManagedBeanRegistry beanRegistry) {
            return new EntityCallback(this.callbackMethod, this.callbackType);
        }
    }
}
