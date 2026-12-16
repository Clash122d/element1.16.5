// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.dev.misfitlabs.kotlinguice4.multibindings;

import org.jetbrains.annotations.Nullable;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.com.google.inject.binder.LinkedBindingBuilder;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.dev.misfitlabs.kotlinguice4.binder.KotlinLinkedBindingBuilder;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.com.google.inject.Module;
import java.util.Collection;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.com.google.inject.Provider;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;
import ru.elementcraft.commons.__libraries__.com.google.inject.TypeLiteral;
import ru.elementcraft.commons.__libraries__.com.google.inject.Binder;
import ru.elementcraft.commons.__libraries__.com.google.inject.multibindings.MapBinder;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.dev.misfitlabs.kotlinguice4.KotlinModule;

@Metadata(mv = { 1, 4, 2 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000d\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u00032\u00020\u0004BW\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\n\u0012\u0018\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000e0\r¢\u0006\u0002\u0010\u000fJ\u001b\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00010\u00162\u0006\u0010\u0017\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0018J\b\u0010\u0019\u001a\u00020\u001aH\u0014J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0096\u0002J\u0019\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00010\r2\u0006\u0010\u0017\u001a\u00028\u0000¢\u0006\u0002\u0010 J\b\u0010!\u001a\u00020\"H\u0016J\u0014\u0010#\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003H\u0016J\b\u0010$\u001a\u00020\u0013H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\n \u0014*\u0004\u0018\u00010\u00130\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%" }, d2 = { "Lru/elementcraft/commons/__libraries__/dev/misfitlabs/kotlinguice4/multibindings/RealKotlinMapBinder;", "K", "V", "Lru/elementcraft/commons/__libraries__/dev/misfitlabs/kotlinguice4/multibindings/KotlinMapBinder;", "Lru/elementcraft/commons/__libraries__/dev/misfitlabs/kotlinguice4/KotlinModule;", "delegate", "Lru/elementcraft/commons/__libraries__/com/google/inject/multibindings/MapBinder;", "binder", "Lru/elementcraft/commons/__libraries__/com/google/inject/Binder;", "keyType", "Lru/elementcraft/commons/__libraries__/com/google/inject/TypeLiteral;", "valueType", "mapKey", "Lru/elementcraft/commons/__libraries__/com/google/inject/Key;", "", "(Lcom/google/inject/multibindings/MapBinder;Lcom/google/inject/Binder;Lcom/google/inject/TypeLiteral;Lcom/google/inject/TypeLiteral;Lcom/google/inject/Key;)V", "bindingSelection", "Lru/elementcraft/commons/__libraries__/dev/misfitlabs/kotlinguice4/multibindings/MapBindingSelection;", "setName", "", "kotlin.jvm.PlatformType", "addBinding", "Lru/elementcraft/commons/__libraries__/dev/misfitlabs/kotlinguice4/binder/KotlinLinkedBindingBuilder;", "key", "(Ljava/lang/Object;)Ldev/misfitlabs/kotlinguice4/binder/KotlinLinkedBindingBuilder;", "configure", "", "equals", "", "other", "", "getKeyForNewValue", "(Ljava/lang/Object;)Lcom/google/inject/Key;", "hashCode", "", "permitDuplicates", "toString", "kotlin-guice" })
public final class RealKotlinMapBinder<K, V> extends KotlinModule implements KotlinMapBinder<K, V>
{
    private final MapBindingSelection<K, V> bindingSelection;
    private final String setName;
    private final MapBinder<K, V> delegate;
    private final Binder binder;
    private final TypeLiteral<K> keyType;
    private final TypeLiteral<V> valueType;
    
    @Override
    protected void configure() {
        this.bind(this.bindingSelection.getProviderMapKey()).to(this.bindingSelection.getMutableProviderMapKey());
        this.bind(this.bindingSelection.getJakartaProviderMapKey()).to(this.bindingSelection.getMutableJakartaProviderMapKey());
        this.bind(this.bindingSelection.getSetOfEntryOfJakartaProviderKey()).to(this.bindingSelection.getMutableSetOfEntryOfJakartaProviderKey());
        this.bind(this.bindingSelection.getCollectionOfProviderOfEntryOfProviderKey()).to(this.bindingSelection.getMutableCollectionOfProviderOfEntryOfProviderKey());
        this.bind(this.bindingSelection.getCollectionOfJakartaProviderOfEntryOfProviderKey()).to(this.bindingSelection.getMutableCollectionOfJakartaProviderOfEntryOfProviderKey());
    }
    
    @NotNull
    @Override
    public KotlinMapBinder<K, V> permitDuplicates() {
        this.delegate.permitDuplicates();
        this.binder.install(new KotlinMultimapModule<Object, Object>(this.bindingSelection));
        return this;
    }
    
    @NotNull
    @Override
    public KotlinLinkedBindingBuilder<V> addBinding(final K key) {
        final LinkedBindingBuilder<V> addBinding = this.delegate.addBinding(key);
        Intrinsics.checkNotNullExpressionValue(addBinding, "delegate.addBinding(key)");
        return new KotlinLinkedBindingBuilderImpl<V>((LinkedBindingBuilder<Object>)addBinding);
    }
    
    @NotNull
    public final Key<V> getKeyForNewValue(final K key) {
        final Key<V> value = Key.get(this.valueType, new RealElement(this.setName, Element.Type.MAPBINDER, this.keyType.toString()));
        Intrinsics.checkNotNullExpressionValue(value, "Key.get<V>(valueType, Re\u2026DER, keyType.toString()))");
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
            throw new NullPointerException("null cannot be cast to non-null type dev.misfitlabs.kotlinguice4.multibindings.RealKotlinMapBinder<*, *>");
        }
        final RealKotlinMapBinder realKotlinMapBinder = (RealKotlinMapBinder)other;
        return !(Intrinsics.areEqual(this.bindingSelection, ((RealKotlinMapBinder)other).bindingSelection) ^ true);
    }
    
    @Override
    public int hashCode() {
        return this.bindingSelection.hashCode();
    }
    
    @NotNull
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        final String setName = this.setName;
        Intrinsics.checkNotNullExpressionValue(setName, "setName");
        return sb.append((setName.length() == 0) ? "" : (this.setName + " ")).append("KotlinMapBinder<").append(this.keyType).append(", ").append(this.valueType).append(">").toString();
    }
    
    public RealKotlinMapBinder(@NotNull final MapBinder<K, V> delegate, @NotNull final Binder binder, @NotNull final TypeLiteral<K> keyType, @NotNull final TypeLiteral<V> valueType, @NotNull final Key<Map<K, V>> mapKey) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(binder, "binder");
        Intrinsics.checkNotNullParameter(keyType, "keyType");
        Intrinsics.checkNotNullParameter(valueType, "valueType");
        Intrinsics.checkNotNullParameter(mapKey, "mapKey");
        this.delegate = delegate;
        this.binder = binder;
        this.keyType = keyType;
        this.valueType = valueType;
        this.bindingSelection = new MapBindingSelection<K, V>(this.keyType, this.valueType, mapKey);
        this.setName = RealElement.nameOf(mapKey);
    }
}
