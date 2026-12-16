// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.descriptors;

import kotlinx.serialization.ExperimentalSerializationApi;
import java.util.Iterator;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 2, xi = 48, d1 = { "\u0000\u0016\n\u0000\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\"$\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"$\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0001*\u00020\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006¨\u0006\u000b" }, d2 = { "elementDescriptors", "", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getElementDescriptors$annotations", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "getElementDescriptors", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)Ljava/lang/Iterable;", "elementNames", "", "getElementNames$annotations", "getElementNames", "kotlinx-serialization-core" })
public final class SerialDescriptorKt
{
    @NotNull
    public static final Iterable<SerialDescriptor> getElementDescriptors(@NotNull final SerialDescriptor $this$elementDescriptors) {
        Intrinsics.checkNotNullParameter($this$elementDescriptors, "<this>");
        return new Iterable<SerialDescriptor>($this$elementDescriptors) {
            @Override
            public Iterator<SerialDescriptor> iterator() {
                final int n = 0;
                return new Iterator<SerialDescriptor>(this.$this_elementDescriptors$inlined) {
                    private int elementsLeft = $receiver.getElementsCount();
                    
                    @Override
                    public boolean hasNext() {
                        return this.elementsLeft > 0;
                    }
                    
                    @Override
                    public SerialDescriptor next() {
                        return this.$this_elementDescriptors.getElementDescriptor(this.$this_elementDescriptors.getElementsCount() - this.elementsLeft--);
                    }
                    
                    @Override
                    public void remove() {
                        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
                    }
                };
            }
        };
    }
    
    @NotNull
    public static final Iterable<String> getElementNames(@NotNull final SerialDescriptor $this$elementNames) {
        Intrinsics.checkNotNullParameter($this$elementNames, "<this>");
        return new Iterable<String>($this$elementNames) {
            @Override
            public Iterator<String> iterator() {
                final int n = 0;
                return new Iterator<String>(this.$this_elementNames$inlined) {
                    private int elementsLeft = $receiver.getElementsCount();
                    
                    @Override
                    public boolean hasNext() {
                        return this.elementsLeft > 0;
                    }
                    
                    @Override
                    public String next() {
                        return this.$this_elementNames.getElementName(this.$this_elementNames.getElementsCount() - this.elementsLeft--);
                    }
                    
                    @Override
                    public void remove() {
                        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
                    }
                };
            }
        };
    }
}
