// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableList;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Sets;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.inject.Binding;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.ProvisionListener;

final class ProvisionListenerStackCallback<T>
{
    private static final ProvisionListener[] EMPTY_LISTENER;
    private static final ProvisionListenerStackCallback<?> EMPTY_CALLBACK;
    private final ProvisionListener[] listeners;
    private final Binding<T> binding;
    
    public static <T> ProvisionListenerStackCallback<T> emptyListener() {
        return (ProvisionListenerStackCallback<T>)ProvisionListenerStackCallback.EMPTY_CALLBACK;
    }
    
    public ProvisionListenerStackCallback(final Binding<T> binding, final List<ProvisionListener> listeners) {
        this.binding = binding;
        if (listeners.isEmpty()) {
            this.listeners = ProvisionListenerStackCallback.EMPTY_LISTENER;
        }
        else {
            final Set<ProvisionListener> deDuplicated = (Set<ProvisionListener>)Sets.newLinkedHashSet((Iterable<?>)listeners);
            this.listeners = deDuplicated.toArray(new ProvisionListener[deDuplicated.size()]);
        }
    }
    
    public boolean hasListeners() {
        return this.listeners.length > 0;
    }
    
    public T provision(final InternalContext context, final ProvisionCallback<T> callable) throws InternalProvisionException {
        final Provision provision = new Provision(callable);
        RuntimeException caught = null;
        try {
            provision.provision();
        }
        catch (final RuntimeException t) {
            caught = t;
        }
        if (provision.exceptionDuringProvision != null) {
            throw provision.exceptionDuringProvision;
        }
        if (caught != null) {
            final Object listener = (provision.erredListener != null) ? provision.erredListener.getClass() : "(unknown)";
            throw InternalProvisionException.errorInUserCode(ErrorId.OTHER, caught, "Error notifying ProvisionListener %s of %s.\n Reason: %s", listener, this.binding.getKey(), caught);
        }
        return provision.result;
    }
    
    static {
        EMPTY_LISTENER = new ProvisionListener[0];
        EMPTY_CALLBACK = new ProvisionListenerStackCallback<Object>(null, (List<ProvisionListener>)ImmutableList.of());
    }
    
    private class Provision extends ProvisionListener.ProvisionInvocation<T>
    {
        final ProvisionCallback<T> callable;
        int index;
        T result;
        InternalProvisionException exceptionDuringProvision;
        ProvisionListener erredListener;
        
        public Provision(final ProvisionCallback<T> callable) {
            this.index = -1;
            this.callable = callable;
        }
        
        @Override
        public T provision() {
            ++this.index;
            if (this.index == ProvisionListenerStackCallback.this.listeners.length) {
                try {
                    this.result = this.callable.call();
                    return this.result;
                }
                catch (final InternalProvisionException ipe) {
                    this.exceptionDuringProvision = ipe;
                    throw ipe.toProvisionException();
                }
            }
            if (this.index >= ProvisionListenerStackCallback.this.listeners.length) {
                throw new IllegalStateException("Already provisioned in this listener.");
            }
            final int currentIdx = this.index;
            try {
                ProvisionListenerStackCallback.this.listeners[this.index].onProvision((ProvisionListener.ProvisionInvocation<Object>)this);
            }
            catch (final RuntimeException re) {
                this.erredListener = ProvisionListenerStackCallback.this.listeners[currentIdx];
                throw re;
            }
            if (currentIdx == this.index) {
                this.provision();
            }
            return this.result;
        }
        
        @Override
        public Binding<T> getBinding() {
            return ProvisionListenerStackCallback.this.binding;
        }
    }
    
    public interface ProvisionCallback<T>
    {
        T call() throws InternalProvisionException;
    }
}
