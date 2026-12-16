// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.random;

import kotlin.ranges.LongRange;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import kotlin.SinceKotlin;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 2, xi = 48, d1 = { "\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0004H\u0007\u001a\u0014\u0010\u0005\u001a\u00020\u0003*\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0007H\u0007\u001a\u0014\u0010\b\u001a\u00020\u0004*\u00020\u00012\u0006\u0010\u0006\u001a\u00020\tH\u0007\u001a\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0003H\u0000\u001a\u0014\u0010\f\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003H\u0000\u001a\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0003H\u0000\u001a\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004H\u0000\u001a\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0012H\u0000\u001a\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0015H\u0000¨\u0006\u0016" }, d2 = { "Random", "Lkotlin/random/Random;", "seed", "", "", "nextInt", "range", "Lkotlin/ranges/IntRange;", "nextLong", "Lkotlin/ranges/LongRange;", "fastLog2", "value", "takeUpperBits", "bitCount", "checkRangeBounds", "", "from", "until", "", "boundsErrorMessage", "", "", "kotlin-stdlib" })
@SourceDebugExtension({ "SMAP\nRandom.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Random.kt\nkotlin/random/RandomKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,383:1\n1#2:384\n*E\n" })
public final class RandomKt
{
    @SinceKotlin(version = "1.3")
    @NotNull
    public static final Random Random(final int seed) {
        return new XorWowRandom(seed, seed >> 31);
    }
    
    @SinceKotlin(version = "1.3")
    @NotNull
    public static final Random Random(final long seed) {
        return new XorWowRandom((int)seed, (int)(seed >> 32));
    }
    
    @SinceKotlin(version = "1.3")
    public static final int nextInt(@NotNull final Random $this$nextInt, @NotNull final IntRange range) {
        Intrinsics.checkNotNullParameter($this$nextInt, "<this>");
        Intrinsics.checkNotNullParameter(range, "range");
        if (range.isEmpty()) {
            throw new IllegalArgumentException("Cannot get random in empty range: " + range);
        }
        return (range.getLast() < Integer.MAX_VALUE) ? $this$nextInt.nextInt(range.getFirst(), range.getLast() + 1) : ((range.getFirst() > Integer.MIN_VALUE) ? ($this$nextInt.nextInt(range.getFirst() - 1, range.getLast()) + 1) : $this$nextInt.nextInt());
    }
    
    @SinceKotlin(version = "1.3")
    public static final long nextLong(@NotNull final Random $this$nextLong, @NotNull final LongRange range) {
        Intrinsics.checkNotNullParameter($this$nextLong, "<this>");
        Intrinsics.checkNotNullParameter(range, "range");
        if (range.isEmpty()) {
            throw new IllegalArgumentException("Cannot get random in empty range: " + range);
        }
        return (range.getLast() < Long.MAX_VALUE) ? $this$nextLong.nextLong(range.getFirst(), range.getLast() + 1L) : ((range.getFirst() > Long.MIN_VALUE) ? ($this$nextLong.nextLong(range.getFirst() - 1L, range.getLast()) + 1L) : $this$nextLong.nextLong());
    }
    
    public static final int fastLog2(final int value) {
        return 31 - Integer.numberOfLeadingZeros(value);
    }
    
    public static final int takeUpperBits(final int $this$takeUpperBits, final int bitCount) {
        return $this$takeUpperBits >>> 32 - bitCount & -bitCount >> 31;
    }
    
    public static final void checkRangeBounds(final int from, final int until) {
        if (until <= from) {
            final int n = 0;
            throw new IllegalArgumentException(boundsErrorMessage(from, until).toString());
        }
    }
    
    public static final void checkRangeBounds(final long from, final long until) {
        if (until <= from) {
            final int n = 0;
            throw new IllegalArgumentException(boundsErrorMessage(from, until).toString());
        }
    }
    
    public static final void checkRangeBounds(final double from, final double until) {
        if (until <= from) {
            final int n = 0;
            throw new IllegalArgumentException(boundsErrorMessage(from, until).toString());
        }
    }
    
    @NotNull
    public static final String boundsErrorMessage(@NotNull final Object from, @NotNull final Object until) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(until, "until");
        return "Random range is empty: [" + from + ", " + until + ").";
    }
}
