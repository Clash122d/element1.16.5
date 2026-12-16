// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.internal;

import org.jetbrains.annotations.Nullable;
import kotlinx.serialization.descriptors.SerialKind;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlinx.serialization.ExperimentalSerializationApi;
import kotlin.jvm.internal.Intrinsics;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import kotlinx.serialization.descriptors.SerialDescriptor;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0013\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0096\u0002J\b\u0010\u0016\u001a\u00020\tH\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u001c\u001a\u00020\u0018H\u0097\u0001J\u0011\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u0018H\u0097\u0001J\u0011\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\tH\u0097\u0001J\u0011\u0010 \u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u0018H\u0097\u0001J\u0011\u0010!\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u0018H\u0097\u0001R\u0014\u0010\u0003\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0012R\u0011\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0016X\u0097\u0005R\u000b\u0010#\u001a\u00020\u00188\u0016X\u0097\u0005R\t\u0010$\u001a\u00020\u0011X\u0096\u0005R\u000b\u0010%\u001a\u00020&8\u0016X\u0097\u0005¨\u0006'" }, d2 = { "Lkotlinx/serialization/internal/SerialDescriptorForNullable;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "Lkotlinx/serialization/internal/CachedNames;", "original", "<init>", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "getOriginal$kotlinx_serialization_core", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialName", "", "getSerialName", "()Ljava/lang/String;", "serialNames", "", "getSerialNames", "()Ljava/util/Set;", "isNullable", "", "()Z", "equals", "other", "", "toString", "hashCode", "", "getElementAnnotations", "", "", "index", "getElementDescriptor", "getElementIndex", "name", "getElementName", "isElementOptional", "annotations", "elementsCount", "isInline", "kind", "Lkotlinx/serialization/descriptors/SerialKind;", "kotlinx-serialization-core" })
public final class SerialDescriptorForNullable implements SerialDescriptor, CachedNames
{
    @NotNull
    private final SerialDescriptor original;
    @NotNull
    private final String serialName;
    @NotNull
    private final Set<String> serialNames;
    
    public SerialDescriptorForNullable(@NotNull final SerialDescriptor original) {
        Intrinsics.checkNotNullParameter(original, "original");
        this.original = original;
        this.serialName = this.original.getSerialName() + '?';
        this.serialNames = Platform_commonKt.cachedSerialNames(this.original);
    }
    
    @NotNull
    public final SerialDescriptor getOriginal$kotlinx_serialization_core() {
        return this.original;
    }
    
    @ExperimentalSerializationApi
    @NotNull
    @Override
    public String getElementName(final int index) {
        return this.original.getElementName(index);
    }
    
    @ExperimentalSerializationApi
    @Override
    public int getElementIndex(@NotNull final String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.original.getElementIndex(name);
    }
    
    @ExperimentalSerializationApi
    @NotNull
    @Override
    public List<Annotation> getElementAnnotations(final int index) {
        return this.original.getElementAnnotations(index);
    }
    
    @ExperimentalSerializationApi
    @NotNull
    @Override
    public SerialDescriptor getElementDescriptor(final int index) {
        return this.original.getElementDescriptor(index);
    }
    
    @ExperimentalSerializationApi
    @Override
    public boolean isElementOptional(final int index) {
        return this.original.isElementOptional(index);
    }
    
    @NotNull
    @Override
    public SerialKind getKind() {
        return this.original.getKind();
    }
    
    @Override
    public boolean isInline() {
        return this.original.isInline();
    }
    
    @Override
    public int getElementsCount() {
        return this.original.getElementsCount();
    }
    
    @NotNull
    @Override
    public List<Annotation> getAnnotations() {
        return this.original.getAnnotations();
    }
    
    @NotNull
    @Override
    public String getSerialName() {
        return this.serialName;
    }
    
    @NotNull
    @Override
    public Set<String> getSerialNames() {
        return this.serialNames;
    }
    
    @Override
    public boolean isNullable() {
        return true;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return this == other || (other instanceof SerialDescriptorForNullable && Intrinsics.areEqual(this.original, ((SerialDescriptorForNullable)other).original));
    }
    
    @NotNull
    @Override
    public String toString() {
        return new StringBuilder().append(this.original).append('?').toString();
    }
    
    @Override
    public int hashCode() {
        return this.original.hashCode() * 31;
    }
}
