// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.internal;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlin.Metadata;
import kotlinx.serialization.InternalSerializationApi;

@InternalSerializationApi
@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b'\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0014\u0010\u0005\u001a\u00020\u0002*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0004J\u0010\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0004J\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0014J\u0018\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0002H\u0014J\b\u0010\u0010\u001a\u00020\u0002H\u0004¨\u0006\u0011" }, d2 = { "Lkotlinx/serialization/internal/NamedValueDecoder;", "Lkotlinx/serialization/internal/TaggedDecoder;", "", "<init>", "()V", "getTag", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "index", "", "nested", "nestedName", "elementName", "descriptor", "composeName", "parentName", "childName", "renderTagStack", "kotlinx-serialization-core" })
public abstract class NamedValueDecoder extends TaggedDecoder<String>
{
    @NotNull
    @Override
    protected final String getTag(@NotNull final SerialDescriptor $this$getTag, final int index) {
        Intrinsics.checkNotNullParameter($this$getTag, "<this>");
        return this.nested(this.elementName($this$getTag, index));
    }
    
    @NotNull
    protected final String nested(@NotNull final String nestedName) {
        Intrinsics.checkNotNullParameter(nestedName, "nestedName");
        String parentName;
        if ((parentName = this.getCurrentTagOrNull()) == null) {
            parentName = "";
        }
        return this.composeName(parentName, nestedName);
    }
    
    @NotNull
    protected String elementName(@NotNull final SerialDescriptor descriptor, final int index) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return descriptor.getElementName(index);
    }
    
    @NotNull
    protected String composeName(@NotNull final String parentName, @NotNull final String childName) {
        Intrinsics.checkNotNullParameter(parentName, "parentName");
        Intrinsics.checkNotNullParameter(childName, "childName");
        return (parentName.length() == 0) ? childName : (parentName + '.' + childName);
    }
    
    @NotNull
    protected final String renderTagStack() {
        return this.getTagStack$kotlinx_serialization_core().isEmpty() ? "$" : CollectionsKt___CollectionsKt.joinToString$default(this.getTagStack$kotlinx_serialization_core(), ".", "$.", null, 0, null, null, 60, null);
    }
}
