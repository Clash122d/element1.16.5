// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.shadow;

import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.Optional;
import java.util.Objects;
import java.util.Collection;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.Arrays;
import java.util.List;

final class TargetLookup implements TargetResolver
{
    private final List<TargetResolver> resolvers;
    
    TargetLookup() {
        this.resolvers = new CopyOnWriteArrayList<TargetResolver>(Arrays.asList(ClassTarget.RESOLVER, Target.RESOLVER, DynamicClassTarget.RESOLVER, DynamicMethodTarget.RESOLVER, DynamicFieldTarget.RESOLVER, FuzzyFieldTargetResolver.INSTANCE));
    }
    
    public void registerResolver(final TargetResolver targetResolver) {
        Objects.requireNonNull(targetResolver, "targetResolver");
        if (!this.resolvers.contains(targetResolver)) {
            this.resolvers.add(0, targetResolver);
        }
    }
    
    @Override
    public Optional<Class<?>> lookupClass(final Class<? extends Shadow> shadowClass) throws ClassNotFoundException {
        for (final TargetResolver resolver : this.resolvers) {
            final Optional<Class<?>> result = resolver.lookupClass(shadowClass);
            if (result.isPresent()) {
                return result;
            }
        }
        return Optional.empty();
    }
    
    @Override
    public Optional<String> lookupMethod(final Method shadowMethod, final Class<? extends Shadow> shadowClass, final Class<?> targetClass) {
        for (final TargetResolver resolver : this.resolvers) {
            final Optional<String> result = resolver.lookupMethod(shadowMethod, shadowClass, targetClass);
            if (result.isPresent()) {
                return result;
            }
        }
        return Optional.empty();
    }
    
    @Override
    public Optional<String> lookupField(final Method shadowMethod, final Class<? extends Shadow> shadowClass, final Class<?> targetClass) {
        for (final TargetResolver resolver : this.resolvers) {
            final Optional<String> result = resolver.lookupField(shadowMethod, shadowClass, targetClass);
            if (result.isPresent()) {
                return result;
            }
        }
        return Optional.empty();
    }
}
