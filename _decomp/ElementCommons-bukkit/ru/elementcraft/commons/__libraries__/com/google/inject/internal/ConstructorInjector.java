// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import java.lang.reflect.InvocationTargetException;
import ru.elementcraft.commons.__libraries__.javax.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Dependency;
import java.util.Collection;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.InjectionPoint;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableSet;

final class ConstructorInjector<T>
{
    private final ImmutableSet<InjectionPoint> injectableMembers;
    private final SingleParameterInjector<?>[] parameterInjectors;
    private final ConstructionProxy<T> constructionProxy;
    private final MembersInjectorImpl<T> membersInjector;
    
    ConstructorInjector(final Set<InjectionPoint> injectableMembers, final ConstructionProxy<T> constructionProxy, final SingleParameterInjector<?>[] parameterInjectors, final MembersInjectorImpl<T> membersInjector) {
        this.injectableMembers = ImmutableSet.copyOf((Collection<? extends InjectionPoint>)injectableMembers);
        this.constructionProxy = constructionProxy;
        this.parameterInjectors = parameterInjectors;
        this.membersInjector = membersInjector;
    }
    
    public ImmutableSet<InjectionPoint> getInjectableMembers() {
        return this.injectableMembers;
    }
    
    ConstructionProxy<T> getConstructionProxy() {
        return this.constructionProxy;
    }
    
    Object construct(final InternalContext context, final Dependency<?> dependency, @Nullable final ProvisionListenerStackCallback<T> provisionCallback) throws InternalProvisionException {
        final ConstructionContext<T> constructionContext = context.getConstructionContext(this);
        if (constructionContext.isConstructing()) {
            return constructionContext.createProxy(context.getInjectorOptions(), dependency.getKey().getTypeLiteral().getRawType());
        }
        final T t = constructionContext.getCurrentReference();
        if (t != null) {
            if (context.getInjectorOptions().disableCircularProxies) {
                throw InternalProvisionException.circularDependenciesDisabled(dependency.getKey().getTypeLiteral().getRawType());
            }
            return t;
        }
        else {
            constructionContext.startConstruction();
            try {
                if (provisionCallback == null) {
                    return this.provision(context, (ConstructionContext<Object>)constructionContext);
                }
                return provisionCallback.provision(context, new ProvisionListenerStackCallback.ProvisionCallback<T>() {
                    @Override
                    public T call() throws InternalProvisionException {
                        return (T)ConstructorInjector.this.provision(context, constructionContext);
                    }
                });
            }
            finally {
                constructionContext.finishConstruction();
            }
        }
    }
    
    private T provision(final InternalContext context, final ConstructionContext<T> constructionContext) throws InternalProvisionException {
        try {
            T t;
            try {
                final Object[] parameters = SingleParameterInjector.getAll(context, this.parameterInjectors);
                t = this.constructionProxy.newInstance(parameters);
                constructionContext.setProxyDelegates(t);
            }
            finally {
                constructionContext.finishConstruction();
            }
            constructionContext.setCurrentReference(t);
            final MembersInjectorImpl<T> localMembersInjector = this.membersInjector;
            localMembersInjector.injectMembers(t, context, false);
            localMembersInjector.notifyListeners(t);
            return t;
        }
        catch (final InvocationTargetException userException) {
            final Throwable cause = (userException.getCause() != null) ? userException.getCause() : userException;
            throw InternalProvisionException.errorInjectingConstructor(cause).addSource(this.constructionProxy.getInjectionPoint());
        }
        finally {
            constructionContext.removeCurrentReference();
        }
    }
}
