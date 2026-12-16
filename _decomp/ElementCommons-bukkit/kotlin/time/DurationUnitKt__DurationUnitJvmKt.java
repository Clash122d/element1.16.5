// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.time;

import kotlin.NoWhenBranchMatchedException;
import kotlin.WasExperimental;
import kotlin.SinceKotlin;
import kotlin.jvm.internal.Intrinsics;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 5, xi = 49, d1 = { "\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0007\u001a\f\u0010\u0003\u001a\u00020\u0002*\u00020\u0001H\u0007\u001a \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0001\u001a \u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0001\u001a \u0010\u0004\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0001¨\u0006\u000b" }, d2 = { "toTimeUnit", "Ljava/util/concurrent/TimeUnit;", "Lkotlin/time/DurationUnit;", "toDurationUnit", "convertDurationUnit", "", "value", "sourceUnit", "targetUnit", "convertDurationUnitOverflow", "", "kotlin-stdlib" }, xs = "kotlin/time/DurationUnitKt")
class DurationUnitKt__DurationUnitJvmKt
{
    @SinceKotlin(version = "1.8")
    @WasExperimental(markerClass = { ExperimentalTime.class })
    @NotNull
    public static final TimeUnit toTimeUnit(@NotNull final DurationUnit $this$toTimeUnit) {
        Intrinsics.checkNotNullParameter($this$toTimeUnit, "<this>");
        return $this$toTimeUnit.getTimeUnit$kotlin_stdlib();
    }
    
    @SinceKotlin(version = "1.8")
    @WasExperimental(markerClass = { ExperimentalTime.class })
    @NotNull
    public static final DurationUnit toDurationUnit(@NotNull final TimeUnit $this$toDurationUnit) {
        Intrinsics.checkNotNullParameter($this$toDurationUnit, "<this>");
        return switch (WhenMappings.$EnumSwitchMapping$0[$this$toDurationUnit.ordinal()]) {
            case 1 -> DurationUnit.NANOSECONDS;
            case 2 -> DurationUnit.MICROSECONDS;
            case 3 -> DurationUnit.MILLISECONDS;
            case 4 -> DurationUnit.SECONDS;
            case 5 -> DurationUnit.MINUTES;
            case 6 -> DurationUnit.HOURS;
            case 7 -> DurationUnit.DAYS;
            default -> throw new NoWhenBranchMatchedException();
        };
    }
    
    @SinceKotlin(version = "1.3")
    public static final double convertDurationUnit(final double value, @NotNull final DurationUnit sourceUnit, @NotNull final DurationUnit targetUnit) {
        Intrinsics.checkNotNullParameter(sourceUnit, "sourceUnit");
        Intrinsics.checkNotNullParameter(targetUnit, "targetUnit");
        final long sourceInTargets = targetUnit.getTimeUnit$kotlin_stdlib().convert(1L, sourceUnit.getTimeUnit$kotlin_stdlib());
        if (sourceInTargets > 0L) {
            return value * sourceInTargets;
        }
        final long otherInThis = sourceUnit.getTimeUnit$kotlin_stdlib().convert(1L, targetUnit.getTimeUnit$kotlin_stdlib());
        return value / otherInThis;
    }
    
    @SinceKotlin(version = "1.5")
    public static final long convertDurationUnitOverflow(final long value, @NotNull final DurationUnit sourceUnit, @NotNull final DurationUnit targetUnit) {
        Intrinsics.checkNotNullParameter(sourceUnit, "sourceUnit");
        Intrinsics.checkNotNullParameter(targetUnit, "targetUnit");
        return targetUnit.getTimeUnit$kotlin_stdlib().convert(value, sourceUnit.getTimeUnit$kotlin_stdlib());
    }
    
    @SinceKotlin(version = "1.5")
    public static final long convertDurationUnit(final long value, @NotNull final DurationUnit sourceUnit, @NotNull final DurationUnit targetUnit) {
        Intrinsics.checkNotNullParameter(sourceUnit, "sourceUnit");
        Intrinsics.checkNotNullParameter(targetUnit, "targetUnit");
        return targetUnit.getTimeUnit$kotlin_stdlib().convert(value, sourceUnit.getTimeUnit$kotlin_stdlib());
    }
    
    public DurationUnitKt__DurationUnitJvmKt() {
    }
}
