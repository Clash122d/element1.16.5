// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import java.util.Iterator;
import java.lang.reflect.InvocationHandler;
import java.util.ArrayList;
import java.util.List;

final class ConstructionContext<T>
{
    T currentReference;
    boolean constructing;
    List<DelegatingInvocationHandler<T>> invocationHandlers;
    
    public T getCurrentReference() {
        return this.currentReference;
    }
    
    public void removeCurrentReference() {
        this.currentReference = null;
    }
    
    public void setCurrentReference(final T currentReference) {
        this.currentReference = currentReference;
    }
    
    public boolean isConstructing() {
        return this.constructing;
    }
    
    public void startConstruction() {
        this.constructing = true;
    }
    
    public void finishConstruction() {
        this.constructing = false;
        this.invocationHandlers = null;
    }
    
    public Object createProxy(final InjectorImpl.InjectorOptions injectorOptions, final Class<?> expectedType) throws InternalProvisionException {
        if (injectorOptions.disableCircularProxies) {
            throw InternalProvisionException.circularDependenciesDisabled(expectedType);
        }
        if (!expectedType.isInterface()) {
            throw InternalProvisionException.cannotProxyClass(expectedType);
        }
        if (this.invocationHandlers == null) {
            this.invocationHandlers = new ArrayList<DelegatingInvocationHandler<T>>();
        }
        final DelegatingInvocationHandler<T> invocationHandler = new DelegatingInvocationHandler<T>();
        this.invocationHandlers.add(invocationHandler);
        return BytecodeGen.newCircularProxy(expectedType, invocationHandler);
    }
    
    public void setProxyDelegates(final T delegate) {
        if (this.invocationHandlers != null) {
            for (final DelegatingInvocationHandler<T> handler : this.invocationHandlers) {
                handler.setDelegate(delegate);
            }
            this.invocationHandlers = null;
        }
    }
}
