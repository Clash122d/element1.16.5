// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.time;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.WasExperimental;
import xyz.jpenilla.announcerplus.lib.kotlin.SinceKotlin;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bg\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002J\u0011\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0000H\u0096\u0002J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\bH¦\u0002J\b\u0010\t\u001a\u00020\u0004H&J\u001b\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0000H¦\u0002\u00f8\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\n\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000bH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000bH¦\u0002¢\u0006\u0004\b\u0012\u0010\u0010\u0082\u0002\u0004\n\u0002\b!¨\u0006\u0013" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/time/ComparableTimeMark;", "Lxyz/jpenilla/announcerplus/lib/kotlin/time/TimeMark;", "", "compareTo", "", "other", "equals", "", "", "hashCode", "minus", "Lxyz/jpenilla/announcerplus/lib/kotlin/time/Duration;", "minus-UwyO8pc", "(Lkotlin/time/ComparableTimeMark;)J", "duration", "minus-LRDsOJo", "(J)Lkotlin/time/ComparableTimeMark;", "plus", "plus-LRDsOJo", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" })
@SinceKotlin(version = "1.9")
@WasExperimental(markerClass = { ExperimentalTime.class })
public interface ComparableTimeMark extends TimeMark, Comparable<ComparableTimeMark>
{
    @NotNull
    ComparableTimeMark plus-LRDsOJo(final long p0);
    
    @NotNull
    ComparableTimeMark minus-LRDsOJo(final long p0);
    
    long minus-UwyO8pc(@NotNull final ComparableTimeMark p0);
    
    int compareTo(@NotNull final ComparableTimeMark p0);
    
    boolean equals(@Nullable final Object p0);
    
    int hashCode();
    
    @Metadata(mv = { 1, 9, 0 }, k = 3, xi = 48)
    public static final class DefaultImpls
    {
        @NotNull
        public static ComparableTimeMark minus-LRDsOJo(@NotNull final ComparableTimeMark $this, final long duration) {
            return $this.plus-LRDsOJo(Duration.unaryMinus-UwyO8pc(duration));
        }
        
        public static int compareTo(@NotNull final ComparableTimeMark $this, @NotNull final ComparableTimeMark other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return Duration.compareTo-LRDsOJo($this.minus-UwyO8pc(other), Duration.Companion.getZERO-UwyO8pc());
        }
        
        public static boolean hasPassedNow(@NotNull final ComparableTimeMark $this) {
            return TimeMark.DefaultImpls.hasPassedNow($this);
        }
        
        public static boolean hasNotPassedNow(@NotNull final ComparableTimeMark $this) {
            return TimeMark.DefaultImpls.hasNotPassedNow($this);
        }
    }
}
