// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin;

import xyz.jpenilla.announcerplus.lib.kotlin.internal.InlineOnly;

@Metadata(mv = { 1, 9, 0 }, k = 2, xi = 48, d1 = { "\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\n\n\u0002\b\u0002\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0087\b¢\u0006\u0002\u0010\u0003\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u0004H\u0087\b¢\u0006\u0002\u0010\u0005\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u0006H\u0087\b¢\u0006\u0002\u0010\u0007\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\bH\u0087\b¢\u0006\u0002\u0010\t\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\nH\u0087\b¢\u0006\u0002\u0010\u000b\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\fH\u0087\b¢\u0006\u0002\u0010\r¨\u0006\u000e" }, d2 = { "toULong", "Lxyz/jpenilla/announcerplus/lib/kotlin/ULong;", "", "(B)J", "", "(D)J", "", "(F)J", "", "(I)J", "", "(J)J", "", "(S)J", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" })
public final class ULongKt
{
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalUnsignedTypes.class })
    @InlineOnly
    private static final long toULong(final byte $this$toULong) {
        return ULong.constructor-impl($this$toULong);
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalUnsignedTypes.class })
    @InlineOnly
    private static final long toULong(final short $this$toULong) {
        return ULong.constructor-impl($this$toULong);
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalUnsignedTypes.class })
    @InlineOnly
    private static final long toULong(final int $this$toULong) {
        return ULong.constructor-impl($this$toULong);
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalUnsignedTypes.class })
    @InlineOnly
    private static final long toULong(final long $this$toULong) {
        return ULong.constructor-impl($this$toULong);
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalUnsignedTypes.class })
    @InlineOnly
    private static final long toULong(final float $this$toULong) {
        return UnsignedKt.doubleToULong($this$toULong);
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalUnsignedTypes.class })
    @InlineOnly
    private static final long toULong(final double $this$toULong) {
        return UnsignedKt.doubleToULong($this$toULong);
    }
}
