// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject;

import ru.elementcraft.commons.__libraries__.com.google.inject.spi.ProvisionListener;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.TypeListener;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.TypeConverter;
import ru.elementcraft.commons.__libraries__.org.aopalliance.intercept.MethodInterceptor;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.com.google.inject.matcher.Matcher;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Message;
import ru.elementcraft.commons.__libraries__.com.google.inject.binder.AnnotatedConstantBindingBuilder;
import ru.elementcraft.commons.__libraries__.com.google.inject.binder.AnnotatedBindingBuilder;
import ru.elementcraft.commons.__libraries__.com.google.inject.binder.LinkedBindingBuilder;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.com.google.inject.binder.AnnotatedElementBuilder;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Preconditions;

public abstract class PrivateModule implements Module
{
    private PrivateBinder binder;
    
    @Override
    public final synchronized void configure(final Binder binder) {
        Preconditions.checkState(this.binder == null, (Object)"Re-entry is not allowed.");
        this.binder = (PrivateBinder)binder.skipSources(PrivateModule.class);
        try {
            this.configure();
        }
        finally {
            this.binder = null;
        }
    }
    
    protected abstract void configure();
    
    protected final <T> void expose(final Key<T> key) {
        this.binder().expose(key);
    }
    
    protected final AnnotatedElementBuilder expose(final Class<?> type) {
        return this.binder().expose(type);
    }
    
    protected final AnnotatedElementBuilder expose(final TypeLiteral<?> type) {
        return this.binder().expose(type);
    }
    
    protected PrivateBinder binder() {
        Preconditions.checkState(this.binder != null, (Object)"The binder can only be used inside configure()");
        return this.binder;
    }
    
    protected final void bindScope(final Class<? extends Annotation> scopeAnnotation, final Scope scope) {
        this.binder().bindScope(scopeAnnotation, scope);
    }
    
    protected final <T> LinkedBindingBuilder<T> bind(final Key<T> key) {
        return this.binder().bind(key);
    }
    
    protected final <T> AnnotatedBindingBuilder<T> bind(final TypeLiteral<T> typeLiteral) {
        return this.binder().bind(typeLiteral);
    }
    
    protected final <T> AnnotatedBindingBuilder<T> bind(final Class<T> clazz) {
        return this.binder().bind(clazz);
    }
    
    protected final AnnotatedConstantBindingBuilder bindConstant() {
        return this.binder().bindConstant();
    }
    
    protected final void install(final Module module) {
        this.binder().install(module);
    }
    
    protected final void addError(final String message, final Object... arguments) {
        this.binder().addError(message, arguments);
    }
    
    protected final void addError(final Throwable t) {
        this.binder().addError(t);
    }
    
    protected final void addError(final Message message) {
        this.binder().addError(message);
    }
    
    protected final void requestInjection(final Object instance) {
        this.binder().requestInjection(instance);
    }
    
    protected final void requestStaticInjection(final Class<?>... types) {
        this.binder().requestStaticInjection(types);
    }
    
    protected final void bindInterceptor(final Matcher<? super Class<?>> classMatcher, final Matcher<? super Method> methodMatcher, final MethodInterceptor... interceptors) {
        this.binder().bindInterceptor(classMatcher, methodMatcher, interceptors);
    }
    
    protected final void requireBinding(final Key<?> key) {
        this.binder().getProvider(key);
    }
    
    protected final void requireBinding(final Class<?> type) {
        this.binder().getProvider(type);
    }
    
    protected final <T> Provider<T> getProvider(final Key<T> key) {
        return this.binder().getProvider(key);
    }
    
    protected final <T> Provider<T> getProvider(final Class<T> type) {
        return this.binder().getProvider(type);
    }
    
    protected final void convertToTypes(final Matcher<? super TypeLiteral<?>> typeMatcher, final TypeConverter converter) {
        this.binder().convertToTypes(typeMatcher, converter);
    }
    
    protected final Stage currentStage() {
        return this.binder().currentStage();
    }
    
    protected <T> MembersInjector<T> getMembersInjector(final Class<T> type) {
        return this.binder().getMembersInjector(type);
    }
    
    protected <T> MembersInjector<T> getMembersInjector(final TypeLiteral<T> type) {
        return this.binder().getMembersInjector(type);
    }
    
    protected void bindListener(final Matcher<? super TypeLiteral<?>> typeMatcher, final TypeListener listener) {
        this.binder().bindListener(typeMatcher, listener);
    }
    
    protected void bindListener(final Matcher<? super Binding<?>> bindingMatcher, final ProvisionListener... listeners) {
        this.binder().bindListener(bindingMatcher, listeners);
    }
}
