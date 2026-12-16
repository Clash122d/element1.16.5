// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.descriptors;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlinx.serialization.ExperimentalSerializationApi;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\rH\u0097\u0001J\u0011\u0010\u000e\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\rH\u0097\u0001J\u0011\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0003H\u0097\u0001J\u0011\u0010\u0011\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH\u0097\u0001J\u0011\u0010\u0012\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\rH\u0097\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0016X\u0097\u0005R\u000b\u0010\u0015\u001a\u00020\r8\u0016X\u0097\u0005R\t\u0010\u0016\u001a\u00020\u0013X\u0096\u0005R\u000b\u0010\u0017\u001a\u00020\u00138\u0016X\u0097\u0005R\u000b\u0010\u0018\u001a\u00020\u00198\u0016X\u0097\u0005¨\u0006\u001a" }, d2 = { "Lkotlinx/serialization/descriptors/WrappedSerialDescriptor;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialName", "", "original", "<init>", "(Ljava/lang/String;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "getSerialName", "()Ljava/lang/String;", "getElementAnnotations", "", "", "index", "", "getElementDescriptor", "getElementIndex", "name", "getElementName", "isElementOptional", "", "annotations", "elementsCount", "isInline", "isNullable", "kind", "Lkotlinx/serialization/descriptors/SerialKind;", "kotlinx-serialization-core" })
public final class WrappedSerialDescriptor implements SerialDescriptor
{
    private final /* synthetic */ SerialDescriptor $$delegate_0;
    @NotNull
    private final String serialName;
    
    public WrappedSerialDescriptor(@NotNull final String serialName, @NotNull final SerialDescriptor original) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(original, "original");
        this.$$delegate_0 = original;
        this.serialName = serialName;
    }
    
    @ExperimentalSerializationApi
    @NotNull
    @Override
    public String getElementName(final int index) {
        return this.$$delegate_0.getElementName(index);
    }
    
    @ExperimentalSerializationApi
    @Override
    public int getElementIndex(@NotNull final String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.$$delegate_0.getElementIndex(name);
    }
    
    @ExperimentalSerializationApi
    @NotNull
    @Override
    public List<Annotation> getElementAnnotations(final int index) {
        return this.$$delegate_0.getElementAnnotations(index);
    }
    
    @ExperimentalSerializationApi
    @NotNull
    @Override
    public SerialDescriptor getElementDescriptor(final int index) {
        return this.$$delegate_0.getElementDescriptor(index);
    }
    
    @ExperimentalSerializationApi
    @Override
    public boolean isElementOptional(final int index) {
        return this.$$delegate_0.isElementOptional(index);
    }
    
    @NotNull
    @Override
    public SerialKind getKind() {
        return this.$$delegate_0.getKind();
    }
    
    @Override
    public boolean isNullable() {
        return this.$$delegate_0.isNullable();
    }
    
    @Override
    public boolean isInline() {
        return this.$$delegate_0.isInline();
    }
    
    @Override
    public int getElementsCount() {
        return this.$$delegate_0.getElementsCount();
    }
    
    @NotNull
    @Override
    public List<Annotation> getAnnotations() {
        return this.$$delegate_0.getAnnotations();
    }
    
    @NotNull
    @Override
    public String getSerialName() {
        return this.serialName;
    }
}
