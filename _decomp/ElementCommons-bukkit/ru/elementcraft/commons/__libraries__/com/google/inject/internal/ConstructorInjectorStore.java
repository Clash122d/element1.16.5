// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import java.util.Set;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Function;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.InterceptorBinding;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Lists;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableList;
import ru.elementcraft.commons.__libraries__.com.google.inject.TypeLiteral;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.InjectionPoint;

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
    
    boolean isLoading(final InjectionPoint ip) {
        return this.cache.isLoading(ip);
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
            final ImmutableList<InterceptorBinding> injectorBindings = this.injector.getBindingData().getInterceptorBindings();
            final ImmutableList<MethodAspect> methodAspects = ImmutableList.builder().addAll((Iterable<? extends MethodAspect>)Lists.transform((List<InterceptorBinding>)injectorBindings, (Function<? super InterceptorBinding, ?>)MethodAspect::fromBinding)).addAll(membersInjector.getAddedAspects()).build();
            factory = new ProxyFactory<T>(injectionPoint, methodAspects);
        }
        else {
            factory = new DefaultConstructionProxyFactory<T>(injectionPoint);
        }
        errors.throwIfNewErrors(numErrorsBefore);
        return new ConstructorInjector<T>(membersInjector.getInjectionPoints(), factory.create(), constructorParameterInjectors, membersInjector);
    }
}
