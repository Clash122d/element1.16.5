// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.dev.misfitlabs.kotlinguice4.binder;

import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.com.google.inject.Scope;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Provider;
import ru.elementcraft.commons.__libraries__.com.google.inject.TypeLiteral;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.com.google.inject.binder.ScopedBindingBuilder;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.com.google.inject.binder.LinkedBindingBuilder;

@Metadata(mv = { 1, 4, 2 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0013\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\nH\u0096\u0001J\u0019\u0010\u000b\u001a\u00020\n2\u000e\u0010\f\u001a\n \u000e*\u0004\u0018\u00010\r0\rH\u0096\u0001J9\u0010\u000b\u001a\u00020\n2.\u0010\u000f\u001a*\u0012\u000e\b\u0001\u0012\n \u000e*\u0004\u0018\u00010\u00110\u0011 \u000e*\u0014\u0012\u000e\b\u0001\u0012\n \u000e*\u0004\u0018\u00010\u00110\u0011\u0018\u00010\u00100\u0010H\u0096\u0001J\u0015\u0010\u0012\u001a\u00020\u0002\"\n\b\u0001\u0010\u0013\u0018\u0001*\u00028\u0000H\u0086\bJA\u0010\u0012\u001a\n \u000e*\u0004\u0018\u00010\u00140\u00142.\u0010\u0015\u001a*\u0012\u000e\b\u0001\u0012\n \u000e*\u0004\u0018\u00018\u00008\u0000 \u000e*\u0014\u0012\u000e\b\u0001\u0012\n \u000e*\u0004\u0018\u00018\u00008\u0000\u0018\u00010\u00160\u0016H\u0096\u0001JA\u0010\u0012\u001a\n \u000e*\u0004\u0018\u00010\u00140\u00142.\u0010\u0017\u001a*\u0012\u000e\b\u0001\u0012\n \u000e*\u0004\u0018\u00018\u00008\u0000 \u000e*\u0014\u0012\u000e\b\u0001\u0012\n \u000e*\u0004\u0018\u00018\u00008\u0000\u0018\u00010\u00180\u0018H\u0096\u0001JA\u0010\u0012\u001a\n \u000e*\u0004\u0018\u00010\u00140\u00142.\u0010\u0017\u001a*\u0012\u000e\b\u0001\u0012\n \u000e*\u0004\u0018\u00018\u00008\u0000 \u000e*\u0014\u0012\u000e\b\u0001\u0012\n \u000e*\u0004\u0018\u00018\u00008\u0000\u0018\u00010\u00100\u0010H\u0096\u0001JO\u0010\u0019\u001a\n \u000e*\u0004\u0018\u00010\u00140\u0014\"\u0010\b\u0001\u0010\u001a*\n \u000e*\u0004\u0018\u00018\u00008\u00002*\u0010\u001b\u001a&\u0012\f\u0012\n \u000e*\u0004\u0018\u0001H\u001aH\u001a \u000e*\u0012\u0012\f\u0012\n \u000e*\u0004\u0018\u0001H\u001aH\u001a\u0018\u00010\u001c0\u001cH\u0096\u0001J\u007f\u0010\u0019\u001a\n \u000e*\u0004\u0018\u00010\u00140\u0014\"\u0010\b\u0001\u0010\u001a*\n \u000e*\u0004\u0018\u00018\u00008\u00002*\u0010\u001b\u001a&\u0012\f\u0012\n \u000e*\u0004\u0018\u0001H\u001aH\u001a \u000e*\u0012\u0012\f\u0012\n \u000e*\u0004\u0018\u0001H\u001aH\u001a\u0018\u00010\u001c0\u001c2.\u0010\u001d\u001a*\u0012\u000e\b\u0001\u0012\n \u000e*\u0004\u0018\u0001H\u001aH\u001a \u000e*\u0014\u0012\u000e\b\u0001\u0012\n \u000e*\u0004\u0018\u0001H\u001aH\u001a\u0018\u00010\u00180\u0018H\u0096\u0001J\u001e\u0010\u001e\u001a\u00020\n2\u000e\u0010\u001f\u001a\n \u000e*\u0004\u0018\u00018\u00008\u0000H\u0096\u0001¢\u0006\u0002\u0010 J\u001d\u0010!\u001a\u00020\u0002\"\u0012\b\u0001\u0010\"\u0018\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00000#H\u0086\bJ\u0081\u0001\u0010!\u001a\n \u000e*\u0004\u0018\u00010\u00140\u00142n\u0010$\u001aj\u0012.\b\u0001\u0012*\u0012\u000e\b\u0001\u0012\n \u000e*\u0004\u0018\u00018\u00008\u0000 \u000e*\u0014\u0012\u000e\b\u0001\u0012\n \u000e*\u0004\u0018\u00018\u00008\u0000\u0018\u00010#0# \u000e*4\u0012.\b\u0001\u0012*\u0012\u000e\b\u0001\u0012\n \u000e*\u0004\u0018\u00018\u00008\u0000 \u000e*\u0014\u0012\u000e\b\u0001\u0012\n \u000e*\u0004\u0018\u00018\u00008\u0000\u0018\u00010#0#\u0018\u00010\u00160\u0016H\u0096\u0001JA\u0010!\u001a\n \u000e*\u0004\u0018\u00010\u00140\u00142.\u0010%\u001a*\u0012\u000e\b\u0001\u0012\n \u000e*\u0004\u0018\u00018\u00008\u0000 \u000e*\u0014\u0012\u000e\b\u0001\u0012\n \u000e*\u0004\u0018\u00018\u00008\u0000\u0018\u00010&0&H\u0096\u0001J\u0081\u0001\u0010!\u001a\n \u000e*\u0004\u0018\u00010\u00140\u00142n\u0010'\u001aj\u0012.\b\u0001\u0012*\u0012\u000e\b\u0001\u0012\n \u000e*\u0004\u0018\u00018\u00008\u0000 \u000e*\u0014\u0012\u000e\b\u0001\u0012\n \u000e*\u0004\u0018\u00018\u00008\u0000\u0018\u00010#0# \u000e*4\u0012.\b\u0001\u0012*\u0012\u000e\b\u0001\u0012\n \u000e*\u0004\u0018\u00018\u00008\u0000 \u000e*\u0014\u0012\u000e\b\u0001\u0012\n \u000e*\u0004\u0018\u00018\u00008\u0000\u0018\u00010#0#\u0018\u00010\u00180\u0018H\u0096\u0001JA\u0010!\u001a\n \u000e*\u0004\u0018\u00010\u00140\u00142.\u0010%\u001a*\u0012\u000e\b\u0001\u0012\n \u000e*\u0004\u0018\u00018\u00008\u0000 \u000e*\u0014\u0012\u000e\b\u0001\u0012\n \u000e*\u0004\u0018\u00018\u00008\u0000\u0018\u00010#0#H\u0096\u0001J\u0081\u0001\u0010!\u001a\n \u000e*\u0004\u0018\u00010\u00140\u00142n\u0010'\u001aj\u0012.\b\u0001\u0012*\u0012\u000e\b\u0001\u0012\n \u000e*\u0004\u0018\u00018\u00008\u0000 \u000e*\u0014\u0012\u000e\b\u0001\u0012\n \u000e*\u0004\u0018\u00018\u00008\u0000\u0018\u00010#0# \u000e*4\u0012.\b\u0001\u0012*\u0012\u000e\b\u0001\u0012\n \u000e*\u0004\u0018\u00018\u00008\u0000 \u000e*\u0014\u0012\u000e\b\u0001\u0012\n \u000e*\u0004\u0018\u00018\u00008\u0000\u0018\u00010#0#\u0018\u00010\u00100\u0010H\u0096\u0001R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006(" }, d2 = { "Lru/elementcraft/commons/__libraries__/dev/misfitlabs/kotlinguice4/binder/KotlinLinkedBindingBuilder;", "T", "Lru/elementcraft/commons/__libraries__/dev/misfitlabs/kotlinguice4/binder/KotlinScopedBindingBuilder;", "Lru/elementcraft/commons/__libraries__/com/google/inject/binder/LinkedBindingBuilder;", "self", "(Lcom/google/inject/binder/LinkedBindingBuilder;)V", "delegate", "getDelegate", "()Lcom/google/inject/binder/LinkedBindingBuilder;", "asEagerSingleton", "", "in", "scope", "Lru/elementcraft/commons/__libraries__/com/google/inject/Scope;", "kotlin.jvm.PlatformType", "scopeAnnotation", "Ljava/lang/Class;", "", "to", "TImpl", "Lru/elementcraft/commons/__libraries__/com/google/inject/binder/ScopedBindingBuilder;", "targetKey", "Lru/elementcraft/commons/__libraries__/com/google/inject/Key;", "implementation", "Lru/elementcraft/commons/__libraries__/com/google/inject/TypeLiteral;", "toConstructor", "S", "constructor", "Ljava/lang/reflect/Constructor;", "type", "toInstance", "instance", "(Ljava/lang/Object;)V", "toProvider", "TProvider", "Lru/elementcraft/commons/__libraries__/jakarta/inject/Provider;", "providerKey", "provider", "Lru/elementcraft/commons/__libraries__/com/google/inject/Provider;", "providerType", "kotlin-guice" })
public abstract class KotlinLinkedBindingBuilder<T> extends KotlinScopedBindingBuilder implements LinkedBindingBuilder<T>
{
    @NotNull
    private final LinkedBindingBuilder<T> delegate;
    private final LinkedBindingBuilder<T> self;
    
    @NotNull
    @Override
    public LinkedBindingBuilder<T> getDelegate() {
        return this.delegate;
    }
    
    public KotlinLinkedBindingBuilder(@NotNull final LinkedBindingBuilder<T> self) {
        Intrinsics.checkNotNullParameter(self, "self");
        super(self);
        this.self = self;
        this.delegate = this.self;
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
        return this.self.to(targetKey);
    }
    
    @Override
    public ScopedBindingBuilder to(final TypeLiteral<? extends T> implementation) {
        return this.self.to(implementation);
    }
    
    @Override
    public ScopedBindingBuilder to(final Class<? extends T> implementation) {
        return this.self.to(implementation);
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
        return this.self.toProvider(providerKey);
    }
    
    @Override
    public ScopedBindingBuilder toProvider(final ru.elementcraft.commons.__libraries__.com.google.inject.Provider<? extends T> provider) {
        return this.self.toProvider(provider);
    }
    
    @Override
    public ScopedBindingBuilder toProvider(final TypeLiteral<? extends Provider<? extends T>> providerType) {
        return this.self.toProvider(providerType);
    }
    
    @Override
    public ScopedBindingBuilder toProvider(final Provider<? extends T> provider) {
        return this.self.toProvider(provider);
    }
    
    @Override
    public ScopedBindingBuilder toProvider(final Class<? extends Provider<? extends T>> providerType) {
        return this.self.toProvider(providerType);
    }
}
