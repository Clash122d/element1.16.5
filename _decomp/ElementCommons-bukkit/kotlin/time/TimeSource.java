// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.time;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.JvmInline;
import org.jetbrains.annotations.NotNull;
import kotlin.WasExperimental;
import kotlin.SinceKotlin;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u0000 \u00062\u00020\u0001:\u0003\u0004\u0005\u0006J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0007" }, d2 = { "Lkotlin/time/TimeSource;", "", "markNow", "Lkotlin/time/TimeMark;", "WithComparableMarks", "Monotonic", "Companion", "kotlin-stdlib" })
@SinceKotlin(version = "1.9")
@WasExperimental(markerClass = { ExperimentalTime.class })
public interface TimeSource
{
    @NotNull
    public static final Companion Companion = TimeSource.Companion.$$INSTANCE;
    
    @NotNull
    TimeMark markNow();
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0001\nB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0004\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016¨\u0006\u000b" }, d2 = { "Lkotlin/time/TimeSource$Monotonic;", "Lkotlin/time/TimeSource$WithComparableMarks;", "<init>", "()V", "markNow", "Lkotlin/time/TimeSource$Monotonic$ValueTimeMark;", "markNow-z9LOYto", "()J", "toString", "", "ValueTimeMark", "kotlin-stdlib" })
    public static final class Monotonic implements WithComparableMarks
    {
        @NotNull
        public static final Monotonic INSTANCE;
        
        private Monotonic() {
        }
        
        public long markNow-z9LOYto() {
            return MonotonicTimeSource.INSTANCE.markNow-z9LOYto();
        }
        
        @NotNull
        @Override
        public String toString() {
            return MonotonicTimeSource.INSTANCE.toString();
        }
        
        static {
            INSTANCE = new Monotonic();
        }
        
        @JvmInline
        @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087@\u0018\u00002\u00020\u0001B\u0015\b\u0000\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u0006J\u0018\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\tH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u000f\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\tH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0014J\u0018\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0001H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u001a\u0010\u000eJ\u0018\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020\u00122\b\u0010\u0017\u001a\u0004\u0018\u00010 H\u00d6\u0003J\t\u0010!\u001a\u00020\u001cH\u00d6\u0001J\t\u0010\"\u001a\u00020#H\u00d6\u0001R\u0014\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004X\u0080\u0004¢\u0006\u0004\n\u0002\u0010\u0007\u0088\u0001\u0002\u0092\u0001\u00060\u0003j\u0002`\u0004¨\u0006$" }, d2 = { "Lkotlin/time/TimeSource$Monotonic$ValueTimeMark;", "Lkotlin/time/ComparableTimeMark;", "reading", "", "Lkotlin/time/ValueTimeMarkReading;", "constructor-impl", "(J)J", "J", "elapsedNow", "Lkotlin/time/Duration;", "elapsedNow-UwyO8pc", "plus", "duration", "plus-LRDsOJo", "(JJ)J", "minus", "minus-LRDsOJo", "hasPassedNow", "", "hasPassedNow-impl", "(J)Z", "hasNotPassedNow", "hasNotPassedNow-impl", "other", "minus-UwyO8pc", "(JLkotlin/time/ComparableTimeMark;)J", "minus-6eNON_k", "compareTo", "", "compareTo-6eNON_k", "(JJ)I", "equals", "", "hashCode", "toString", "", "kotlin-stdlib" })
        @SinceKotlin(version = "1.9")
        @WasExperimental(markerClass = { ExperimentalTime.class })
        public static final class ValueTimeMark implements ComparableTimeMark
        {
            private final long reading = reading;
            
            public static long elapsedNow-UwyO8pc(final long arg0) {
                return MonotonicTimeSource.INSTANCE.elapsedFrom-6eNON_k(arg0);
            }
            
            @Override
            public long elapsedNow-UwyO8pc() {
                return elapsedNow-UwyO8pc(this.reading);
            }
            
            public static long plus-LRDsOJo(final long arg0, final long duration) {
                return MonotonicTimeSource.INSTANCE.adjustReading-6QKq23U(arg0, duration);
            }
            
            public long plus-LRDsOJo(final long duration) {
                return plus-LRDsOJo(this.reading, duration);
            }
            
            public static long minus-LRDsOJo(final long arg0, final long duration) {
                return MonotonicTimeSource.INSTANCE.adjustReading-6QKq23U(arg0, Duration.unaryMinus-UwyO8pc(duration));
            }
            
            public long minus-LRDsOJo(final long duration) {
                return minus-LRDsOJo(this.reading, duration);
            }
            
            public static boolean hasPassedNow-impl(final long arg0) {
                return !Duration.isNegative-impl(elapsedNow-UwyO8pc(arg0));
            }
            
            @Override
            public boolean hasPassedNow() {
                return hasPassedNow-impl(this.reading);
            }
            
            public static boolean hasNotPassedNow-impl(final long arg0) {
                return Duration.isNegative-impl(elapsedNow-UwyO8pc(arg0));
            }
            
            @Override
            public boolean hasNotPassedNow() {
                return hasNotPassedNow-impl(this.reading);
            }
            
            public static long minus-UwyO8pc(final long arg0, @NotNull final ComparableTimeMark other) {
                Intrinsics.checkNotNullParameter(other, "other");
                if (!(other instanceof ValueTimeMark)) {
                    throw new IllegalArgumentException("Subtracting or comparing time marks from different time sources is not possible: " + (Object)toString-impl(arg0) + " and " + other);
                }
                return minus-6eNON_k(arg0, ((ValueTimeMark)other).unbox-impl());
            }
            
            @Override
            public long minus-UwyO8pc(@NotNull final ComparableTimeMark other) {
                Intrinsics.checkNotNullParameter(other, "other");
                return minus-UwyO8pc(this.reading, other);
            }
            
            public static final long minus-6eNON_k(final long arg0, final long other) {
                return MonotonicTimeSource.INSTANCE.differenceBetween-fRLX17w(arg0, other);
            }
            
            public static final int compareTo-6eNON_k(final long arg0, final long other) {
                return Duration.compareTo-LRDsOJo(minus-6eNON_k(arg0, other), Duration.Companion.getZERO-UwyO8pc());
            }
            
            public static String toString-impl(final long arg0) {
                return "ValueTimeMark(reading=" + arg0 + ')';
            }
            
            @Override
            public String toString() {
                return toString-impl(this.reading);
            }
            
            public static int hashCode-impl(final long arg0) {
                return Long.hashCode(arg0);
            }
            
            @Override
            public int hashCode() {
                return hashCode-impl(this.reading);
            }
            
            public static boolean equals-impl(final long arg0, final Object other) {
                return other instanceof ValueTimeMark && arg0 == ((ValueTimeMark)other).unbox-impl();
            }
            
            @Override
            public boolean equals(final Object other) {
                return equals-impl(this.reading, other);
            }
            
            public static int compareTo-impl(final long arg0, @NotNull final ComparableTimeMark other) {
                Intrinsics.checkNotNullParameter(other, "other");
                return box-impl(arg0).compareTo(other);
            }
            
            @Override
            public int compareTo(@NotNull final ComparableTimeMark other) {
                return DefaultImpls.compareTo(this, other);
            }
            
            public static long constructor-impl(final long reading) {
                return reading;
            }
            
            public static final /* synthetic */ ValueTimeMark box-impl(final long v) {
                return new ValueTimeMark(v);
            }
            
            public final /* synthetic */ long unbox-impl() {
                return this.reading;
            }
            
            public static final boolean equals-impl0(final long p1, final long p2) {
                return p1 == p2;
            }
        }
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004" }, d2 = { "Lkotlin/time/TimeSource$Companion;", "", "<init>", "()V", "kotlin-stdlib" })
    public static final class Companion
    {
        static final /* synthetic */ Companion $$INSTANCE;
        
        private Companion() {
        }
        
        static {
            $$INSTANCE = new Companion();
        }
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004" }, d2 = { "Lkotlin/time/TimeSource$WithComparableMarks;", "Lkotlin/time/TimeSource;", "markNow", "Lkotlin/time/ComparableTimeMark;", "kotlin-stdlib" })
    @SinceKotlin(version = "1.9")
    @WasExperimental(markerClass = { ExperimentalTime.class })
    public interface WithComparableMarks extends TimeSource
    {
        @NotNull
        ComparableTimeMark markNow();
    }
}
