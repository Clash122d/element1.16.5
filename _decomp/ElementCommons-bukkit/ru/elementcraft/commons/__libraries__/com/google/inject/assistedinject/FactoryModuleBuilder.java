// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.assistedinject;

import ru.elementcraft.commons.__libraries__.com.google.inject.Provider;
import ru.elementcraft.commons.__libraries__.com.google.inject.AbstractModule;
import ru.elementcraft.commons.__libraries__.com.google.inject.Module;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;
import ru.elementcraft.commons.__libraries__.com.google.inject.TypeLiteral;
import java.lang.invoke.MethodHandles;

public final class FactoryModuleBuilder
{
    private final BindingCollector bindings;
    private MethodHandles.Lookup lookups;
    
    public FactoryModuleBuilder() {
        this.bindings = new BindingCollector();
    }
    
    public <T> FactoryModuleBuilder implement(final Class<T> source, final Class<? extends T> target) {
        return this.implement(source, (TypeLiteral<? extends T>)TypeLiteral.get((Class<? extends T>)target));
    }
    
    public <T> FactoryModuleBuilder implement(final Class<T> source, final TypeLiteral<? extends T> target) {
        return this.implement((TypeLiteral<Object>)TypeLiteral.get((Class<T>)source), target);
    }
    
    public <T> FactoryModuleBuilder implement(final TypeLiteral<T> source, final Class<? extends T> target) {
        return this.implement(source, (TypeLiteral<? extends T>)TypeLiteral.get((Class<? extends T>)target));
    }
    
    public <T> FactoryModuleBuilder implement(final TypeLiteral<T> source, final TypeLiteral<? extends T> target) {
        return this.implement((Key<Object>)Key.get((TypeLiteral<T>)source), target);
    }
    
    public <T> FactoryModuleBuilder implement(final Class<T> source, final Annotation annotation, final Class<? extends T> target) {
        return this.implement(source, annotation, (TypeLiteral<? extends T>)TypeLiteral.get((Class<? extends T>)target));
    }
    
    public <T> FactoryModuleBuilder implement(final Class<T> source, final Annotation annotation, final TypeLiteral<? extends T> target) {
        return this.implement((TypeLiteral<Object>)TypeLiteral.get((Class<T>)source), annotation, target);
    }
    
    public <T> FactoryModuleBuilder implement(final TypeLiteral<T> source, final Annotation annotation, final Class<? extends T> target) {
        return this.implement(source, annotation, (TypeLiteral<? extends T>)TypeLiteral.get((Class<? extends T>)target));
    }
    
    public <T> FactoryModuleBuilder implement(final TypeLiteral<T> source, final Annotation annotation, final TypeLiteral<? extends T> target) {
        return this.implement((Key<Object>)Key.get((TypeLiteral<T>)source, annotation), target);
    }
    
    public <T> FactoryModuleBuilder implement(final Class<T> source, final Class<? extends Annotation> annotationType, final Class<? extends T> target) {
        return this.implement(source, annotationType, (TypeLiteral<? extends T>)TypeLiteral.get((Class<? extends T>)target));
    }
    
    public <T> FactoryModuleBuilder implement(final Class<T> source, final Class<? extends Annotation> annotationType, final TypeLiteral<? extends T> target) {
        return this.implement((TypeLiteral<Object>)TypeLiteral.get((Class<T>)source), annotationType, target);
    }
    
    public <T> FactoryModuleBuilder implement(final TypeLiteral<T> source, final Class<? extends Annotation> annotationType, final Class<? extends T> target) {
        return this.implement(source, annotationType, (TypeLiteral<? extends T>)TypeLiteral.get((Class<? extends T>)target));
    }
    
    public <T> FactoryModuleBuilder implement(final TypeLiteral<T> source, final Class<? extends Annotation> annotationType, final TypeLiteral<? extends T> target) {
        return this.implement((Key<Object>)Key.get((TypeLiteral<T>)source, annotationType), target);
    }
    
    public <T> FactoryModuleBuilder implement(final Key<T> source, final Class<? extends T> target) {
        return this.implement(source, (TypeLiteral<? extends T>)TypeLiteral.get((Class<? extends T>)target));
    }
    
    public <T> FactoryModuleBuilder implement(final Key<T> source, final TypeLiteral<? extends T> target) {
        this.bindings.addBinding(source, target);
        return this;
    }
    
    public <T> FactoryModuleBuilder withLookups(final MethodHandles.Lookup lookups) {
        this.lookups = lookups;
        return this;
    }
    
    public <F> Module build(final Class<F> factoryInterface) {
        return this.build((TypeLiteral<Object>)TypeLiteral.get((Class<F>)factoryInterface));
    }
    
    public <F> Module build(final TypeLiteral<F> factoryInterface) {
        return this.build((Key<Object>)Key.get((TypeLiteral<F>)factoryInterface));
    }
    
    public <F> Module build(final Key<F> factoryInterface) {
        return new AbstractModule() {
            @Override
            protected void configure() {
                final Provider<F> provider = new FactoryProvider2<F>(factoryInterface, FactoryModuleBuilder.this.bindings, FactoryModuleBuilder.this.lookups);
                this.binder().skipSources(this.getClass()).bind((Key<Object>)factoryInterface).toProvider(provider);
            }
        };
    }
}
