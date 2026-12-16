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
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.Getter;

final class EmbeddableCallback extends AbstractCallback
{
    private final Getter embeddableGetter;
    private final Method callbackMethod;
    
    private EmbeddableCallback(final Getter embeddableGetter, final Method callbackMethod, final CallbackType callbackType) {
        super(callbackType);
        this.embeddableGetter = embeddableGetter;
        this.callbackMethod = callbackMethod;
    }
    
    @Override
    public boolean performCallback(final Object entity) {
        try {
            final Object embeddable = this.embeddableGetter.get(entity);
            if (embeddable != null) {
                this.callbackMethod.invoke(embeddable, new Object[0]);
            }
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
        private final Getter embeddableGetter;
        private final Method callbackMethod;
        private final CallbackType callbackType;
        
        public Definition(final Getter embeddableGetter, final Method callbackMethod, final CallbackType callbackType) {
            this.embeddableGetter = embeddableGetter;
            this.callbackMethod = callbackMethod;
            this.callbackType = callbackType;
        }
        
        @Override
        public Callback createCallback(final ManagedBeanRegistry beanRegistry) {
            return new EmbeddableCallback(this.embeddableGetter, this.callbackMethod, this.callbackType);
        }
    }
}
