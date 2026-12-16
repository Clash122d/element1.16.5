// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.internal;

import kotlinx.serialization.descriptors.SerialKind;
import org.jetbrains.annotations.Nullable;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.PrimitiveKind;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import kotlinx.serialization.descriptors.SerialDescriptor;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\rH\u0016J\u0010\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0003H\u0016J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\rH\u0016J\u0010\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\rH\u0016J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u0011\u001a\u00020\rH\u0016J\b\u0010\u001a\u001a\u00020\u0003H\u0016J\u0013\u0010\u001b\u001a\u00020\u00152\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0096\u0002J\b\u0010\u001e\u001a\u00020\rH\u0016J\b\u0010\u001f\u001a\u00020 H\u0002R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006!" }, d2 = { "Lkotlinx/serialization/internal/PrimitiveSerialDescriptor;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialName", "", "kind", "Lkotlinx/serialization/descriptors/PrimitiveKind;", "<init>", "(Ljava/lang/String;Lkotlinx/serialization/descriptors/PrimitiveKind;)V", "getSerialName", "()Ljava/lang/String;", "getKind", "()Lkotlinx/serialization/descriptors/PrimitiveKind;", "elementsCount", "", "getElementsCount", "()I", "getElementName", "index", "getElementIndex", "name", "isElementOptional", "", "getElementDescriptor", "getElementAnnotations", "", "", "toString", "equals", "other", "", "hashCode", "error", "", "kotlinx-serialization-core" })
public final class PrimitiveSerialDescriptor implements SerialDescriptor
{
    @NotNull
    private final String serialName;
    @NotNull
    private final PrimitiveKind kind;
    
    public PrimitiveSerialDescriptor(@NotNull final String serialName, @NotNull final PrimitiveKind kind) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(kind, "kind");
        this.serialName = serialName;
        this.kind = kind;
    }
    
    @NotNull
    @Override
    public String getSerialName() {
        return this.serialName;
    }
    
    @NotNull
    @Override
    public PrimitiveKind getKind() {
        return this.kind;
    }
    
    @Override
    public int getElementsCount() {
        return 0;
    }
    
    @NotNull
    @Override
    public String getElementName(final int index) {
        this.error();
        throw new KotlinNothingValueException();
    }
    
    @Override
    public int getElementIndex(@NotNull final String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.error();
        throw new KotlinNothingValueException();
    }
    
    @Override
    public boolean isElementOptional(final int index) {
        this.error();
        throw new KotlinNothingValueException();
    }
    
    @NotNull
    @Override
    public SerialDescriptor getElementDescriptor(final int index) {
        this.error();
        throw new KotlinNothingValueException();
    }
    
    @NotNull
    @Override
    public List<Annotation> getElementAnnotations(final int index) {
        this.error();
        throw new KotlinNothingValueException();
    }
    
    @NotNull
    @Override
    public String toString() {
        return "PrimitiveDescriptor(" + this.getSerialName() + ')';
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return this == other || (other instanceof PrimitiveSerialDescriptor && (Intrinsics.areEqual(this.getSerialName(), ((PrimitiveSerialDescriptor)other).getSerialName()) && Intrinsics.areEqual(this.getKind(), ((PrimitiveSerialDescriptor)other).getKind())));
    }
    
    @Override
    public int hashCode() {
        return this.getSerialName().hashCode() + 31 * this.getKind().hashCode();
    }
    
    private final Void error() {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }
    
    @Override
    public boolean isNullable() {
        return DefaultImpls.isNullable(this);
    }
    
    @Override
    public boolean isInline() {
        return DefaultImpls.isInline(this);
    }
    
    @NotNull
    @Override
    public List<Annotation> getAnnotations() {
        return DefaultImpls.getAnnotations(this);
    }
}
