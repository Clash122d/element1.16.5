// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.time;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 2, xi = 48, d1 = { "\u0000 \n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0002\u0010\t\u001a'\u0010\n\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a'\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u000e\u001a%\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\fH\u0000¢\u0006\u0002\u0010\u0014\u001a%\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\fH\u0002¢\u0006\u0002\u0010\u0014\u001a%\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\fH\u0000¢\u0006\u0002\u0010\u0014\u001a\r\u0010\u001b\u001a\u00020\u001c*\u00020\u0001H\u0080\b¨\u0006\u001d" }, d2 = { "checkInfiniteSumDefined", "", "value", "duration", "Lxyz/jpenilla/announcerplus/lib/kotlin/time/Duration;", "durationInUnit", "checkInfiniteSumDefined-PjuGub4", "(JJJ)J", "infinityOfSign", "(J)J", "saturatingAdd", "unit", "Lxyz/jpenilla/announcerplus/lib/kotlin/time/DurationUnit;", "saturatingAdd-NuflL3o", "(JLkotlin/time/DurationUnit;J)J", "saturatingAddInHalves", "saturatingAddInHalves-NuflL3o", "saturatingDiff", "valueNs", "origin", "(JJLkotlin/time/DurationUnit;)J", "saturatingFiniteDiff", "value1", "value2", "saturatingOriginsDiff", "origin1", "origin2", "isSaturated", "", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" })
@SourceDebugExtension({ "SMAP\nlongSaturatedMath.kt\nKotlin\n*S Kotlin\n*F\n+ 1 longSaturatedMath.kt\nkotlin/time/LongSaturatedMathKt\n*L\n1#1,81:1\n80#1:82\n80#1:83\n80#1:84\n80#1:85\n80#1:86\n80#1:87\n*S KotlinDebug\n*F\n+ 1 longSaturatedMath.kt\nkotlin/time/LongSaturatedMathKt\n*L\n14#1:82\n17#1:83\n36#1:84\n46#1:85\n53#1:86\n57#1:87\n*E\n" })
public final class LongSaturatedMathKt
{
    public static final long saturatingAdd-NuflL3o(final long value, @NotNull final DurationUnit unit, final long duration) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        final long durationInUnit = Duration.toLong-impl(duration, unit);
        long $this$isSaturated$iv = value;
        int $i$f$isSaturated = 0;
        if (($this$isSaturated$iv - 1L | 0x1L) == Long.MAX_VALUE) {
            return checkInfiniteSumDefined-PjuGub4(value, duration, durationInUnit);
        }
        $this$isSaturated$iv = durationInUnit;
        $i$f$isSaturated = 0;
        if (($this$isSaturated$iv - 1L | 0x1L) == Long.MAX_VALUE) {
            return saturatingAddInHalves-NuflL3o(value, unit, duration);
        }
        final long result = value + durationInUnit;
        if (((value ^ result) & (durationInUnit ^ result)) < 0L) {
            return (value < 0L) ? Long.MIN_VALUE : Long.MAX_VALUE;
        }
        return result;
    }
    
    private static final long checkInfiniteSumDefined-PjuGub4(final long value, final long duration, final long durationInUnit) {
        if (Duration.isInfinite-impl(duration) && (value ^ durationInUnit) < 0L) {
            throw new IllegalArgumentException("Summing infinities of different signs");
        }
        return value;
    }
    
    private static final long saturatingAddInHalves-NuflL3o(final long value, final DurationUnit unit, final long duration) {
        final long half = Duration.div-UwyO8pc(duration, 2);
        final long $this$isSaturated$iv;
        final long halfInUnit = $this$isSaturated$iv = Duration.toLong-impl(half, unit);
        final int $i$f$isSaturated = 0;
        if (($this$isSaturated$iv - 1L | 0x1L) == Long.MAX_VALUE) {
            return halfInUnit;
        }
        return saturatingAdd-NuflL3o(saturatingAdd-NuflL3o(value, unit, half), unit, Duration.minus-LRDsOJo(duration, half));
    }
    
    private static final long infinityOfSign(final long value) {
        return (value < 0L) ? Duration.Companion.getNEG_INFINITE-UwyO8pc$kotlin_stdlib() : Duration.Companion.getINFINITE-UwyO8pc();
    }
    
    public static final long saturatingDiff(final long valueNs, final long origin, @NotNull final DurationUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        final long $this$isSaturated$iv = origin;
        final int $i$f$isSaturated = 0;
        if (($this$isSaturated$iv - 1L | 0x1L) == Long.MAX_VALUE) {
            return Duration.unaryMinus-UwyO8pc(infinityOfSign(origin));
        }
        return saturatingFiniteDiff(valueNs, origin, unit);
    }
    
    public static final long saturatingOriginsDiff(final long origin1, final long origin2, @NotNull final DurationUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        long $this$isSaturated$iv = origin2;
        int $i$f$isSaturated = 0;
        if (($this$isSaturated$iv - 1L | 0x1L) == Long.MAX_VALUE) {
            if (origin1 == origin2) {
                return Duration.Companion.getZERO-UwyO8pc();
            }
            return Duration.unaryMinus-UwyO8pc(infinityOfSign(origin2));
        }
        else {
            $this$isSaturated$iv = origin1;
            $i$f$isSaturated = 0;
            if (($this$isSaturated$iv - 1L | 0x1L) == Long.MAX_VALUE) {
                return infinityOfSign(origin1);
            }
            return saturatingFiniteDiff(origin1, origin2, unit);
        }
    }
    
    private static final long saturatingFiniteDiff(final long value1, final long value2, final DurationUnit unit) {
        final long result = value1 - value2;
        if (((result ^ value1) & ~(result ^ value2)) >= 0L) {
            return DurationKt.toDuration(result, unit);
        }
        if (unit.compareTo((DurationUnit)DurationUnit.MILLISECONDS) < 0) {
            final long unitsInMilli = DurationUnitKt__DurationUnitJvmKt.convertDurationUnit(1L, DurationUnit.MILLISECONDS, unit);
            final long resultMs = value1 / unitsInMilli - value2 / unitsInMilli;
            final long resultUnit = value1 % unitsInMilli - value2 % unitsInMilli;
            final Duration.Companion companion = Duration.Companion;
            return Duration.plus-LRDsOJo(DurationKt.toDuration(resultMs, DurationUnit.MILLISECONDS), DurationKt.toDuration(resultUnit, unit));
        }
        return Duration.unaryMinus-UwyO8pc(infinityOfSign(result));
    }
    
    public static final boolean isSaturated(final long $this$isSaturated) {
        final int $i$f$isSaturated = 0;
        return ($this$isSaturated - 1L | 0x1L) == Long.MAX_VALUE;
    }
}
