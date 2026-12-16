// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.dev.misfitlabs.kotlinguice4.internal;

import ru.elementcraft.commons.__libraries__.jakarta.inject.Provider;
import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.com.google.inject.TypeLiteral;
import ru.elementcraft.commons.__libraries__.com.google.inject.binder.ScopedBindingBuilder;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;
import ru.elementcraft.commons.__libraries__.com.google.inject.Scope;
import ru.elementcraft.commons.__libraries__.com.google.inject.binder.LinkedBindingBuilder;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.dev.misfitlabs.kotlinguice4.binder.KotlinLinkedBindingBuilder;
import org.jetbrains.annotations.NotNull;
import java.lang.annotation.Annotation;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.com.google.inject.binder.AnnotatedBindingBuilder;
import ru.elementcraft.commons.__libraries__.dev.misfitlabs.kotlinguice4.binder.KotlinAnnotatedBindingBuilder;

@Metadata(mv = { 1, 4, 2 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000d\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0013\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0002\u0010\u0005J]\u0010\u0006\u001a&\u0012\f\u0012\n \b*\u0004\u0018\u00018\u00008\u0000 \b*\u0012\u0012\f\u0012\n \b*\u0004\u0018\u00018\u00008\u0000\u0018\u00010\u00070\u00072.\u0010\t\u001a*\u0012\u000e\b\u0001\u0012\n \b*\u0004\u0018\u00010\u000b0\u000b \b*\u0014\u0012\u000e\b\u0001\u0012\n \b*\u0004\u0018\u00010\u000b0\u000b\u0018\u00010\n0\nH\u0096\u0001J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\u0006\u0010\r\u001a\u00020\u000bH\u0016J\t\u0010\u000e\u001a\u00020\u000fH\u0096\u0001J\u0019\u0010\u0010\u001a\u00020\u000f2\u000e\u0010\u0011\u001a\n \b*\u0004\u0018\u00010\u00120\u0012H\u0096\u0001J9\u0010\u0010\u001a\u00020\u000f2.\u0010\u0013\u001a*\u0012\u000e\b\u0001\u0012\n \b*\u0004\u0018\u00010\u000b0\u000b \b*\u0014\u0012\u000e\b\u0001\u0012\n \b*\u0004\u0018\u00010\u000b0\u000b\u0018\u00010\n0\nH\u0096\u0001JA\u0010\u0014\u001a\n \b*\u0004\u0018\u00010\u00150\u00152.\u0010\u0016\u001a*\u0012\u000e\b\u0001\u0012\n \b*\u0004\u0018\u00018\u00008\u0000 \b*\u0014\u0012\u000e\b\u0001\u0012\n \b*\u0004\u0018\u00018\u00008\u0000\u0018\u00010\u00170\u0017H\u0096\u0001JA\u0010\u0014\u001a\n \b*\u0004\u0018\u00010\u00150\u00152.\u0010\u0018\u001a*\u0012\u000e\b\u0001\u0012\n \b*\u0004\u0018\u00018\u00008\u0000 \b*\u0014\u0012\u000e\b\u0001\u0012\n \b*\u0004\u0018\u00018\u00008\u0000\u0018\u00010\u00190\u0019H\u0096\u0001JA\u0010\u0014\u001a\n \b*\u0004\u0018\u00010\u00150\u00152.\u0010\u0018\u001a*\u0012\u000e\b\u0001\u0012\n \b*\u0004\u0018\u00018\u00008\u0000 \b*\u0014\u0012\u000e\b\u0001\u0012\n \b*\u0004\u0018\u00018\u00008\u0000\u0018\u00010\n0\nH\u0096\u0001JO\u0010\u001a\u001a\n \b*\u0004\u0018\u00010\u00150\u0015\"\u0010\b\u0001\u0010\u001b*\n \b*\u0004\u0018\u00018\u00008\u00002*\u0010\u001c\u001a&\u0012\f\u0012\n \b*\u0004\u0018\u0001H\u001bH\u001b \b*\u0012\u0012\f\u0012\n \b*\u0004\u0018\u0001H\u001bH\u001b\u0018\u00010\u001d0\u001dH\u0096\u0001J\u007f\u0010\u001a\u001a\n \b*\u0004\u0018\u00010\u00150\u0015\"\u0010\b\u0001\u0010\u001b*\n \b*\u0004\u0018\u00018\u00008\u00002*\u0010\u001c\u001a&\u0012\f\u0012\n \b*\u0004\u0018\u0001H\u001bH\u001b \b*\u0012\u0012\f\u0012\n \b*\u0004\u0018\u0001H\u001bH\u001b\u0018\u00010\u001d0\u001d2.\u0010\u001e\u001a*\u0012\u000e\b\u0001\u0012\n \b*\u0004\u0018\u0001H\u001bH\u001b \b*\u0014\u0012\u000e\b\u0001\u0012\n \b*\u0004\u0018\u0001H\u001bH\u001b\u0018\u00010\u00190\u0019H\u0096\u0001J\u001e\u0010\u001f\u001a\u00020\u000f2\u000e\u0010 \u001a\n \b*\u0004\u0018\u00018\u00008\u0000H\u0096\u0001¢\u0006\u0002\u0010!J\u0081\u0001\u0010\"\u001a\n \b*\u0004\u0018\u00010\u00150\u00152n\u0010#\u001aj\u0012.\b\u0001\u0012*\u0012\u000e\b\u0001\u0012\n \b*\u0004\u0018\u00018\u00008\u0000 \b*\u0014\u0012\u000e\b\u0001\u0012\n \b*\u0004\u0018\u00018\u00008\u0000\u0018\u00010$0$ \b*4\u0012.\b\u0001\u0012*\u0012\u000e\b\u0001\u0012\n \b*\u0004\u0018\u00018\u00008\u0000 \b*\u0014\u0012\u000e\b\u0001\u0012\n \b*\u0004\u0018\u00018\u00008\u0000\u0018\u00010$0$\u0018\u00010\u00170\u0017H\u0096\u0001JA\u0010\"\u001a\n \b*\u0004\u0018\u00010\u00150\u00152.\u0010%\u001a*\u0012\u000e\b\u0001\u0012\n \b*\u0004\u0018\u00018\u00008\u0000 \b*\u0014\u0012\u000e\b\u0001\u0012\n \b*\u0004\u0018\u00018\u00008\u0000\u0018\u00010&0&H\u0096\u0001J\u0081\u0001\u0010\"\u001a\n \b*\u0004\u0018\u00010\u00150\u00152n\u0010'\u001aj\u0012.\b\u0001\u0012*\u0012\u000e\b\u0001\u0012\n \b*\u0004\u0018\u00018\u00008\u0000 \b*\u0014\u0012\u000e\b\u0001\u0012\n \b*\u0004\u0018\u00018\u00008\u0000\u0018\u00010$0$ \b*4\u0012.\b\u0001\u0012*\u0012\u000e\b\u0001\u0012\n \b*\u0004\u0018\u00018\u00008\u0000 \b*\u0014\u0012\u000e\b\u0001\u0012\n \b*\u0004\u0018\u00018\u00008\u0000\u0018\u00010$0$\u0018\u00010\u00190\u0019H\u0096\u0001JA\u0010\"\u001a\n \b*\u0004\u0018\u00010\u00150\u00152.\u0010%\u001a*\u0012\u000e\b\u0001\u0012\n \b*\u0004\u0018\u00018\u00008\u0000 \b*\u0014\u0012\u000e\b\u0001\u0012\n \b*\u0004\u0018\u00018\u00008\u0000\u0018\u00010$0$H\u0096\u0001J\u0081\u0001\u0010\"\u001a\n \b*\u0004\u0018\u00010\u00150\u00152n\u0010'\u001aj\u0012.\b\u0001\u0012*\u0012\u000e\b\u0001\u0012\n \b*\u0004\u0018\u00018\u00008\u0000 \b*\u0014\u0012\u000e\b\u0001\u0012\n \b*\u0004\u0018\u00018\u00008\u0000\u0018\u00010$0$ \b*4\u0012.\b\u0001\u0012*\u0012\u000e\b\u0001\u0012\n \b*\u0004\u0018\u00018\u00008\u0000 \b*\u0014\u0012\u000e\b\u0001\u0012\n \b*\u0004\u0018\u00018\u00008\u0000\u0018\u00010$0$\u0018\u00010\n0\nH\u0096\u0001R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006(" }, d2 = { "Lru/elementcraft/commons/__libraries__/dev/misfitlabs/kotlinguice4/internal/KotlinBindingBuilder;", "T", "Lru/elementcraft/commons/__libraries__/dev/misfitlabs/kotlinguice4/binder/KotlinAnnotatedBindingBuilder;", "Lru/elementcraft/commons/__libraries__/com/google/inject/binder/AnnotatedBindingBuilder;", "self", "(Lcom/google/inject/binder/AnnotatedBindingBuilder;)V", "annotatedWith", "Lru/elementcraft/commons/__libraries__/com/google/inject/binder/LinkedBindingBuilder;", "kotlin.jvm.PlatformType", "annotationType", "Ljava/lang/Class;", "", "Lru/elementcraft/commons/__libraries__/dev/misfitlabs/kotlinguice4/binder/KotlinLinkedBindingBuilder;", "annotation", "asEagerSingleton", "", "in", "scope", "Lru/elementcraft/commons/__libraries__/com/google/inject/Scope;", "scopeAnnotation", "to", "Lru/elementcraft/commons/__libraries__/com/google/inject/binder/ScopedBindingBuilder;", "targetKey", "Lru/elementcraft/commons/__libraries__/com/google/inject/Key;", "implementation", "Lru/elementcraft/commons/__libraries__/com/google/inject/TypeLiteral;", "toConstructor", "S", "constructor", "Ljava/lang/reflect/Constructor;", "type", "toInstance", "instance", "(Ljava/lang/Object;)V", "toProvider", "providerKey", "Lru/elementcraft/commons/__libraries__/jakarta/inject/Provider;", "provider", "Lru/elementcraft/commons/__libraries__/com/google/inject/Provider;", "providerType", "kotlin-guice" })
public final class KotlinBindingBuilder<T> extends KotlinAnnotatedBindingBuilder<T> implements AnnotatedBindingBuilder<T>
{
    private final AnnotatedBindingBuilder<T> self;
    
    @NotNull
    @Override
    public KotlinLinkedBindingBuilder<T> annotatedWith(@NotNull final Annotation annotation) {
        Intrinsics.checkNotNullParameter(annotation, "annotation");
        return super.annotatedWith(annotation);
    }
    
    public KotlinBindingBuilder(@NotNull final AnnotatedBindingBuilder<T> self) {
        Intrinsics.checkNotNullParameter(self, "self");
        super(self);
        this.self = self;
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
