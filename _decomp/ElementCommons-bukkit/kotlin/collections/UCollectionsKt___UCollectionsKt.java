// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.collections;

import kotlin.WasExperimental;
import kotlin.jvm.JvmName;
import kotlin.UShortArray;
import kotlin.UShort;
import kotlin.ULongArray;
import kotlin.ULong;
import kotlin.UIntArray;
import kotlin.UInt;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.SinceKotlin;
import java.util.Iterator;
import kotlin.UByteArray;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.UByte;
import java.util.Collection;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 5, xi = 49, d1 = { "\u0000>\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\b\u0007\u001a\u0017\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0002\u0010\u0004\u001a\u0017\u0010\u0005\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00070\u0002H\u0007¢\u0006\u0002\u0010\b\u001a\u0017\u0010\t\u001a\u00020\n*\b\u0012\u0004\u0012\u00020\u000b0\u0002H\u0007¢\u0006\u0002\u0010\f\u001a\u0017\u0010\r\u001a\u00020\u000e*\b\u0012\u0004\u0012\u00020\u000f0\u0002H\u0007¢\u0006\u0002\u0010\u0010\u001a\u0019\u0010\u0011\u001a\u00020\u0007*\b\u0012\u0004\u0012\u00020\u00070\u0012H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0019\u0010\u0011\u001a\u00020\u000b*\b\u0012\u0004\u0012\u00020\u000b0\u0012H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0019\u0010\u0011\u001a\u00020\u0007*\b\u0012\u0004\u0012\u00020\u00030\u0012H\u0007¢\u0006\u0004\b\u0017\u0010\u0014\u001a\u0019\u0010\u0011\u001a\u00020\u0007*\b\u0012\u0004\u0012\u00020\u000f0\u0012H\u0007¢\u0006\u0004\b\u0018\u0010\u0014¨\u0006\u0019" }, d2 = { "toUByteArray", "Lkotlin/UByteArray;", "", "Lkotlin/UByte;", "(Ljava/util/Collection;)[B", "toUIntArray", "Lkotlin/UIntArray;", "Lkotlin/UInt;", "(Ljava/util/Collection;)[I", "toULongArray", "Lkotlin/ULongArray;", "Lkotlin/ULong;", "(Ljava/util/Collection;)[J", "toUShortArray", "Lkotlin/UShortArray;", "Lkotlin/UShort;", "(Ljava/util/Collection;)[S", "sum", "", "sumOfUInt", "(Ljava/lang/Iterable;)I", "sumOfULong", "(Ljava/lang/Iterable;)J", "sumOfUByte", "sumOfUShort", "kotlin-stdlib" }, xs = "kotlin/collections/UCollectionsKt")
class UCollectionsKt___UCollectionsKt
{
    @SinceKotlin(version = "1.3")
    @ExperimentalUnsignedTypes
    @NotNull
    public static final byte[] toUByteArray(@NotNull final Collection<UByte> $this$toUByteArray) {
        Intrinsics.checkNotNullParameter($this$toUByteArray, "<this>");
        final byte[] result = UByteArray.constructor-impl($this$toUByteArray.size());
        int index = 0;
        final Iterator iterator = $this$toUByteArray.iterator();
        while (iterator.hasNext()) {
            final byte element = ((UByte)iterator.next()).unbox-impl();
            UByteArray.set-VurrAj0(result, index++, element);
        }
        return result;
    }
    
    @SinceKotlin(version = "1.3")
    @ExperimentalUnsignedTypes
    @NotNull
    public static final int[] toUIntArray(@NotNull final Collection<UInt> $this$toUIntArray) {
        Intrinsics.checkNotNullParameter($this$toUIntArray, "<this>");
        final int[] result = UIntArray.constructor-impl($this$toUIntArray.size());
        int index = 0;
        final Iterator iterator = $this$toUIntArray.iterator();
        while (iterator.hasNext()) {
            final int element = ((UInt)iterator.next()).unbox-impl();
            UIntArray.set-VXSXFK8(result, index++, element);
        }
        return result;
    }
    
    @SinceKotlin(version = "1.3")
    @ExperimentalUnsignedTypes
    @NotNull
    public static final long[] toULongArray(@NotNull final Collection<ULong> $this$toULongArray) {
        Intrinsics.checkNotNullParameter($this$toULongArray, "<this>");
        final long[] result = ULongArray.constructor-impl($this$toULongArray.size());
        int index = 0;
        final Iterator iterator = $this$toULongArray.iterator();
        while (iterator.hasNext()) {
            final long element = ((ULong)iterator.next()).unbox-impl();
            ULongArray.set-k8EXiF4(result, index++, element);
        }
        return result;
    }
    
    @SinceKotlin(version = "1.3")
    @ExperimentalUnsignedTypes
    @NotNull
    public static final short[] toUShortArray(@NotNull final Collection<UShort> $this$toUShortArray) {
        Intrinsics.checkNotNullParameter($this$toUShortArray, "<this>");
        final short[] result = UShortArray.constructor-impl($this$toUShortArray.size());
        int index = 0;
        final Iterator iterator = $this$toUShortArray.iterator();
        while (iterator.hasNext()) {
            final short element = ((UShort)iterator.next()).unbox-impl();
            UShortArray.set-01HTLdE(result, index++, element);
        }
        return result;
    }
    
    @JvmName(name = "sumOfUInt")
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalUnsignedTypes.class })
    public static final int sumOfUInt(@NotNull final Iterable<UInt> $this$sum) {
        Intrinsics.checkNotNullParameter($this$sum, "<this>");
        int sum = 0;
        final Iterator<UInt> iterator = $this$sum.iterator();
        while (iterator.hasNext()) {
            final int element = iterator.next().unbox-impl();
            sum = UInt.constructor-impl(sum + element);
        }
        return sum;
    }
    
    @JvmName(name = "sumOfULong")
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalUnsignedTypes.class })
    public static final long sumOfULong(@NotNull final Iterable<ULong> $this$sum) {
        Intrinsics.checkNotNullParameter($this$sum, "<this>");
        long sum = 0L;
        final Iterator<ULong> iterator = $this$sum.iterator();
        while (iterator.hasNext()) {
            final long element = iterator.next().unbox-impl();
            sum = ULong.constructor-impl(sum + element);
        }
        return sum;
    }
    
    @JvmName(name = "sumOfUByte")
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalUnsignedTypes.class })
    public static final int sumOfUByte(@NotNull final Iterable<UByte> $this$sum) {
        Intrinsics.checkNotNullParameter($this$sum, "<this>");
        int sum = 0;
        final Iterator<UByte> iterator = $this$sum.iterator();
        while (iterator.hasNext()) {
            final byte element = iterator.next().unbox-impl();
            sum = UInt.constructor-impl(sum + UInt.constructor-impl(element & 0xFF));
        }
        return sum;
    }
    
    @JvmName(name = "sumOfUShort")
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalUnsignedTypes.class })
    public static final int sumOfUShort(@NotNull final Iterable<UShort> $this$sum) {
        Intrinsics.checkNotNullParameter($this$sum, "<this>");
        int sum = 0;
        final Iterator<UShort> iterator = $this$sum.iterator();
        while (iterator.hasNext()) {
            final short element = iterator.next().unbox-impl();
            sum = UInt.constructor-impl(sum + UInt.constructor-impl(element & 0xFFFF));
        }
        return sum;
    }
    
    public UCollectionsKt___UCollectionsKt() {
    }
}
