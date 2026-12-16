// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import ru.elementcraft.commons.__libraries__.com.google.common.base.Objects;
import ru.elementcraft.commons.__libraries__.com.google.common.base.MoreObjects;
import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Elements;
import ru.elementcraft.commons.__libraries__.com.google.inject.Binder;
import ru.elementcraft.commons.__libraries__.org.aopalliance.intercept.MethodInterceptor;
import java.util.List;
import java.lang.reflect.Method;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Preconditions;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.BindingTargetVisitor;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableSet;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Dependency;
import ru.elementcraft.commons.__libraries__.com.google.inject.Binding;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.com.google.inject.ConfigurationException;
import ru.elementcraft.commons.__libraries__.com.google.inject.TypeLiteral;
import ru.elementcraft.commons.__libraries__.com.google.inject.internal.util.Classes;
import ru.elementcraft.commons.__libraries__.com.google.inject.Injector;
import java.lang.reflect.Modifier;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.InjectionPoint;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.ConstructorBinding;

final class ConstructorBindingImpl<T> extends BindingImpl<T> implements ConstructorBinding<T>, DelayedInitialize
{
    private final Factory<T> factory;
    private final InjectionPoint constructorInjectionPoint;
    
    private ConstructorBindingImpl(final InjectorImpl injector, final Key<T> key, final Object source, final InternalFactory<? extends T> scopedFactory, final Scoping scoping, final Factory<T> factory, final InjectionPoint constructorInjectionPoint) {
        super(injector, key, source, scopedFactory, scoping);
        this.factory = factory;
        this.constructorInjectionPoint = constructorInjectionPoint;
    }
    
    public ConstructorBindingImpl(final Key<T> key, final Object source, final Scoping scoping, final InjectionPoint constructorInjectionPoint, final Set<InjectionPoint> injectionPoints) {
        super(source, key, scoping);
        this.factory = new Factory<T>(false, key);
        final ConstructionProxy<T> constructionProxy = new DefaultConstructionProxyFactory<T>(constructorInjectionPoint).create();
        this.constructorInjectionPoint = constructorInjectionPoint;
        ((Factory<Object>)this.factory).constructorInjector = (ConstructorInjector<Object>)new ConstructorInjector(injectionPoints, (ConstructionProxy<T>)constructionProxy, null, null);
    }
    
    static <T> ConstructorBindingImpl<T> create(final InjectorImpl injector, final Key<T> key, InjectionPoint constructorInjector, final Object source, Scoping scoping, final Errors errors, final boolean failIfNotLinked, final boolean atInjectRequired) throws ErrorsException {
        final int numErrors = errors.size();
        final Class<?> rawType = (constructorInjector == null) ? key.getTypeLiteral().getRawType() : constructorInjector.getDeclaringType().getRawType();
        if (Modifier.isAbstract(rawType.getModifiers())) {
            errors.missingImplementationWithHint(key, injector);
        }
        if (Classes.isInnerClass(rawType)) {
            errors.cannotInjectInnerClass(rawType);
        }
        if (KotlinSupport.getInstance().isLocalClass(rawType)) {
            errors.cannotInjectLocalClass(rawType);
        }
        errors.throwIfNewErrors(numErrors);
        if (constructorInjector == null) {
            try {
                constructorInjector = InjectionPoint.forConstructorOf(key.getTypeLiteral(), atInjectRequired);
            }
            catch (final ConfigurationException e) {
                throw errors.merge(e.getErrorMessages()).toException();
            }
        }
        if (!scoping.isExplicitlyScoped()) {
            final Class<?> annotatedType = constructorInjector.getMember().getDeclaringClass();
            final Class<? extends Annotation> scopeAnnotation = Annotations.findScopeAnnotation(errors, annotatedType);
            if (scopeAnnotation != null) {
                scoping = Scoping.makeInjectable(Scoping.forAnnotation(scopeAnnotation), injector, errors.withSource(rawType));
            }
        }
        errors.throwIfNewErrors(numErrors);
        final Factory<T> factoryFactory = new Factory<T>(failIfNotLinked, key);
        final InternalFactory<? extends T> scopedFactory = Scoping.scope(key, injector, (InternalFactory<? extends T>)factoryFactory, source, scoping);
        return new ConstructorBindingImpl<T>(injector, key, source, scopedFactory, scoping, factoryFactory, constructorInjector);
    }
    
    @Override
    public void initialize(final InjectorImpl injector, final Errors errors) throws ErrorsException {
        ((Factory<Object>)this.factory).constructorInjector = (ConstructorInjector<Object>)injector.constructors.get(this.constructorInjectionPoint, errors);
        ((Factory<Object>)this.factory).provisionCallback = injector.provisionListenerStore.get((Binding<Object>)this);
    }
    
    boolean isInitialized() {
        return ((Factory<Object>)this.factory).constructorInjector != null;
    }
    
    InjectionPoint getInternalConstructor() {
        if (((Factory<Object>)this.factory).constructorInjector != null) {
            return ((Factory<Object>)this.factory).constructorInjector.getConstructionProxy().getInjectionPoint();
        }
        return this.constructorInjectionPoint;
    }
    
    Set<Dependency<?>> getInternalDependencies() {
        final ImmutableSet.Builder<InjectionPoint> builder = ImmutableSet.builder();
        if (((Factory<Object>)this.factory).constructorInjector == null) {
            builder.add(this.constructorInjectionPoint);
            try {
                builder.addAll(InjectionPoint.forInstanceMethodsAndFields(this.constructorInjectionPoint.getDeclaringType()));
            }
            catch (final ConfigurationException ex) {}
        }
        else {
            builder.add(this.getConstructor()).addAll(this.getInjectableMembers());
        }
        return Dependency.forInjectionPoints(builder.build());
    }
    
    @Override
    public <V> V acceptTargetVisitor(final BindingTargetVisitor<? super T, V> visitor) {
        Preconditions.checkState(((Factory<Object>)this.factory).constructorInjector != null, (Object)"not initialized");
        return visitor.visit((ConstructorBinding<? extends T>)this);
    }
    
    @Override
    public InjectionPoint getConstructor() {
        Preconditions.checkState(((Factory<Object>)this.factory).constructorInjector != null, (Object)"Binding is not ready");
        return ((Factory<Object>)this.factory).constructorInjector.getConstructionProxy().getInjectionPoint();
    }
    
    @Override
    public Set<InjectionPoint> getInjectableMembers() {
        Preconditions.checkState(((Factory<Object>)this.factory).constructorInjector != null, (Object)"Binding is not ready");
        return ((Factory<Object>)this.factory).constructorInjector.getInjectableMembers();
    }
    
    @Override
    public Map<Method, List<MethodInterceptor>> getMethodInterceptors() {
        Preconditions.checkState(((Factory<Object>)this.factory).constructorInjector != null, (Object)"Binding is not ready");
        return ((Factory<Object>)this.factory).constructorInjector.getConstructionProxy().getMethodInterceptors();
    }
    
    @Override
    public Set<Dependency<?>> getDependencies() {
        return Dependency.forInjectionPoints(new ImmutableSet.Builder<InjectionPoint>().add(this.getConstructor()).addAll(this.getInjectableMembers()).build());
    }
    
    @Override
    protected BindingImpl<T> withScoping(final Scoping scoping) {
        return new ConstructorBindingImpl(null, this.getKey(), this.getSource(), this.factory, scoping, (Factory<Object>)this.factory, this.constructorInjectionPoint);
    }
    
    @Override
    protected BindingImpl<T> withKey(final Key<T> key) {
        return new ConstructorBindingImpl(null, (Key<Object>)key, this.getSource(), this.factory, this.getScoping(), (Factory<Object>)this.factory, this.constructorInjectionPoint);
    }
    
    @Override
    public void applyTo(final Binder binder) {
        final InjectionPoint constructor = this.getConstructor();
        this.getScoping().applyTo(Elements.withTrustedSource(GuiceInternal.GUICE_INTERNAL, binder, this.getSource()).bind(this.getKey()).toConstructor((Constructor<Object>)this.getConstructor().getMember(), constructor.getDeclaringType()));
    }
    
    @Override
    public String toString() {
        return MoreObjects.toStringHelper(ConstructorBinding.class).add("key", this.getKey()).add("source", this.getSource()).add("scope", this.getScoping()).toString();
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj instanceof ConstructorBindingImpl) {
            final ConstructorBindingImpl<?> o = (ConstructorBindingImpl<?>)obj;
            return this.getKey().equals(o.getKey()) && this.getScoping().equals(o.getScoping()) && Objects.equal(this.constructorInjectionPoint, o.constructorInjectionPoint);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(this.getKey(), this.getScoping(), this.constructorInjectionPoint);
    }
    
    private static class Factory<T> implements InternalFactory<T>
    {
        private final boolean failIfNotLinked;
        private final Key<?> key;
        private ConstructorInjector<T> constructorInjector;
        private ProvisionListenerStackCallback<T> provisionCallback;
        
        Factory(final boolean failIfNotLinked, final Key<?> key) {
            this.failIfNotLinked = failIfNotLinked;
            this.key = key;
        }
        
        @Override
        public T get(final InternalContext context, final Dependency<?> dependency, final boolean linked) throws InternalProvisionException {
            final ConstructorInjector<T> localInjector = this.constructorInjector;
            if (localInjector == null) {
                throw new IllegalStateException("Constructor not ready");
            }
            if (!linked && this.failIfNotLinked) {
                throw InternalProvisionException.jitDisabled(this.key);
            }
            return (T)localInjector.construct(context, dependency, this.provisionCallback);
        }
    }
}
