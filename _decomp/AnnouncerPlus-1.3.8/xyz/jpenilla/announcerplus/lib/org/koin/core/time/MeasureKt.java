// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.koin.core.time;

import xyz.jpenilla.announcerplus.lib.kotlin.Pair;
import xyz.jpenilla.announcerplus.lib.org.koin.mp.KoinPlatformTimeTools;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 2, xi = 48, d1 = { "\u0000\u001e\n\u0000\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001e\u0010\u0000\u001a\u00060\u0001j\u0002`\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0086\b\u00f8\u0001\u0000\u001a0\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u0002H\b\u0012\b\u0012\u00060\u0001j\u0002`\u00020\u0007\"\u0004\b\u0000\u0010\b2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\b0\u0004H\u0086\b\u00f8\u0001\u0000\u001a0\u0010\t\u001a\u0012\u0012\u0004\u0012\u0002H\b\u0012\b\u0012\u00060\u0001j\u0002`\u00020\u0007\"\u0004\b\u0000\u0010\b2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\b0\u0004H\u0086\b\u00f8\u0001\u0000*\n\u0010\n\"\u00020\u00012\u00020\u0001\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000b" }, d2 = { "measureDuration", "", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/time/TimeInMillis;", "code", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function0;", "", "measureDurationForResult", "Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;", "T", "measureTimedValue", "TimeInMillis", "koin-core" })
@SourceDebugExtension({ "SMAP\nMeasure.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Measure.kt\norg/koin/core/time/MeasureKt\n*L\n1#1,54:1\n47#1,4:55\n47#1,4:59\n*S KotlinDebug\n*F\n+ 1 Measure.kt\norg/koin/core/time/MeasureKt\n*L\n33#1:55,4\n42#1:59,4\n*E\n" })
public final class MeasureKt
{
    public static final double measureDuration(@NotNull final Function0<Unit> code) {
        Intrinsics.checkNotNullParameter(code, "code");
        final int $i$f$measureDuration = 0;
        final int $i$f$measureTimedValue = 0;
        final long start$iv = KoinPlatformTimeTools.INSTANCE.getTimeInNanoSeconds();
        final Object value$iv = code.invoke();
        final long stop$iv = KoinPlatformTimeTools.INSTANCE.getTimeInNanoSeconds();
        return new Pair<Object, Number>((A)value$iv, (stop$iv - start$iv) / 1000000.0).getSecond().doubleValue();
    }
    
    @NotNull
    public static final <T> Pair<T, Double> measureDurationForResult(@NotNull final Function0<? extends T> code) {
        Intrinsics.checkNotNullParameter(code, "code");
        final int $i$f$measureDurationForResult = 0;
        final int $i$f$measureTimedValue = 0;
        final long start$iv = KoinPlatformTimeTools.INSTANCE.getTimeInNanoSeconds();
        final Object value$iv = code.invoke();
        final long stop$iv = KoinPlatformTimeTools.INSTANCE.getTimeInNanoSeconds();
        final Pair pair = new Pair((A)value$iv, (B)((stop$iv - start$iv) / 1000000.0));
        final Object value = pair.component1();
        final double duration = ((Number)pair.component2()).doubleValue();
        return new Pair<T, Double>((T)value, duration);
    }
    
    @NotNull
    public static final <T> Pair<T, Double> measureTimedValue(@NotNull final Function0<? extends T> code) {
        Intrinsics.checkNotNullParameter(code, "code");
        final int $i$f$measureTimedValue = 0;
        final long start = KoinPlatformTimeTools.INSTANCE.getTimeInNanoSeconds();
        final Object value = code.invoke();
        final long stop = KoinPlatformTimeTools.INSTANCE.getTimeInNanoSeconds();
        return new Pair<T, Double>((T)value, (stop - start) / 1000000.0);
    }
}
