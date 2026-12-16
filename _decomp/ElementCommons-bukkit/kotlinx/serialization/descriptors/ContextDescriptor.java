// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.descriptors;

import org.jetbrains.annotations.Nullable;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlinx.serialization.ExperimentalSerializationApi;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.JvmField;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0096\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\bH\u0016J\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0015\u001a\u00020\u0010H\u0097\u0001J\u0011\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u0010H\u0097\u0001J\u0011\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\bH\u0097\u0001J\u0011\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0010H\u0097\u0001J\u0011\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0010H\u0097\u0001R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0016X\u0097\u0005R\u000b\u0010\u001c\u001a\u00020\u00108\u0016X\u0097\u0005R\t\u0010\u001d\u001a\u00020\fX\u0096\u0005R\u000b\u0010\u001e\u001a\u00020\f8\u0016X\u0097\u0005R\u000b\u0010\u001f\u001a\u00020 8\u0016X\u0097\u0005¨\u0006!" }, d2 = { "Lkotlinx/serialization/descriptors/ContextDescriptor;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "original", "kClass", "Lkotlin/reflect/KClass;", "<init>", "(Lkotlinx/serialization/descriptors/SerialDescriptor;Lkotlin/reflect/KClass;)V", "serialName", "", "getSerialName", "()Ljava/lang/String;", "equals", "", "other", "", "hashCode", "", "toString", "getElementAnnotations", "", "", "index", "getElementDescriptor", "getElementIndex", "name", "getElementName", "isElementOptional", "annotations", "elementsCount", "isInline", "isNullable", "kind", "Lkotlinx/serialization/descriptors/SerialKind;", "kotlinx-serialization-core" })
final class ContextDescriptor implements SerialDescriptor
{
    @NotNull
    private final SerialDescriptor original;
    @JvmField
    @NotNull
    public final KClass<?> kClass;
    @NotNull
    private final String serialName;
    
    public ContextDescriptor(@NotNull final SerialDescriptor original, @NotNull final KClass<?> kClass) {
        Intrinsics.checkNotNullParameter(original, "original");
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        this.original = original;
        this.kClass = kClass;
        this.serialName = this.original.getSerialName() + '<' + this.kClass.getSimpleName() + '>';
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
    public boolean isNullable() {
        return this.original.isNullable();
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
    
    @Override
    public boolean equals(@Nullable final Object other) {
        final ContextDescriptor contextDescriptor = (other instanceof ContextDescriptor) ? ((ContextDescriptor)other) : null;
        if (contextDescriptor == null) {
            return false;
        }
        final ContextDescriptor another = contextDescriptor;
        return Intrinsics.areEqual(this.original, another.original) && Intrinsics.areEqual(another.kClass, this.kClass);
    }
    
    @Override
    public int hashCode() {
        int result = this.kClass.hashCode();
        result = 31 * result + this.getSerialName().hashCode();
        return result;
    }
    
    @NotNull
    @Override
    public String toString() {
        return "ContextDescriptor(kClass: " + this.kClass + ", original: " + this.original + ')';
    }
}
