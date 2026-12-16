// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.dev.misfitlabs.kotlinguice4.multibindings;

import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.com.google.inject.binder.LinkedBindingBuilder;
import ru.elementcraft.commons.__libraries__.dev.misfitlabs.kotlinguice4.binder.KotlinLinkedBindingBuilder;
import java.lang.annotation.Annotation;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.com.google.inject.multibindings.Multibinder;
import ru.elementcraft.commons.__libraries__.com.google.inject.Provider;
import java.util.Collection;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;
import ru.elementcraft.commons.__libraries__.com.google.inject.TypeLiteral;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.dev.misfitlabs.kotlinguice4.KotlinModule;

@Metadata(mv = { 1, 4, 2 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000l\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001f\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\u00020\u0003B!\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0002\u0010\bJ\u000e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0014J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0096\u0002J\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u0007J\b\u0010!\u001a\u00020\"H\u0016J\u000e\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0016J\"\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00150\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0002J\b\u0010%\u001a\u00020\u0017H\u0016R\u0082\u0001\u0010\t\u001av\u00124\u00122\u0012\u0012\u0012\u0010\u0012\f\u0012\n \f*\u0004\u0018\u00018\u00008\u00000\u000b \f*\u0018\u0012\u0012\u0012\u0010\u0012\f\u0012\n \f*\u0004\u0018\u00018\u00008\u00000\u000b\u0018\u00010\n0\n \f*:\u00124\u00122\u0012\u0012\u0012\u0010\u0012\f\u0012\n \f*\u0004\u0018\u00018\u00008\u00000\u000b \f*\u0018\u0012\u0012\u0012\u0010\u0012\f\u0012\n \f*\u0004\u0018\u00018\u00008\u00000\u000b\u0018\u00010\n0\n\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0082\u0001\u0010\r\u001av\u00124\u00122\u0012\u0012\u0012\u0010\u0012\f\u0012\n \f*\u0004\u0018\u00018\u00008\u00000\u000e \f*\u0018\u0012\u0012\u0012\u0010\u0012\f\u0012\n \f*\u0004\u0018\u00018\u00008\u00000\u000e\u0018\u00010\n0\n \f*:\u00124\u00122\u0012\u0012\u0012\u0010\u0012\f\u0012\n \f*\u0004\u0018\u00018\u00008\u00000\u000e \f*\u0018\u0012\u0012\u0012\u0010\u0012\f\u0012\n \f*\u0004\u0018\u00018\u00008\u00000\u000e\u0018\u00010\n0\n\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R2\u0010\u000f\u001a&\u0012\f\u0012\n \f*\u0004\u0018\u00018\u00008\u0000 \f*\u0012\u0012\f\u0012\n \f*\u0004\u0018\u00018\u00008\u0000\u0018\u00010\u00100\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0082\u0001\u0010\u0011\u001av\u00124\u00122\u0012\u0012\u0012\u0010\u0012\f\u0012\n \f*\u0004\u0018\u00018\u00008\u00000\u000b \f*\u0018\u0012\u0012\u0012\u0010\u0012\f\u0012\n \f*\u0004\u0018\u00018\u00008\u00000\u000b\u0018\u00010\u00120\u0012 \f*:\u00124\u00122\u0012\u0012\u0012\u0010\u0012\f\u0012\n \f*\u0004\u0018\u00018\u00008\u00000\u000b \f*\u0018\u0012\u0012\u0012\u0010\u0012\f\u0012\n \f*\u0004\u0018\u00018\u00008\u00000\u000b\u0018\u00010\u00120\u0012\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0082\u0001\u0010\u0013\u001av\u00124\u00122\u0012\u0012\u0012\u0010\u0012\f\u0012\n \f*\u0004\u0018\u00018\u00008\u00000\u000e \f*\u0018\u0012\u0012\u0012\u0010\u0012\f\u0012\n \f*\u0004\u0018\u00018\u00008\u00000\u000e\u0018\u00010\u00120\u0012 \f*:\u00124\u00122\u0012\u0012\u0012\u0010\u0012\f\u0012\n \f*\u0004\u0018\u00018\u00008\u00000\u000e \f*\u0018\u0012\u0012\u0012\u0010\u0012\f\u0012\n \f*\u0004\u0018\u00018\u00008\u00000\u000e\u0018\u00010\u00120\u0012\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00150\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0016\u001a\n \f*\u0004\u0018\u00010\u00170\u0017X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&" }, d2 = { "Lru/elementcraft/commons/__libraries__/dev/misfitlabs/kotlinguice4/multibindings/RealKotlinMultibinder;", "T", "Lru/elementcraft/commons/__libraries__/dev/misfitlabs/kotlinguice4/multibindings/KotlinMultibinder;", "Lru/elementcraft/commons/__libraries__/dev/misfitlabs/kotlinguice4/KotlinModule;", "delegate", "Lru/elementcraft/commons/__libraries__/com/google/inject/multibindings/Multibinder;", "key", "Lru/elementcraft/commons/__libraries__/com/google/inject/Key;", "(Lcom/google/inject/multibindings/Multibinder;Lcom/google/inject/Key;)V", "collectionOfJakartaProvidersKey", "", "Lru/elementcraft/commons/__libraries__/jakarta/inject/Provider;", "kotlin.jvm.PlatformType", "collectionOfProvidersKey", "Lru/elementcraft/commons/__libraries__/com/google/inject/Provider;", "elementType", "Lru/elementcraft/commons/__libraries__/com/google/inject/TypeLiteral;", "mutableCollectionOfJakartaProvidersKey", "", "mutableCollectionOfProvidersKey", "setKey", "", "setName", "", "addBinding", "Lru/elementcraft/commons/__libraries__/dev/misfitlabs/kotlinguice4/binder/KotlinLinkedBindingBuilder;", "configure", "", "equals", "", "other", "", "getKeyForNewItem", "hashCode", "", "permitDuplicates", "setKeyFor", "toString", "kotlin-guice" })
public final class RealKotlinMultibinder<T> extends KotlinModule implements KotlinMultibinder<T>
{
    private final TypeLiteral<T> elementType;
    private final Key<Set<T>> setKey;
    private final Key<Collection<Provider<T>>> collectionOfProvidersKey;
    private final Key<Collection<ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<T>>> collectionOfJakartaProvidersKey;
    private final Key<Collection<Provider<T>>> mutableCollectionOfProvidersKey;
    private final Key<Collection<ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<T>>> mutableCollectionOfJakartaProvidersKey;
    private final String setName;
    private final Multibinder<T> delegate;
    
    private final Key<Set<T>> setKeyFor(final Key<T> key) {
        Key<Set<Object>> value;
        if (key.getAnnotation() == null && key.getAnnotationType() == null) {
            final TypeLiteral<T> elementType = this.elementType;
            Intrinsics.checkNotNullExpressionValue(elementType, "elementType");
            Intrinsics.checkNotNullExpressionValue(value = Key.get((TypeLiteral<Set<Object>>)KotlinMultibinderKt.setOf(elementType)), "Key.get(setOf(elementType))");
        }
        else {
            Key<Set<Object>> value2;
            if (key.getAnnotation() != null) {
                final TypeLiteral<T> elementType2 = this.elementType;
                Intrinsics.checkNotNullExpressionValue(elementType2, "elementType");
                value = (value2 = Key.get((TypeLiteral<Set<Object>>)KotlinMultibinderKt.setOf(elementType2), key.getAnnotation()));
            }
            else {
                final TypeLiteral<T> elementType3 = this.elementType;
                Intrinsics.checkNotNullExpressionValue(elementType3, "elementType");
                value = (value2 = Key.get((TypeLiteral<Set<Object>>)KotlinMultibinderKt.setOf(elementType3), key.getAnnotationType()));
            }
            Intrinsics.checkNotNullExpressionValue(value2, "if (key.annotation != nu\u2026annotationType)\n        }");
        }
        return (Key<Set<T>>)value;
    }
    
    @Override
    protected void configure() {
        this.bind(this.collectionOfProvidersKey).to(this.mutableCollectionOfProvidersKey);
        this.bind(this.collectionOfJakartaProvidersKey).to(this.mutableCollectionOfJakartaProvidersKey);
    }
    
    @NotNull
    @Override
    public KotlinLinkedBindingBuilder<T> addBinding() {
        final LinkedBindingBuilder<T> addBinding = this.delegate.addBinding();
        Intrinsics.checkNotNullExpressionValue(addBinding, "delegate.addBinding()");
        return new KotlinLinkedBindingBuilderImpl<T>((LinkedBindingBuilder<Object>)addBinding);
    }
    
    @NotNull
    @Override
    public KotlinMultibinder<T> permitDuplicates() {
        this.delegate.permitDuplicates();
        return this;
    }
    
    @NotNull
    public final Key<T> getKeyForNewItem() {
        final Key<T> value = Key.get(this.elementType, new RealElement(this.setName, Element.Type.MULTIBINDER, ""));
        Intrinsics.checkNotNullExpressionValue(value, "Key.get<T>(elementType, \u2026etName, MULTIBINDER, \"\"))");
        return value;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (Intrinsics.areEqual((other != null) ? other.getClass() : null, this.getClass()) ^ true) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type dev.misfitlabs.kotlinguice4.multibindings.RealKotlinMultibinder<*>");
        }
        final RealKotlinMultibinder realKotlinMultibinder = (RealKotlinMultibinder)other;
        return !(Intrinsics.areEqual(this.setKey, ((RealKotlinMultibinder)other).setKey) ^ true);
    }
    
    @Override
    public int hashCode() {
        return this.setKey.hashCode();
    }
    
    @NotNull
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        final String setName = this.setName;
        Intrinsics.checkNotNullExpressionValue(setName, "setName");
        return sb.append((setName.length() == 0) ? "" : (this.setName + " ")).append("KotlinMultibinder<").append(this.elementType).append(">").toString();
    }
    
    public RealKotlinMultibinder(@NotNull final Multibinder<T> delegate, @NotNull final Key<T> key) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(key, "key");
        this.delegate = delegate;
        this.elementType = key.getTypeLiteral();
        this.setKey = this.setKeyFor(key);
        final Key<Set<T>> setKey = this.setKey;
        final TypeLiteral<T> elementType = this.elementType;
        Intrinsics.checkNotNullExpressionValue(elementType, "elementType");
        this.collectionOfProvidersKey = setKey.ofType(KotlinMultibinderKt.collectionOfProvidersOf(elementType));
        final Key<Set<T>> setKey2 = this.setKey;
        final TypeLiteral<T> elementType2 = this.elementType;
        Intrinsics.checkNotNullExpressionValue(elementType2, "elementType");
        this.collectionOfJakartaProvidersKey = setKey2.ofType(KotlinMultibinderKt.collectionOfJakartaProvidersOf(elementType2));
        final Key<Set<T>> setKey3 = this.setKey;
        final TypeLiteral<T> elementType3 = this.elementType;
        Intrinsics.checkNotNullExpressionValue(elementType3, "elementType");
        this.mutableCollectionOfProvidersKey = setKey3.ofType(KotlinMultibinderKt.mutableCollectionOfProvidersOf(elementType3));
        final Key<Set<T>> setKey4 = this.setKey;
        final TypeLiteral<T> elementType4 = this.elementType;
        Intrinsics.checkNotNullExpressionValue(elementType4, "elementType");
        this.mutableCollectionOfJakartaProvidersKey = setKey4.ofType(KotlinMultibinderKt.mutableCollectionOfJakartaProvidersOf(elementType4));
        this.setName = RealElement.nameOf(key);
    }
}
