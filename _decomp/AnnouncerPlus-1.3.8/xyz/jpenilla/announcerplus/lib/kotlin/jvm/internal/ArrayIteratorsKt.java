// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.collections.BooleanIterator;
import xyz.jpenilla.announcerplus.lib.kotlin.collections.DoubleIterator;
import xyz.jpenilla.announcerplus.lib.kotlin.collections.FloatIterator;
import xyz.jpenilla.announcerplus.lib.kotlin.collections.LongIterator;
import xyz.jpenilla.announcerplus.lib.kotlin.collections.IntIterator;
import xyz.jpenilla.announcerplus.lib.kotlin.collections.ShortIterator;
import xyz.jpenilla.announcerplus.lib.kotlin.collections.CharIterator;
import xyz.jpenilla.announcerplus.lib.kotlin.collections.ByteIterator;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 2, xi = 48, d1 = { "\u0000F\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0019\n\u0002\u0018\u0002\n\u0002\u0010\u0013\n\u0002\u0018\u0002\n\u0002\u0010\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0002\u0018\u0002\n\u0002\u0010\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0017\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u000e\u0010\u0000\u001a\u00020\u00042\u0006\u0010\u0002\u001a\u00020\u0005\u001a\u000e\u0010\u0000\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0007\u001a\u000e\u0010\u0000\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\t\u001a\u000e\u0010\u0000\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u000b\u001a\u000e\u0010\u0000\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\r\u001a\u000e\u0010\u0000\u001a\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u000f\u001a\u000e\u0010\u0000\u001a\u00020\u00102\u0006\u0010\u0002\u001a\u00020\u0011¨\u0006\u0012" }, d2 = { "iterator", "Lxyz/jpenilla/announcerplus/lib/kotlin/collections/BooleanIterator;", "array", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/collections/ByteIterator;", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/collections/CharIterator;", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/collections/DoubleIterator;", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/collections/FloatIterator;", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/collections/IntIterator;", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/collections/LongIterator;", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/collections/ShortIterator;", "", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" })
public final class ArrayIteratorsKt
{
    @NotNull
    public static final ByteIterator iterator(@NotNull final byte[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        return new ArrayByteIterator(array);
    }
    
    @NotNull
    public static final CharIterator iterator(@NotNull final char[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        return new ArrayCharIterator(array);
    }
    
    @NotNull
    public static final ShortIterator iterator(@NotNull final short[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        return new ArrayShortIterator(array);
    }
    
    @NotNull
    public static final IntIterator iterator(@NotNull final int[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        return new ArrayIntIterator(array);
    }
    
    @NotNull
    public static final LongIterator iterator(@NotNull final long[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        return new ArrayLongIterator(array);
    }
    
    @NotNull
    public static final FloatIterator iterator(@NotNull final float[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        return new ArrayFloatIterator(array);
    }
    
    @NotNull
    public static final DoubleIterator iterator(@NotNull final double[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        return new ArrayDoubleIterator(array);
    }
    
    @NotNull
    public static final BooleanIterator iterator(@NotNull final boolean[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        return new ArrayBooleanIterator(array);
    }
}
