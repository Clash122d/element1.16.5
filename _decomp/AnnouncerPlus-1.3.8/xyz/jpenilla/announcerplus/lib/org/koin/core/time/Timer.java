// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.koin.core.time;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.time.Duration;
import xyz.jpenilla.announcerplus.lib.kotlin.time.DurationKt;
import xyz.jpenilla.announcerplus.lib.kotlin.time.DurationUnit;
import xyz.jpenilla.announcerplus.lib.org.koin.mp.KoinPlatformTimeTools;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\rJ\u0006\u0010\u000f\u001a\u00020\rJ\u0006\u0010\u0010\u001a\u00020\u0011R&\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@BX\u0086\u000e\u00f8\u0001\u0000\u00f8\u0001\u0001¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0019\u0010\t\u001a\u00020\u0004\u00f8\u0001\u0000\u00f8\u0001\u0001¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007R\u0016\u0010\u000b\u001a\u00020\u0004X\u0082\u000e\u00f8\u0001\u0000\u00f8\u0001\u0001¢\u0006\u0004\n\u0002\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0013" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/org/koin/core/time/Timer;", "", "()V", "<set-?>", "Lxyz/jpenilla/announcerplus/lib/kotlin/time/Duration;", "end", "getEnd-UwyO8pc", "()J", "J", "start", "getStart-UwyO8pc", "time", "getTimeInMillis", "", "getTimeInNanos", "getTimeInSeconds", "stop", "", "Companion", "koin-core" })
public final class Timer
{
    @NotNull
    public static final Companion Companion;
    private final long start;
    private long end;
    private long time;
    public static final double NANO_TO_MILLI = 1000000.0;
    
    public Timer() {
        this.start = DurationKt.toDuration(KoinPlatformTimeTools.INSTANCE.getTimeInNanoSeconds(), DurationUnit.NANOSECONDS);
        this.end = Duration.Companion.getZERO-UwyO8pc();
        this.time = Duration.Companion.getZERO-UwyO8pc();
    }
    
    public final long getStart-UwyO8pc() {
        return this.start;
    }
    
    public final long getEnd-UwyO8pc() {
        return this.end;
    }
    
    public final void stop() {
        if (Duration.equals-impl0(this.end, Duration.Companion.getZERO-UwyO8pc())) {
            this.end = DurationKt.toDuration(KoinPlatformTimeTools.INSTANCE.getTimeInNanoSeconds(), DurationUnit.NANOSECONDS);
            this.time = Duration.minus-LRDsOJo(this.end, this.start);
        }
    }
    
    public final double getTimeInSeconds() {
        return Duration.toDouble-impl(this.time, DurationUnit.SECONDS);
    }
    
    public final double getTimeInMillis() {
        return Duration.toDouble-impl(this.time, DurationUnit.MILLISECONDS);
    }
    
    public final double getTimeInNanos() {
        return Duration.toDouble-impl(this.time, DurationUnit.NANOSECONDS);
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/org/koin/core/time/Timer$Companion;", "", "()V", "NANO_TO_MILLI", "", "start", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/time/Timer;", "koin-core" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final Timer start() {
            return new Timer();
        }
    }
}
