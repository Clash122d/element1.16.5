// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.internal;

import java.util.Set;
import java.util.stream.Collector;
import java.util.stream.Stream;
import com.sekwah.advancedportals.shadowed.guava.collect.ImmutableList;
import com.sekwah.advancedportals.shadowed.inject.TypeLiteral;
import com.sekwah.advancedportals.shadowed.inject.spi.InjectionPoint;

final class ConstructorInjectorStore
{
    private final InjectorImpl injector;
    private final FailableCache<InjectionPoint, ConstructorInjector<?>> cache;
    
    ConstructorInjectorStore(final InjectorImpl injector) {
        this.cache = new FailableCache<InjectionPoint, ConstructorInjector<?>>() {
            @Override
            protected ConstructorInjector<?> create(final InjectionPoint constructorInjector, final Errors errors) throws ErrorsException {
                return ConstructorInjectorStore.this.createConstructor(constructorInjector, errors);
            }
        };
        this.injector = injector;
    }
    
    public ConstructorInjector<?> get(final InjectionPoint constructorInjector, final Errors errors) throws ErrorsException {
        return this.cache.get(constructorInjector, errors);
    }
    
    boolean remove(final InjectionPoint ip) {
        return this.cache.remove(ip);
    }
    
    private <T> ConstructorInjector<T> createConstructor(final InjectionPoint injectionPoint, final Errors errors) throws ErrorsException {
        final int numErrorsBefore = errors.size();
        final SingleParameterInjector<?>[] constructorParameterInjectors = this.injector.getParametersInjectors(injectionPoint.getDependencies(), errors);
        final MembersInjectorImpl<T> membersInjector = this.injector.membersInjectorStore.get(injectionPoint.getDeclaringType(), errors);
        ConstructionProxyFactory<T> factory = null;
        if (InternalFlags.isBytecodeGenEnabled()) {
            final ImmutableList<MethodAspect> injectorAspects = this.injector.getBindingData().getMethodAspects();
            final ImmutableList<MethodAspect> methodAspects = (ImmutableList<MethodAspect>)(membersInjector.getAddedAspects().isEmpty() ? injectorAspects : ((ImmutableList<? super Object>)Stream.concat(injectorAspects.stream(), membersInjector.getAddedAspects().stream()).collect((Collector<? super Object, ?, ImmutableList<? super Object>>)ImmutableList.toImmutableList())));
            factory = new ProxyFactory<T>(injectionPoint, methodAspects);
        }
        else {
            factory = new DefaultConstructionProxyFactory<T>(injectionPoint);
        }
        errors.throwIfNewErrors(numErrorsBefore);
        return new ConstructorInjector<T>(membersInjector.getInjectionPoints(), factory.create(), constructorParameterInjectors, membersInjector);
    }
}
