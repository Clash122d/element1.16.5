// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.collections;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.PublishedApi;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmName;
import java.util.NoSuchElementException;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 5, xi = 49, d1 = { "\u0000\u001e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0002\u001a3\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0001*\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001aQ\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00010\u0003\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0001*\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00010\u00032!\u0010\b\u001a\u001d\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u0002H\u00010\t\u001aX\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00010\f\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0001*\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00010\f2!\u0010\b\u001a\u001d\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u0002H\u00010\tH\u0007¢\u0006\u0002\b\r¨\u0006\u000e" }, d2 = { "getOrImplicitDefault", "V", "K", "", "key", "getOrImplicitDefaultNullable", "(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Object;", "withDefault", "defaultValue", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "Lxyz/jpenilla/announcerplus/lib/kotlin/ParameterName;", "name", "", "withDefaultMutable", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" }, xs = "xyz/jpenilla/announcerplus/lib/kotlin/collections/MapsKt")
@SourceDebugExtension({ "SMAP\nMapWithDefault.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapWithDefault.kt\nkotlin/collections/MapsKt__MapWithDefaultKt\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,104:1\n350#2,6:105\n*S KotlinDebug\n*F\n+ 1 MapWithDefault.kt\nkotlin/collections/MapsKt__MapWithDefaultKt\n*L\n24#1:105,6\n*E\n" })
class MapsKt__MapWithDefaultKt
{
    @JvmName(name = "getOrImplicitDefaultNullable")
    @PublishedApi
    public static final <K, V> V getOrImplicitDefaultNullable(@NotNull final Map<K, ? extends V> $this$getOrImplicitDefault, final K key) {
        Intrinsics.checkNotNullParameter($this$getOrImplicitDefault, "<this>");
        if ($this$getOrImplicitDefault instanceof MapWithDefault) {
            return (V)$this$getOrImplicitDefault.getOrImplicitDefault(key);
        }
        final Map $this$getOrElseNullable$iv = $this$getOrImplicitDefault;
        final int $i$f$getOrElseNullable = 0;
        final Object value$iv = $this$getOrElseNullable$iv.get(key);
        if (value$iv == null && !$this$getOrElseNullable$iv.containsKey(key)) {
            final int n = 0;
            throw new NoSuchElementException("Key " + key + " is missing in the map.");
        }
        return (V)value$iv;
    }
    
    @NotNull
    public static final <K, V> Map<K, V> withDefault(@NotNull final Map<K, ? extends V> $this$withDefault, @NotNull final Function1<? super K, ? extends V> defaultValue) {
        Intrinsics.checkNotNullParameter($this$withDefault, "<this>");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        return (Map<K, V>)(($this$withDefault instanceof MapWithDefault) ? withDefault(((MapWithDefault<Object, ?>)$this$withDefault).getMap(), (Function1<? super Object, ?>)defaultValue) : new MapWithDefaultImpl<Object, Object>((Map<Object, ?>)$this$withDefault, (Function1<? super Object, ?>)defaultValue));
    }
    
    @JvmName(name = "withDefaultMutable")
    @NotNull
    public static final <K, V> Map<K, V> withDefaultMutable(@NotNull final Map<K, V> $this$withDefault, @NotNull final Function1<? super K, ? extends V> defaultValue) {
        Intrinsics.checkNotNullParameter($this$withDefault, "<this>");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        return (Map<K, V>)(($this$withDefault instanceof MutableMapWithDefault) ? withDefaultMutable(((MutableMapWithDefault<Object, Object>)$this$withDefault).getMap(), (Function1<? super Object, ?>)defaultValue) : new MutableMapWithDefaultImpl<Object, Object>((Map<Object, Object>)$this$withDefault, (Function1<? super Object, ?>)defaultValue));
    }
    
    public MapsKt__MapWithDefaultKt() {
    }
}
