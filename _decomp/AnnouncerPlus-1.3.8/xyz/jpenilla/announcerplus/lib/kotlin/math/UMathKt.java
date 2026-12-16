// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.math;

import xyz.jpenilla.announcerplus.lib.kotlin.internal.InlineOnly;
import xyz.jpenilla.announcerplus.lib.kotlin.ExperimentalUnsignedTypes;
import xyz.jpenilla.announcerplus.lib.kotlin.WasExperimental;
import xyz.jpenilla.announcerplus.lib.kotlin.SinceKotlin;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 2, xi = 48, d1 = { "\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a \u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b\u0004\u0010\u0005\u001a \u0010\u0000\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0006H\u0087\b¢\u0006\u0004\b\u0007\u0010\b\u001a \u0010\t\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b\n\u0010\u0005\u001a \u0010\t\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0006H\u0087\b¢\u0006\u0004\b\u000b\u0010\b¨\u0006\f" }, d2 = { "max", "Lxyz/jpenilla/announcerplus/lib/kotlin/UInt;", "a", "b", "max-J1ME1BU", "(II)I", "Lxyz/jpenilla/announcerplus/lib/kotlin/ULong;", "max-eb3DHEI", "(JJ)J", "min", "min-J1ME1BU", "min-eb3DHEI", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" })
public final class UMathKt
{
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalUnsignedTypes.class })
    @InlineOnly
    private static final int min-J1ME1BU(final int a, final int b) {
        return UComparisonsKt___UComparisonsKt.minOf-J1ME1BU(a, b);
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalUnsignedTypes.class })
    @InlineOnly
    private static final long min-eb3DHEI(final long a, final long b) {
        return UComparisonsKt___UComparisonsKt.minOf-eb3DHEI(a, b);
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalUnsignedTypes.class })
    @InlineOnly
    private static final int max-J1ME1BU(final int a, final int b) {
        return UComparisonsKt___UComparisonsKt.maxOf-J1ME1BU(a, b);
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalUnsignedTypes.class })
    @InlineOnly
    private static final long max-eb3DHEI(final long a, final long b) {
        return UComparisonsKt___UComparisonsKt.maxOf-eb3DHEI(a, b);
    }
}
