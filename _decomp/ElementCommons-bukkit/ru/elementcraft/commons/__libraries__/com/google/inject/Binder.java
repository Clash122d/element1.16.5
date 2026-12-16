// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject;

import ru.elementcraft.commons.__libraries__.com.google.inject.spi.ModuleAnnotatedMethodScanner;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.ProvisionListener;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.TypeListener;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.TypeConverter;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Dependency;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Message;
import ru.elementcraft.commons.__libraries__.com.google.inject.binder.AnnotatedConstantBindingBuilder;
import ru.elementcraft.commons.__libraries__.com.google.inject.binder.AnnotatedBindingBuilder;
import ru.elementcraft.commons.__libraries__.com.google.inject.binder.LinkedBindingBuilder;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.org.aopalliance.intercept.MethodInterceptor;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.com.google.inject.matcher.Matcher;

public interface Binder
{
    void bindInterceptor(final Matcher<? super Class<?>> classMatcher, final Matcher<? super Method> methodMatcher, final MethodInterceptor... interceptors);
    
    void bindScope(final Class<? extends Annotation> annotationType, final Scope scope);
    
     <T> LinkedBindingBuilder<T> bind(final Key<T> key);
    
     <T> AnnotatedBindingBuilder<T> bind(final TypeLiteral<T> typeLiteral);
    
     <T> AnnotatedBindingBuilder<T> bind(final Class<T> type);
    
    AnnotatedConstantBindingBuilder bindConstant();
    
     <T> void requestInjection(final TypeLiteral<T> type, final T instance);
    
    void requestInjection(final Object instance);
    
    void requestStaticInjection(final Class<?>... types);
    
    void install(final Module module);
    
    Stage currentStage();
    
    void addError(final String message, final Object... arguments);
    
    void addError(final Throwable t);
    
    void addError(final Message message);
    
     <T> Provider<T> getProvider(final Key<T> key);
    
     <T> Provider<T> getProvider(final Dependency<T> dependency);
    
     <T> Provider<T> getProvider(final Class<T> type);
    
     <T> MembersInjector<T> getMembersInjector(final TypeLiteral<T> typeLiteral);
    
     <T> MembersInjector<T> getMembersInjector(final Class<T> type);
    
    void convertToTypes(final Matcher<? super TypeLiteral<?>> typeMatcher, final TypeConverter converter);
    
    void bindListener(final Matcher<? super TypeLiteral<?>> typeMatcher, final TypeListener listener);
    
    void bindListener(final Matcher<? super Binding<?>> bindingMatcher, final ProvisionListener... listeners);
    
    Binder withSource(final Object source);
    
    Binder skipSources(final Class<?>... classesToSkip);
    
    PrivateBinder newPrivateBinder();
    
    void requireExplicitBindings();
    
    void disableCircularProxies();
    
    void requireAtInjectOnConstructors();
    
    void requireExactBindingAnnotations();
    
    void scanModulesForAnnotatedMethods(final ModuleAnnotatedMethodScanner scanner);
}
