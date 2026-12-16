// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import ru.elementcraft.commons.__libraries__.com.google.common.base.Objects;
import java.lang.reflect.Member;
import ru.elementcraft.commons.__libraries__.com.google.inject.internal.util.StackTraceElements;
import ru.elementcraft.commons.__libraries__.com.google.inject.Provides;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.ProvidesMethodTargetVisitor;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.ProviderInstanceBinding;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.BindingTargetVisitor;
import java.util.Set;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.inject.PrivateBinder;
import ru.elementcraft.commons.__libraries__.com.google.inject.Provider;
import ru.elementcraft.commons.__libraries__.com.google.inject.Binder;
import ru.elementcraft.commons.__libraries__.com.google.inject.Exposed;
import java.util.function.BiFunction;
import java.lang.reflect.Modifier;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Dependency;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableSet;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.ProviderWithExtensionVisitor;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.ProvidesMethodBinding;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.HasDependencies;

public abstract class ProviderMethod<T> extends InternalProviderInstanceBindingImpl.CyclicFactory<T> implements HasDependencies, ProvidesMethodBinding<T>, ProviderWithExtensionVisitor<T>
{
    protected final Object instance;
    protected final Method method;
    private final Key<T> key;
    private final Class<? extends Annotation> scopeAnnotation;
    private final ImmutableSet<Dependency<?>> dependencies;
    private final boolean exposed;
    private final Annotation annotation;
    private SingleParameterInjector<?>[] parameterInjectors;
    
    static <T> ProviderMethod<T> create(final Key<T> key, final Method method, final Object instance, final ImmutableSet<Dependency<?>> dependencies, final Class<? extends Annotation> scopeAnnotation, final boolean skipFastClassGeneration, final Annotation annotation) {
        final int modifiers = method.getModifiers();
        if (InternalFlags.isBytecodeGenEnabled() && !skipFastClassGeneration) {
            try {
                final BiFunction<Object, Object[], Object> fastMethod = BytecodeGen.fastMethod(method);
                if (fastMethod != null) {
                    return new FastClassProviderMethod<T>(key, method, instance, dependencies, scopeAnnotation, annotation, fastMethod);
                }
            }
            catch (final Exception | LinkageError exception | LinkageError) {}
        }
        if (!Modifier.isPublic(modifiers) || !Modifier.isPublic(method.getDeclaringClass().getModifiers())) {
            method.setAccessible(true);
        }
        return new ReflectionProviderMethod<T>(key, method, instance, dependencies, scopeAnnotation, annotation);
    }
    
    ProviderMethod(final Key<T> key, final Method method, final Object instance, final ImmutableSet<Dependency<?>> dependencies, final Class<? extends Annotation> scopeAnnotation, final Annotation annotation) {
        super(InternalProviderInstanceBindingImpl.InitializationTiming.EAGER);
        this.key = key;
        this.scopeAnnotation = scopeAnnotation;
        this.instance = instance;
        this.dependencies = dependencies;
        this.method = method;
        this.exposed = method.isAnnotationPresent(Exposed.class);
        this.annotation = annotation;
    }
    
    @Override
    public Key<T> getKey() {
        return this.key;
    }
    
    @Override
    public Method getMethod() {
        return this.method;
    }
    
    public Object getInstance() {
        return this.instance;
    }
    
    @Override
    public Object getEnclosingInstance() {
        return this.instance;
    }
    
    @Override
    public Annotation getAnnotation() {
        return this.annotation;
    }
    
    public void configure(Binder binder) {
        binder = binder.withSource(this.method);
        if (this.scopeAnnotation != null) {
            binder.bind(this.key).toProvider((Provider<? extends T>)this).in(this.scopeAnnotation);
        }
        else {
            binder.bind(this.key).toProvider((Provider<? extends T>)this);
        }
        if (this.exposed) {
            ((PrivateBinder)binder).expose(this.key);
        }
    }
    
    @Override
    void initialize(final InjectorImpl injector, final Errors errors) throws ErrorsException {
        this.parameterInjectors = injector.getParametersInjectors((List<Dependency<?>>)this.dependencies.asList(), errors);
    }
    
    @Override
    protected T doProvision(final InternalContext context, final Dependency<?> dependency) throws InternalProvisionException {
        try {
            final T t = this.doProvision(SingleParameterInjector.getAll(context, this.parameterInjectors));
            if (t == null && !dependency.isNullable()) {
                InternalProvisionException.onNullInjectedIntoNonNullableDependency(this.getMethod(), dependency);
            }
            return t;
        }
        catch (final IllegalAccessException e) {
            throw new AssertionError((Object)e);
        }
        catch (final InvocationTargetException userException) {
            final Throwable cause = (userException.getCause() != null) ? userException.getCause() : userException;
            throw InternalProvisionException.errorInProvider(cause).addSource(this.getSource());
        }
    }
    
    abstract T doProvision(final Object[] parameters) throws IllegalAccessException, InvocationTargetException;
    
    @Override
    public Set<Dependency<?>> getDependencies() {
        return this.dependencies;
    }
    
    @Override
    public <B, V> V acceptExtensionVisitor(final BindingTargetVisitor<B, V> visitor, final ProviderInstanceBinding<? extends B> binding) {
        if (visitor instanceof ProvidesMethodTargetVisitor) {
            return ((ProvidesMethodTargetVisitor)visitor).visit(this);
        }
        return visitor.visit(binding);
    }
    
    @Override
    public String toString() {
        String annotationString = this.annotation.toString();
        if (this.annotation.annotationType() == Provides.class) {
            annotationString = "@Provides";
        }
        else if (annotationString.endsWith("()")) {
            annotationString = annotationString.substring(0, annotationString.length() - 2);
        }
        return annotationString + " " + StackTraceElements.forMember(this.method);
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj instanceof ProviderMethod) {
            final ProviderMethod<?> o = (ProviderMethod<?>)obj;
            return this.method.equals(o.method) && Objects.equal(this.instance, o.instance) && this.annotation.equals(o.annotation);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(this.method, this.annotation);
    }
    
    private static final class FastClassProviderMethod<T> extends ProviderMethod<T>
    {
        final BiFunction<Object, Object[], Object> fastMethod;
        
        FastClassProviderMethod(final Key<T> key, final Method method, final Object instance, final ImmutableSet<Dependency<?>> dependencies, final Class<? extends Annotation> scopeAnnotation, final Annotation annotation, final BiFunction<Object, Object[], Object> fastMethod) {
            super(key, method, instance, dependencies, scopeAnnotation, annotation);
            this.fastMethod = fastMethod;
        }
        
        public T doProvision(final Object[] parameters) throws InvocationTargetException {
            try {
                return (T)this.fastMethod.apply(this.instance, parameters);
            }
            catch (final Throwable e) {
                throw new InvocationTargetException(e);
            }
        }
    }
    
    private static final class ReflectionProviderMethod<T> extends ProviderMethod<T>
    {
        ReflectionProviderMethod(final Key<T> key, final Method method, final Object instance, final ImmutableSet<Dependency<?>> dependencies, final Class<? extends Annotation> scopeAnnotation, final Annotation annotation) {
            super(key, method, instance, dependencies, scopeAnnotation, annotation);
        }
        
        @Override
        T doProvision(final Object[] parameters) throws IllegalAccessException, InvocationTargetException {
            return (T)this.method.invoke(this.instance, parameters);
        }
    }
}
