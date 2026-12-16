// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.dev.misfitlabs.kotlinguice4.binder;

import ru.elementcraft.commons.__libraries__.jakarta.inject.Provider;
import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.com.google.inject.TypeLiteral;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;
import ru.elementcraft.commons.__libraries__.com.google.inject.Scope;
import kotlin.jvm.internal.Intrinsics;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.com.google.inject.binder.LinkedBindingBuilder;
import ru.elementcraft.commons.__libraries__.com.google.inject.binder.ScopedBindingBuilder;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.com.google.inject.binder.AnnotatedBindingBuilder;

@Metadata(mv = { 1, 4, 2 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u001b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0013\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0002\u0010\u0005J\u001b\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\n\b\u0001\u0010\n\u0018\u0001*\u00020\u000bH\u0086\bJ]\u0010\t\u001a&\u0012\f\u0012\n \r*\u0004\u0018\u00018\u00008\u0000 \r*\u0012\u0012\f\u0012\n \r*\u0004\u0018\u00018\u00008\u0000\u0018\u00010\f0\f2.\u0010\u000e\u001a*\u0012\u000e\b\u0001\u0012\n \r*\u0004\u0018\u00010\u000b0\u000b \r*\u0014\u0012\u000e\b\u0001\u0012\n \r*\u0004\u0018\u00010\u000b0\u000b\u0018\u00010\u000f0\u000fH\u0096\u0001J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0010\u001a\u00020\u000bH\u0016J\t\u0010\u0011\u001a\u00020\u0012H\u0096\u0001J\u0019\u0010\u0013\u001a\u00020\u00122\u000e\u0010\u0014\u001a\n \r*\u0004\u0018\u00010\u00150\u0015H\u0096\u0001J9\u0010\u0013\u001a\u00020\u00122.\u0010\u0016\u001a*\u0012\u000e\b\u0001\u0012\n \r*\u0004\u0018\u00010\u000b0\u000b \r*\u0014\u0012\u000e\b\u0001\u0012\n \r*\u0004\u0018\u00010\u000b0\u000b\u0018\u00010\u000f0\u000fH\u0096\u0001JA\u0010\u0017\u001a\n \r*\u0004\u0018\u00010\u00180\u00182.\u0010\u0019\u001a*\u0012\u000e\b\u0001\u0012\n \r*\u0004\u0018\u00018\u00008\u0000 \r*\u0014\u0012\u000e\b\u0001\u0012\n \r*\u0004\u0018\u00018\u00008\u0000\u0018\u00010\u001a0\u001aH\u0096\u0001JA\u0010\u0017\u001a\n \r*\u0004\u0018\u00010\u00180\u00182.\u0010\u001b\u001a*\u0012\u000e\b\u0001\u0012\n \r*\u0004\u0018\u00018\u00008\u0000 \r*\u0014\u0012\u000e\b\u0001\u0012\n \r*\u0004\u0018\u00018\u00008\u0000\u0018\u00010\u001c0\u001cH\u0096\u0001JA\u0010\u0017\u001a\n \r*\u0004\u0018\u00010\u00180\u00182.\u0010\u001b\u001a*\u0012\u000e\b\u0001\u0012\n \r*\u0004\u0018\u00018\u00008\u0000 \r*\u0014\u0012\u000e\b\u0001\u0012\n \r*\u0004\u0018\u00018\u00008\u0000\u0018\u00010\u000f0\u000fH\u0096\u0001JO\u0010\u001d\u001a\n \r*\u0004\u0018\u00010\u00180\u0018\"\u0010\b\u0001\u0010\u001e*\n \r*\u0004\u0018\u00018\u00008\u00002*\u0010\u001f\u001a&\u0012\f\u0012\n \r*\u0004\u0018\u0001H\u001eH\u001e \r*\u0012\u0012\f\u0012\n \r*\u0004\u0018\u0001H\u001eH\u001e\u0018\u00010 0 H\u0096\u0001J\u007f\u0010\u001d\u001a\n \r*\u0004\u0018\u00010\u00180\u0018\"\u0010\b\u0001\u0010\u001e*\n \r*\u0004\u0018\u00018\u00008\u00002*\u0010\u001f\u001a&\u0012\f\u0012\n \r*\u0004\u0018\u0001H\u001eH\u001e \r*\u0012\u0012\f\u0012\n \r*\u0004\u0018\u0001H\u001eH\u001e\u0018\u00010 0 2.\u0010!\u001a*\u0012\u000e\b\u0001\u0012\n \r*\u0004\u0018\u0001H\u001eH\u001e \r*\u0014\u0012\u000e\b\u0001\u0012\n \r*\u0004\u0018\u0001H\u001eH\u001e\u0018\u00010\u001c0\u001cH\u0096\u0001J\u001e\u0010\"\u001a\u00020\u00122\u000e\u0010#\u001a\n \r*\u0004\u0018\u00018\u00008\u0000H\u0096\u0001¢\u0006\u0002\u0010$J\u0081\u0001\u0010%\u001a\n \r*\u0004\u0018\u00010\u00180\u00182n\u0010&\u001aj\u0012.\b\u0001\u0012*\u0012\u000e\b\u0001\u0012\n \r*\u0004\u0018\u00018\u00008\u0000 \r*\u0014\u0012\u000e\b\u0001\u0012\n \r*\u0004\u0018\u00018\u00008\u0000\u0018\u00010'0' \r*4\u0012.\b\u0001\u0012*\u0012\u000e\b\u0001\u0012\n \r*\u0004\u0018\u00018\u00008\u0000 \r*\u0014\u0012\u000e\b\u0001\u0012\n \r*\u0004\u0018\u00018\u00008\u0000\u0018\u00010'0'\u0018\u00010\u001a0\u001aH\u0096\u0001JA\u0010%\u001a\n \r*\u0004\u0018\u00010\u00180\u00182.\u0010(\u001a*\u0012\u000e\b\u0001\u0012\n \r*\u0004\u0018\u00018\u00008\u0000 \r*\u0014\u0012\u000e\b\u0001\u0012\n \r*\u0004\u0018\u00018\u00008\u0000\u0018\u00010)0)H\u0096\u0001J\u0081\u0001\u0010%\u001a\n \r*\u0004\u0018\u00010\u00180\u00182n\u0010*\u001aj\u0012.\b\u0001\u0012*\u0012\u000e\b\u0001\u0012\n \r*\u0004\u0018\u00018\u00008\u0000 \r*\u0014\u0012\u000e\b\u0001\u0012\n \r*\u0004\u0018\u00018\u00008\u0000\u0018\u00010'0' \r*4\u0012.\b\u0001\u0012*\u0012\u000e\b\u0001\u0012\n \r*\u0004\u0018\u00018\u00008\u0000 \r*\u0014\u0012\u000e\b\u0001\u0012\n \r*\u0004\u0018\u00018\u00008\u0000\u0018\u00010'0'\u0018\u00010\u001c0\u001cH\u0096\u0001JA\u0010%\u001a\n \r*\u0004\u0018\u00010\u00180\u00182.\u0010(\u001a*\u0012\u000e\b\u0001\u0012\n \r*\u0004\u0018\u00018\u00008\u0000 \r*\u0014\u0012\u000e\b\u0001\u0012\n \r*\u0004\u0018\u00018\u00008\u0000\u0018\u00010'0'H\u0096\u0001J\u0081\u0001\u0010%\u001a\n \r*\u0004\u0018\u00010\u00180\u00182n\u0010*\u001aj\u0012.\b\u0001\u0012*\u0012\u000e\b\u0001\u0012\n \r*\u0004\u0018\u00018\u00008\u0000 \r*\u0014\u0012\u000e\b\u0001\u0012\n \r*\u0004\u0018\u00018\u00008\u0000\u0018\u00010'0' \r*4\u0012.\b\u0001\u0012*\u0012\u000e\b\u0001\u0012\n \r*\u0004\u0018\u00018\u00008\u0000 \r*\u0014\u0012\u000e\b\u0001\u0012\n \r*\u0004\u0018\u00018\u00008\u0000\u0018\u00010'0'\u0018\u00010\u000f0\u000fH\u0096\u0001R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+" }, d2 = { "Lru/elementcraft/commons/__libraries__/dev/misfitlabs/kotlinguice4/binder/KotlinAnnotatedBindingBuilder;", "T", "Lru/elementcraft/commons/__libraries__/dev/misfitlabs/kotlinguice4/binder/KotlinLinkedBindingBuilder;", "Lru/elementcraft/commons/__libraries__/com/google/inject/binder/AnnotatedBindingBuilder;", "self", "(Lcom/google/inject/binder/AnnotatedBindingBuilder;)V", "delegate", "getDelegate", "()Lcom/google/inject/binder/AnnotatedBindingBuilder;", "annotatedWith", "TAnn", "", "Lru/elementcraft/commons/__libraries__/com/google/inject/binder/LinkedBindingBuilder;", "kotlin.jvm.PlatformType", "annotationType", "Ljava/lang/Class;", "annotation", "asEagerSingleton", "", "in", "scope", "Lru/elementcraft/commons/__libraries__/com/google/inject/Scope;", "scopeAnnotation", "to", "Lru/elementcraft/commons/__libraries__/com/google/inject/binder/ScopedBindingBuilder;", "targetKey", "Lru/elementcraft/commons/__libraries__/com/google/inject/Key;", "implementation", "Lru/elementcraft/commons/__libraries__/com/google/inject/TypeLiteral;", "toConstructor", "S", "constructor", "Ljava/lang/reflect/Constructor;", "type", "toInstance", "instance", "(Ljava/lang/Object;)V", "toProvider", "providerKey", "Lru/elementcraft/commons/__libraries__/jakarta/inject/Provider;", "provider", "Lru/elementcraft/commons/__libraries__/com/google/inject/Provider;", "providerType", "kotlin-guice" })
public abstract class KotlinAnnotatedBindingBuilder<T> extends KotlinLinkedBindingBuilder<T> implements AnnotatedBindingBuilder<T>
{
    @NotNull
    private final AnnotatedBindingBuilder<T> delegate;
    private final AnnotatedBindingBuilder<T> self;
    
    @NotNull
    @Override
    public AnnotatedBindingBuilder<T> getDelegate() {
        return this.delegate;
    }
    
    @NotNull
    @Override
    public KotlinLinkedBindingBuilder<T> annotatedWith(@NotNull final Annotation annotation) {
        Intrinsics.checkNotNullParameter(annotation, "annotation");
        this.getDelegate().annotatedWith(annotation);
        return this;
    }
    
    public KotlinAnnotatedBindingBuilder(@NotNull final AnnotatedBindingBuilder<T> self) {
        Intrinsics.checkNotNullParameter(self, "self");
        super(self);
        this.self = self;
        this.delegate = this.self;
    }
    
    @Override
    public LinkedBindingBuilder<T> annotatedWith(final Class<? extends Annotation> annotationType) {
        return this.self.annotatedWith(annotationType);
    }
    
    @Override
    public void asEagerSingleton() {
        this.self.asEagerSingleton();
    }
    
    @Override
    public void in(final Scope scope) {
        this.self.in(scope);
    }
    
    @Override
    public void in(final Class<? extends Annotation> scopeAnnotation) {
        this.self.in(scopeAnnotation);
    }
    
    @Override
    public ScopedBindingBuilder to(final Key<? extends T> targetKey) {
        return this.self.to((Key<?>)targetKey);
    }
    
    @Override
    public ScopedBindingBuilder to(final TypeLiteral<? extends T> implementation) {
        return this.self.to((TypeLiteral<?>)implementation);
    }
    
    @Override
    public ScopedBindingBuilder to(final Class<? extends T> implementation) {
        return this.self.to((Class<?>)implementation);
    }
    
    @Override
    public <S extends T> ScopedBindingBuilder toConstructor(final Constructor<S> constructor) {
        return this.self.toConstructor(constructor);
    }
    
    @Override
    public <S extends T> ScopedBindingBuilder toConstructor(final Constructor<S> constructor, final TypeLiteral<? extends S> type) {
        return this.self.toConstructor(constructor, type);
    }
    
    @Override
    public void toInstance(final T instance) {
        this.self.toInstance(instance);
    }
    
    @Override
    public ScopedBindingBuilder toProvider(final Key<? extends Provider<? extends T>> providerKey) {
        return this.self.toProvider((Key<? extends Provider<?>>)providerKey);
    }
    
    @Override
    public ScopedBindingBuilder toProvider(final ru.elementcraft.commons.__libraries__.com.google.inject.Provider<? extends T> provider) {
        return this.self.toProvider((ru.elementcraft.commons.__libraries__.com.google.inject.Provider<?>)provider);
    }
    
    @Override
    public ScopedBindingBuilder toProvider(final TypeLiteral<? extends Provider<? extends T>> providerType) {
        return this.self.toProvider((TypeLiteral<? extends Provider<?>>)providerType);
    }
    
    @Override
    public ScopedBindingBuilder toProvider(final Provider<? extends T> provider) {
        return this.self.toProvider((Provider<?>)provider);
    }
    
    @Override
    public ScopedBindingBuilder toProvider(final Class<? extends Provider<? extends T>> providerType) {
        return this.self.toProvider((Class<? extends Provider<?>>)providerType);
    }
}
