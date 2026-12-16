// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.dev.misfitlabs.kotlinguice4.multibindings;

import kotlin.PublishedApi;
import ru.elementcraft.commons.__libraries__.com.google.inject.Module;
import java.lang.annotation.Annotation;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;
import ru.elementcraft.commons.__libraries__.com.google.inject.multibindings.MapBinder;
import ru.elementcraft.commons.__libraries__.com.google.inject.TypeLiteral;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.com.google.inject.Binder;
import ru.elementcraft.commons.__libraries__.dev.misfitlabs.kotlinguice4.binder.KotlinLinkedBindingBuilder;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 4, 2 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u0000 \t*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003:\u0001\tJ\u001b\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u00052\u0006\u0010\u0006\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0007J\u0014\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000H&¨\u0006\n" }, d2 = { "Lru/elementcraft/commons/__libraries__/dev/misfitlabs/kotlinguice4/multibindings/KotlinMapBinder;", "K", "V", "", "addBinding", "Lru/elementcraft/commons/__libraries__/dev/misfitlabs/kotlinguice4/binder/KotlinLinkedBindingBuilder;", "key", "(Ljava/lang/Object;)Ldev/misfitlabs/kotlinguice4/binder/KotlinLinkedBindingBuilder;", "permitDuplicates", "Companion", "kotlin-guice" })
public interface KotlinMapBinder<K, V>
{
    @NotNull
    public static final Companion Companion = KotlinMapBinder.Companion.$$INSTANCE;
    
    @NotNull
    KotlinMapBinder<K, V> permitDuplicates();
    
    @NotNull
    KotlinLinkedBindingBuilder<V> addBinding(final K p0);
    
    @Metadata(mv = { 1, 4, 2 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J9\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u0002H\u00060\u0004\"\u0006\b\u0002\u0010\u0005\u0018\u0001\"\u0006\b\u0003\u0010\u0006\u0018\u0001\"\n\b\u0004\u0010\u0007\u0018\u0001*\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0086\bJ5\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u0002H\u00060\u0004\"\u0006\b\u0002\u0010\u0005\u0018\u0001\"\u0006\b\u0003\u0010\u0006\u0018\u00012\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\bH\u0086\bJ-\u0010\f\u001a\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u0002H\u00060\u0004\"\u0006\b\u0002\u0010\u0005\u0018\u0001\"\u0006\b\u0003\u0010\u0006\u0018\u00012\u0006\u0010\t\u001a\u00020\nH\u0086\bJI\u0010\r\u001a\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u0002H\u00060\u000e\"\u0004\b\u0002\u0010\u0005\"\u0004\b\u0003\u0010\u00062\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u00050\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0012H\u0000¢\u0006\u0002\b\u0013Jr\u0010\r\u001a\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u0002H\u00060\u000e\"\u0004\b\u0002\u0010\u0005\"\u0004\b\u0003\u0010\u00062\u0006\u0010\t\u001a\u00020\n2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u0002H\u00060\u00152\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u00050\u00102\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00060\u00102\u0018\u0010\u0017\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u0002H\u00060\u00180\u0012H\u0001¨\u0006\u0019" }, d2 = { "Lru/elementcraft/commons/__libraries__/dev/misfitlabs/kotlinguice4/multibindings/KotlinMapBinder$Companion;", "", "()V", "newAnnotatedMapBinder", "Lru/elementcraft/commons/__libraries__/dev/misfitlabs/kotlinguice4/multibindings/KotlinMapBinder;", "K", "V", "TAnn", "", "binder", "Lru/elementcraft/commons/__libraries__/com/google/inject/Binder;", "annotation", "newMapBinder", "newRealMapBinder", "Lru/elementcraft/commons/__libraries__/dev/misfitlabs/kotlinguice4/multibindings/RealKotlinMapBinder;", "keyType", "Lru/elementcraft/commons/__libraries__/com/google/inject/TypeLiteral;", "valueTypeAndAnnotation", "Lru/elementcraft/commons/__libraries__/com/google/inject/Key;", "newRealMapBinder$kotlin_guice", "mapBinder", "Lru/elementcraft/commons/__libraries__/com/google/inject/multibindings/MapBinder;", "valueType", "mapKey", "", "kotlin-guice" })
    public static final class Companion
    {
        static final /* synthetic */ Companion $$INSTANCE;
        
        @NotNull
        public final <K, V> RealKotlinMapBinder<K, V> newRealMapBinder$kotlin_guice(@NotNull final Binder binder, @NotNull final TypeLiteral<K> keyType, @NotNull final Key<V> valueTypeAndAnnotation) {
            Intrinsics.checkNotNullParameter(binder, "binder");
            Intrinsics.checkNotNullParameter(keyType, "keyType");
            Intrinsics.checkNotNullParameter(valueTypeAndAnnotation, "valueTypeAndAnnotation");
            final TypeLiteral typeLiteral;
            final TypeLiteral valueType = typeLiteral = valueTypeAndAnnotation.getTypeLiteral();
            Intrinsics.checkNotNullExpressionValue(typeLiteral, "valueType");
            final Key mapKey = valueTypeAndAnnotation.ofType((TypeLiteral<Map<K, Object>>)KotlinMapBinderKt.mapOf(keyType, (TypeLiteral<V>)typeLiteral));
            final MapBinder mapBinder = (valueTypeAndAnnotation.getAnnotation() != null) ? MapBinder.newMapBinder(binder, keyType, (TypeLiteral<Object>)valueType, valueTypeAndAnnotation.getAnnotation()) : ((valueTypeAndAnnotation.getAnnotationType() != null) ? MapBinder.newMapBinder(binder, keyType, (TypeLiteral<Object>)valueType, valueTypeAndAnnotation.getAnnotationType()) : MapBinder.newMapBinder(binder, keyType, (TypeLiteral<Object>)valueType));
            final Companion companion = this;
            final MapBinder mapBinder2 = mapBinder;
            Intrinsics.checkNotNullExpressionValue(mapBinder2, "mapBinder");
            final TypeLiteral valueType2 = valueType;
            final Key key = mapKey;
            Intrinsics.checkNotNullExpressionValue(key, "mapKey");
            return companion.newRealMapBinder(binder, mapBinder2, keyType, valueType2, (Key<Map<K, V>>)key);
        }
        
        @PublishedApi
        @NotNull
        public final <K, V> RealKotlinMapBinder<K, V> newRealMapBinder(@NotNull final Binder binder, @NotNull final MapBinder<K, V> mapBinder, @NotNull final TypeLiteral<K> keyType, @NotNull final TypeLiteral<V> valueType, @NotNull final Key<Map<K, V>> mapKey) {
            Intrinsics.checkNotNullParameter(binder, "binder");
            Intrinsics.checkNotNullParameter(mapBinder, "mapBinder");
            Intrinsics.checkNotNullParameter(keyType, "keyType");
            Intrinsics.checkNotNullParameter(valueType, "valueType");
            Intrinsics.checkNotNullParameter(mapKey, "mapKey");
            final Binder skipSources;
            final Binder skippingBinder = skipSources = binder.skipSources(RealKotlinMapBinder.class, KotlinMapBinder.class, Companion.class);
            Intrinsics.checkNotNullExpressionValue(skipSources, "skippingBinder");
            final RealKotlinMapBinder kotlinMapBinder = new RealKotlinMapBinder((MapBinder<Object, Object>)mapBinder, skipSources, (TypeLiteral<Object>)keyType, (TypeLiteral<Object>)valueType, (Key<Map<Object, Object>>)mapKey);
            skippingBinder.install(kotlinMapBinder);
            return kotlinMapBinder;
        }
        
        private Companion() {
        }
        
        static {
            $$INSTANCE = new Companion();
        }
    }
}
