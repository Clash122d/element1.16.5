// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.internal;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.functions.Function2;
import kotlinx.serialization.descriptors.SerialDescriptor;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@CoreFriendModuleApi
@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0006J\u0006\u0010\u0011\u001a\u00020\u0006J\u0010\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0006H\u0002J\u0010\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0006H\u0002J\b\u0010\u0015\u001a\u00020\u0006H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017" }, d2 = { "Lkotlinx/serialization/internal/ElementMarker;", "", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "readIfAbsent", "Lkotlin/Function2;", "", "", "<init>", "(Lkotlinx/serialization/descriptors/SerialDescriptor;Lkotlin/jvm/functions/Function2;)V", "lowerMarks", "", "highMarksArray", "", "mark", "", "index", "nextUnmarkedIndex", "prepareHighMarksArray", "elementsCount", "markHigh", "nextUnmarkedHighIndex", "Companion", "kotlinx-serialization-core" })
public final class ElementMarker
{
    @NotNull
    private static final Companion Companion;
    @NotNull
    private final SerialDescriptor descriptor;
    @NotNull
    private final Function2<SerialDescriptor, Integer, Boolean> readIfAbsent;
    private long lowerMarks;
    @NotNull
    private final long[] highMarksArray;
    @NotNull
    private static final long[] EMPTY_HIGH_MARKS;
    
    public ElementMarker(@NotNull final SerialDescriptor descriptor, @NotNull final Function2<? super SerialDescriptor, ? super Integer, Boolean> readIfAbsent) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(readIfAbsent, "readIfAbsent");
        this.descriptor = descriptor;
        this.readIfAbsent = (Function2<SerialDescriptor, Integer, Boolean>)readIfAbsent;
        final int elementsCount = this.descriptor.getElementsCount();
        if (elementsCount <= 64) {
            this.lowerMarks = ((elementsCount == 64) ? 0L : (-1L << elementsCount));
            this.highMarksArray = ElementMarker.EMPTY_HIGH_MARKS;
        }
        else {
            this.lowerMarks = 0L;
            this.highMarksArray = this.prepareHighMarksArray(elementsCount);
        }
    }
    
    public final void mark(final int index) {
        if (index < 64) {
            this.lowerMarks |= 1L << index;
        }
        else {
            this.markHigh(index);
        }
    }
    
    public final int nextUnmarkedIndex() {
        final int elementsCount = this.descriptor.getElementsCount();
        while (this.lowerMarks != -1L) {
            final int index = Long.numberOfTrailingZeros(~this.lowerMarks);
            this.lowerMarks |= 1L << index;
            if (this.readIfAbsent.invoke(this.descriptor, index)) {
                return index;
            }
        }
        if (elementsCount > 64) {
            return this.nextUnmarkedHighIndex();
        }
        return -1;
    }
    
    private final long[] prepareHighMarksArray(final int elementsCount) {
        final int slotsCount = elementsCount - 1 >>> 6;
        final int elementsInLastSlot = elementsCount & 0x3F;
        final long[] highMarks = new long[slotsCount];
        if (elementsInLastSlot != 0) {
            highMarks[ArraysKt___ArraysKt.getLastIndex(highMarks)] = -1L << elementsCount;
        }
        return highMarks;
    }
    
    private final void markHigh(final int index) {
        final int slot = (index >>> 6) - 1;
        final int offsetInSlot = index & 0x3F;
        this.highMarksArray[slot] |= 1L << offsetInSlot;
    }
    
    private final int nextUnmarkedHighIndex() {
        for (int slot = 0; slot < this.highMarksArray.length; ++slot) {
            final int slotOffset = (slot + 1) * 64;
            long slotMarks = this.highMarksArray[slot];
            while (slotMarks != -1L) {
                final int indexInSlot = Long.numberOfTrailingZeros(~slotMarks);
                slotMarks |= 1L << indexInSlot;
                final int index = slotOffset + indexInSlot;
                if (this.readIfAbsent.invoke(this.descriptor, index)) {
                    this.highMarksArray[slot] = slotMarks;
                    return index;
                }
            }
            this.highMarksArray[slot] = slotMarks;
        }
        return -1;
    }
    
    static {
        Companion = new Companion(null);
        EMPTY_HIGH_MARKS = new long[0];
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0016\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006" }, d2 = { "Lkotlinx/serialization/internal/ElementMarker$Companion;", "", "<init>", "()V", "EMPTY_HIGH_MARKS", "", "kotlinx-serialization-core" })
    private static final class Companion
    {
    }
}
