// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.time;

import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.WasExperimental;
import kotlin.SinceKotlin;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0005H\u0014J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0086\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f" }, d2 = { "Lkotlin/time/TestTimeSource;", "Lkotlin/time/AbstractLongTimeSource;", "<init>", "()V", "reading", "", "read", "plusAssign", "", "duration", "Lkotlin/time/Duration;", "plusAssign-LRDsOJo", "(J)V", "overflow", "overflow-LRDsOJo", "kotlin-stdlib" })
@SinceKotlin(version = "1.9")
@WasExperimental(markerClass = { ExperimentalTime.class })
@SourceDebugExtension({ "SMAP\nTimeSources.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimeSources.kt\nkotlin/time/TestTimeSource\n+ 2 longSaturatedMath.kt\nkotlin/time/LongSaturatedMathKt\n*L\n1#1,202:1\n80#2:203\n80#2:204\n*S KotlinDebug\n*F\n+ 1 TimeSources.kt\nkotlin/time/TestTimeSource\n*L\n176#1:203\n183#1:204\n*E\n" })
public final class TestTimeSource extends AbstractLongTimeSource
{
    private long reading;
    
    public TestTimeSource() {
        super(DurationUnit.NANOSECONDS);
        this.markNow();
    }
    
    @Override
    protected long read() {
        return this.reading;
    }
    
    public final void plusAssign-LRDsOJo(final long duration) {
        final long $this$isSaturated$iv;
        final long longDelta = $this$isSaturated$iv = Duration.toLong-impl(duration, this.getUnit());
        final int $i$f$isSaturated = 0;
        if (($this$isSaturated$iv - 1L | 0x1L) != Long.MAX_VALUE) {
            final long newReading = this.reading + longDelta;
            if ((this.reading ^ longDelta) >= 0L && (this.reading ^ newReading) < 0L) {
                this.overflow-LRDsOJo(duration);
            }
            this.reading = newReading;
        }
        else {
            final long half = Duration.div-UwyO8pc(duration, 2);
            final long $this$isSaturated$iv2 = Duration.toLong-impl(half, this.getUnit());
            final int $i$f$isSaturated2 = 0;
            if (($this$isSaturated$iv2 - 1L | 0x1L) != Long.MAX_VALUE) {
                final long readingBefore = this.reading;
                try {
                    this.plusAssign-LRDsOJo(half);
                    this.plusAssign-LRDsOJo(Duration.minus-LRDsOJo(duration, half));
                    return;
                }
                catch (final IllegalStateException e) {
                    this.reading = readingBefore;
                    throw e;
                }
            }
            this.overflow-LRDsOJo(duration);
        }
    }
    
    private final void overflow-LRDsOJo(final long duration) {
        throw new IllegalStateException("TestTimeSource will overflow if its reading " + this.reading + DurationUnitKt__DurationUnitKt.shortName(this.getUnit()) + " is advanced by " + (Object)Duration.toString-impl(duration) + '.');
    }
}
