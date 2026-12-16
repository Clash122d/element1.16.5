// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.time;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.WasExperimental;
import xyz.jpenilla.announcerplus.lib.kotlin.SinceKotlin;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 2, xi = 48, d1 = { "\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a,\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0087\b\u00f8\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0002\u0010\u0005\u001a3\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\b0\u0007\"\u0004\b\u0000\u0010\b2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u0002H\b0\u0003H\u0087\b\u00f8\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001\u001a0\u0010\u0000\u001a\u00020\u0001*\u00020\t2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0087\b\u00f8\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0002\u0010\n\u001a0\u0010\u0000\u001a\u00020\u0001*\u00020\u000b2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0087\b\u00f8\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0002\u0010\f\u001a7\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\b0\u0007\"\u0004\b\u0000\u0010\b*\u00020\t2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u0002H\b0\u0003H\u0087\b\u00f8\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001\u001a7\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\b0\u0007\"\u0004\b\u0000\u0010\b*\u00020\u000b2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u0002H\b0\u0003H\u0087\b\u00f8\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\r" }, d2 = { "measureTime", "Lxyz/jpenilla/announcerplus/lib/kotlin/time/Duration;", "block", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function0;", "", "(Lkotlin/jvm/functions/Function0;)J", "measureTimedValue", "Lxyz/jpenilla/announcerplus/lib/kotlin/time/TimedValue;", "T", "Lxyz/jpenilla/announcerplus/lib/kotlin/time/TimeSource;", "(Lkotlin/time/TimeSource;Lkotlin/jvm/functions/Function0;)J", "Lxyz/jpenilla/announcerplus/lib/kotlin/time/TimeSource$Monotonic;", "(Lkotlin/time/TimeSource$Monotonic;Lkotlin/jvm/functions/Function0;)J", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" })
@SourceDebugExtension({ "SMAP\nmeasureTime.kt\nKotlin\n*S Kotlin\n*F\n+ 1 measureTime.kt\nkotlin/time/MeasureTimeKt\n*L\n1#1,121:1\n50#1,7:122\n113#1,7:129\n*S KotlinDebug\n*F\n+ 1 measureTime.kt\nkotlin/time/MeasureTimeKt\n*L\n21#1:122,7\n83#1:129,7\n*E\n" })
public final class MeasureTimeKt
{
    @SinceKotlin(version = "1.9")
    @WasExperimental(markerClass = { ExperimentalTime.class })
    public static final long measureTime(@NotNull final Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        final int $i$f$measureTime = 0;
        final TimeSource.Monotonic $this$measureTime$iv = TimeSource.Monotonic.INSTANCE;
        final int $i$f$measureTime2 = 0;
        final long mark$iv = $this$measureTime$iv.markNow-z9LOYto();
        block.invoke();
        return TimeSource.Monotonic.ValueTimeMark.elapsedNow-UwyO8pc(mark$iv);
    }
    
    @SinceKotlin(version = "1.9")
    @WasExperimental(markerClass = { ExperimentalTime.class })
    public static final long measureTime(@NotNull final TimeSource $this$measureTime, @NotNull final Function0<Unit> block) {
        Intrinsics.checkNotNullParameter($this$measureTime, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        final int $i$f$measureTime = 0;
        final TimeMark mark = $this$measureTime.markNow();
        block.invoke();
        return mark.elapsedNow-UwyO8pc();
    }
    
    @SinceKotlin(version = "1.9")
    @WasExperimental(markerClass = { ExperimentalTime.class })
    public static final long measureTime(@NotNull final TimeSource.Monotonic $this$measureTime, @NotNull final Function0<Unit> block) {
        Intrinsics.checkNotNullParameter($this$measureTime, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        final int $i$f$measureTime = 0;
        final long mark = $this$measureTime.markNow-z9LOYto();
        block.invoke();
        return TimeSource.Monotonic.ValueTimeMark.elapsedNow-UwyO8pc(mark);
    }
    
    @SinceKotlin(version = "1.9")
    @WasExperimental(markerClass = { ExperimentalTime.class })
    @NotNull
    public static final <T> TimedValue<T> measureTimedValue(@NotNull final Function0<? extends T> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        final int $i$f$measureTimedValue = 0;
        final TimeSource.Monotonic $this$measureTimedValue$iv = TimeSource.Monotonic.INSTANCE;
        final int $i$f$measureTimedValue2 = 0;
        final long mark$iv = $this$measureTimedValue$iv.markNow-z9LOYto();
        final Object result$iv = block.invoke();
        return new TimedValue<T>(result$iv, TimeSource.Monotonic.ValueTimeMark.elapsedNow-UwyO8pc(mark$iv), null);
    }
    
    @SinceKotlin(version = "1.9")
    @WasExperimental(markerClass = { ExperimentalTime.class })
    @NotNull
    public static final <T> TimedValue<T> measureTimedValue(@NotNull final TimeSource $this$measureTimedValue, @NotNull final Function0<? extends T> block) {
        Intrinsics.checkNotNullParameter($this$measureTimedValue, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        final int $i$f$measureTimedValue = 0;
        final TimeMark mark = $this$measureTimedValue.markNow();
        final Object result = block.invoke();
        return new TimedValue<T>(result, mark.elapsedNow-UwyO8pc(), null);
    }
    
    @SinceKotlin(version = "1.9")
    @WasExperimental(markerClass = { ExperimentalTime.class })
    @NotNull
    public static final <T> TimedValue<T> measureTimedValue(@NotNull final TimeSource.Monotonic $this$measureTimedValue, @NotNull final Function0<? extends T> block) {
        Intrinsics.checkNotNullParameter($this$measureTimedValue, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        final int $i$f$measureTimedValue = 0;
        final long mark = $this$measureTimedValue.markNow-z9LOYto();
        final Object result = block.invoke();
        return new TimedValue<T>(result, TimeSource.Monotonic.ValueTimeMark.elapsedNow-UwyO8pc(mark), null);
    }
}
