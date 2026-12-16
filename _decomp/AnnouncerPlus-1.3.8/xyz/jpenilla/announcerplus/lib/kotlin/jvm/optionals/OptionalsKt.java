// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.jvm.optionals;

import xyz.jpenilla.announcerplus.lib.kotlin.sequences.Sequence;
import java.util.Set;
import java.util.List;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.ExperimentalStdlibApi;
import xyz.jpenilla.announcerplus.lib.kotlin.WasExperimental;
import xyz.jpenilla.announcerplus.lib.kotlin.SinceKotlin;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import java.util.Optional;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 2, xi = 48, d1 = { "\u00000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u001f\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\"\n\u0000\u001a$\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\n\u0012\u0006\b\u0001\u0012\u0002H\u00020\u0004H\u0007\u001a,\u0010\u0005\u001a\u0002H\u0002\"\u0004\b\u0000\u0010\u0002*\f\u0012\b\b\u0001\u0012\u0004\b\u0002H\u00020\u00042\u0006\u0010\u0006\u001a\u0002H\u0002H\u0007\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0007\u001aC\u0010\b\u001a\u0002H\u0002\"\u0004\b\u0000\u0010\u0002*\f\u0012\b\b\u0001\u0012\u0004\b\u0002H\u00020\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00020\tH\u0087\b\u00f8\u0001\u0001\u00f8\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0000¢\u0006\u0002\u0010\n\u001a#\u0010\u000b\u001a\u0004\u0018\u0001H\u0002\"\b\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u0004H\u0007¢\u0006\u0002\u0010\f\u001a;\u0010\r\u001a\u0002H\u000e\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\u0010\b\u0001\u0010\u000e*\n\u0012\u0006\b\u0000\u0012\u0002H\u00020\u000f*\b\u0012\u0004\u0012\u0002H\u00020\u00042\u0006\u0010\u0010\u001a\u0002H\u000eH\u0007¢\u0006\u0002\u0010\u0011\u001a$\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0013\"\b\b\u0000\u0010\u0002*\u00020\u0003*\n\u0012\u0006\b\u0001\u0012\u0002H\u00020\u0004H\u0007\u001a$\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0015\"\b\b\u0000\u0010\u0002*\u00020\u0003*\n\u0012\u0006\b\u0001\u0012\u0002H\u00020\u0004H\u0007\u0082\u0002\u000b\n\u0002\b9\n\u0005\b\u009920\u0001¨\u0006\u0016" }, d2 = { "asSequence", "Lxyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence;", "T", "", "Ljava/util/Optional;", "getOrDefault", "defaultValue", "(Ljava/util/Optional;Ljava/lang/Object;)Ljava/lang/Object;", "getOrElse", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function0;", "(Ljava/util/Optional;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "getOrNull", "(Ljava/util/Optional;)Ljava/lang/Object;", "toCollection", "C", "", "destination", "(Ljava/util/Optional;Ljava/util/Collection;)Ljava/util/Collection;", "toList", "", "toSet", "", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib-jdk8" })
public final class OptionalsKt
{
    @SinceKotlin(version = "1.8")
    @WasExperimental(markerClass = { ExperimentalStdlibApi.class })
    @Nullable
    public static final <T> T getOrNull(@NotNull final Optional<T> $this$getOrNull) {
        Intrinsics.checkNotNullParameter($this$getOrNull, "<this>");
        return $this$getOrNull.orElse(null);
    }
    
    @SinceKotlin(version = "1.8")
    @WasExperimental(markerClass = { ExperimentalStdlibApi.class })
    public static final <T> T getOrDefault(@NotNull final Optional<? extends T> $this$getOrDefault, final T defaultValue) {
        Intrinsics.checkNotNullParameter($this$getOrDefault, "<this>");
        return $this$getOrDefault.isPresent() ? $this$getOrDefault.get() : defaultValue;
    }
    
    @SinceKotlin(version = "1.8")
    @WasExperimental(markerClass = { ExperimentalStdlibApi.class })
    public static final <T> T getOrElse(@NotNull final Optional<? extends T> $this$getOrElse, @NotNull final Function0<? extends T> defaultValue) {
        Intrinsics.checkNotNullParameter($this$getOrElse, "<this>");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        final int $i$f$getOrElse = 0;
        return (T)($this$getOrElse.isPresent() ? $this$getOrElse.get() : defaultValue.invoke());
    }
    
    @SinceKotlin(version = "1.8")
    @WasExperimental(markerClass = { ExperimentalStdlibApi.class })
    @NotNull
    public static final <T, C extends Collection<? super T>> C toCollection(@NotNull final Optional<T> $this$toCollection, @NotNull final C destination) {
        Intrinsics.checkNotNullParameter($this$toCollection, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        if ($this$toCollection.isPresent()) {
            final Object value = $this$toCollection.get();
            Intrinsics.checkNotNullExpressionValue(value, "get(...)");
            destination.add((Object)value);
        }
        return destination;
    }
    
    @SinceKotlin(version = "1.8")
    @WasExperimental(markerClass = { ExperimentalStdlibApi.class })
    @NotNull
    public static final <T> List<T> toList(@NotNull final Optional<? extends T> $this$toList) {
        Intrinsics.checkNotNullParameter($this$toList, "<this>");
        return (List<T>)($this$toList.isPresent() ? CollectionsKt__CollectionsJVMKt.listOf($this$toList.get()) : CollectionsKt__CollectionsKt.emptyList());
    }
    
    @SinceKotlin(version = "1.8")
    @WasExperimental(markerClass = { ExperimentalStdlibApi.class })
    @NotNull
    public static final <T> Set<T> toSet(@NotNull final Optional<? extends T> $this$toSet) {
        Intrinsics.checkNotNullParameter($this$toSet, "<this>");
        return (Set<T>)($this$toSet.isPresent() ? SetsKt__SetsJVMKt.setOf($this$toSet.get()) : SetsKt__SetsKt.emptySet());
    }
    
    @SinceKotlin(version = "1.8")
    @WasExperimental(markerClass = { ExperimentalStdlibApi.class })
    @NotNull
    public static final <T> Sequence<T> asSequence(@NotNull final Optional<? extends T> $this$asSequence) {
        Intrinsics.checkNotNullParameter($this$asSequence, "<this>");
        return $this$asSequence.isPresent() ? SequencesKt__SequencesKt.sequenceOf($this$asSequence.get()) : SequencesKt__SequencesKt.emptySequence();
    }
}
