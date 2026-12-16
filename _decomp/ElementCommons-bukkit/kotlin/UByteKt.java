// 
// Decompiled by Procyon v0.6.0
// 

package kotlin;

import kotlin.internal.InlineOnly;

@Metadata(mv = { 2, 1, 0 }, k = 2, xi = 48, d1 = { "\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\n\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0087\b¢\u0006\u0002\u0010\u0003\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u0004H\u0087\b¢\u0006\u0002\u0010\u0005\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u0006H\u0087\b¢\u0006\u0002\u0010\u0007\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\bH\u0087\b¢\u0006\u0002\u0010\t¨\u0006\n" }, d2 = { "toUByte", "Lkotlin/UByte;", "", "(B)B", "", "(S)B", "", "(I)B", "", "(J)B", "kotlin-stdlib" })
public final class UByteKt
{
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalUnsignedTypes.class })
    @InlineOnly
    private static final byte toUByte(final byte $this$toUByte) {
        return UByte.constructor-impl($this$toUByte);
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalUnsignedTypes.class })
    @InlineOnly
    private static final byte toUByte(final short $this$toUByte) {
        return UByte.constructor-impl((byte)$this$toUByte);
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalUnsignedTypes.class })
    @InlineOnly
    private static final byte toUByte(final int $this$toUByte) {
        return UByte.constructor-impl((byte)$this$toUByte);
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalUnsignedTypes.class })
    @InlineOnly
    private static final byte toUByte(final long $this$toUByte) {
        return UByte.constructor-impl((byte)$this$toUByte);
    }
}
