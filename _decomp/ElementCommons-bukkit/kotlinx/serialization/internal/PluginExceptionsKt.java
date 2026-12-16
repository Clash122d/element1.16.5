// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.internal;

import kotlinx.serialization.InternalSerializationApi;
import kotlinx.serialization.MissingFieldException;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 2, xi = 48, d1 = { "\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\u001a \u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0007\u001a \u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u000b" }, d2 = { "throwMissingFieldException", "", "seen", "", "goldenMask", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "throwArrayMissingFieldException", "seenArray", "", "goldenMaskArray", "kotlinx-serialization-core" })
public final class PluginExceptionsKt
{
    @InternalSerializationApi
    public static final void throwMissingFieldException(final int seen, final int goldenMask, @NotNull final SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        final List missingFields = new ArrayList();
        int missingFieldsBits = goldenMask & ~seen;
        for (int i = 0; i < 32; ++i) {
            if ((missingFieldsBits & 0x1) != 0x0) {
                missingFields.add(descriptor.getElementName(i));
            }
            missingFieldsBits >>>= 1;
        }
        throw new MissingFieldException(missingFields, descriptor.getSerialName());
    }
    
    @InternalSerializationApi
    public static final void throwArrayMissingFieldException(@NotNull final int[] seenArray, @NotNull final int[] goldenMaskArray, @NotNull final SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(seenArray, "seenArray");
        Intrinsics.checkNotNullParameter(goldenMaskArray, "goldenMaskArray");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        final List missingFields = new ArrayList();
        for (int maskSlot = 0; maskSlot < goldenMaskArray.length; ++maskSlot) {
            int missingFieldsBits = goldenMaskArray[maskSlot] & ~seenArray[maskSlot];
            if (missingFieldsBits != 0) {
                for (int i = 0; i < 32; ++i) {
                    if ((missingFieldsBits & 0x1) != 0x0) {
                        missingFields.add(descriptor.getElementName(maskSlot * 32 + i));
                    }
                    missingFieldsBits >>>= 1;
                }
            }
        }
        throw new MissingFieldException(missingFields, descriptor.getSerialName());
    }
}
