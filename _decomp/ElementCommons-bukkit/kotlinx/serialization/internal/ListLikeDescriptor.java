// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.internal;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.StructureKind;
import kotlinx.serialization.descriptors.SerialKind;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import kotlinx.serialization.ExperimentalSerializationApi;
import kotlinx.serialization.descriptors.SerialDescriptor;

@ExperimentalSerializationApi
@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001B\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\fH\u0016J\u0010\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0010H\u0016J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\fH\u0016J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0011\u001a\u00020\fH\u0016J\u0010\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\fH\u0016J\u0013\u0010\u0019\u001a\u00020\u00152\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0096\u0002J\b\u0010\u001c\u001a\u00020\fH\u0016J\b\u0010\u001d\u001a\u00020\u0010H\u0016R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\fX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u0082\u0001\u0005\u001e\u001f !\"¨\u0006#" }, d2 = { "Lkotlinx/serialization/internal/ListLikeDescriptor;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "elementDescriptor", "<init>", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "getElementDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "kind", "Lkotlinx/serialization/descriptors/SerialKind;", "getKind", "()Lkotlinx/serialization/descriptors/SerialKind;", "elementsCount", "", "getElementsCount", "()I", "getElementName", "", "index", "getElementIndex", "name", "isElementOptional", "", "getElementAnnotations", "", "", "equals", "other", "", "hashCode", "toString", "Lkotlinx/serialization/internal/ArrayClassDesc;", "Lkotlinx/serialization/internal/ArrayListClassDesc;", "Lkotlinx/serialization/internal/HashSetClassDesc;", "Lkotlinx/serialization/internal/LinkedHashSetClassDesc;", "Lkotlinx/serialization/internal/PrimitiveArrayDescriptor;", "kotlinx-serialization-core" })
@SourceDebugExtension({ "SMAP\nCollectionDescriptors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollectionDescriptors.kt\nkotlinx/serialization/internal/ListLikeDescriptor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,138:1\n1#2:139\n*E\n" })
public abstract class ListLikeDescriptor implements SerialDescriptor
{
    @NotNull
    private final SerialDescriptor elementDescriptor;
    private final int elementsCount;
    
    private ListLikeDescriptor(final SerialDescriptor elementDescriptor) {
        this.elementDescriptor = elementDescriptor;
        this.elementsCount = 1;
    }
    
    @NotNull
    public final SerialDescriptor getElementDescriptor() {
        return this.elementDescriptor;
    }
    
    @NotNull
    @Override
    public SerialKind getKind() {
        return StructureKind.LIST.INSTANCE;
    }
    
    @Override
    public int getElementsCount() {
        return this.elementsCount;
    }
    
    @NotNull
    @Override
    public String getElementName(final int index) {
        return String.valueOf(index);
    }
    
    @Override
    public int getElementIndex(@NotNull final String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        final Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(name);
        if (intOrNull != null) {
            return intOrNull;
        }
        throw new IllegalArgumentException(name + " is not a valid list index");
    }
    
    @Override
    public boolean isElementOptional(final int index) {
        if (index < 0) {
            final int n = 0;
            throw new IllegalArgumentException(("Illegal index " + index + ", " + this.getSerialName() + " expects only non-negative indices").toString());
        }
        return false;
    }
    
    @NotNull
    @Override
    public List<Annotation> getElementAnnotations(final int index) {
        if (index < 0) {
            final int n = 0;
            throw new IllegalArgumentException(("Illegal index " + index + ", " + this.getSerialName() + " expects only non-negative indices").toString());
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
    
    @NotNull
    @Override
    public SerialDescriptor getElementDescriptor(final int index) {
        if (index < 0) {
            final int n = 0;
            throw new IllegalArgumentException(("Illegal index " + index + ", " + this.getSerialName() + " expects only non-negative indices").toString());
        }
        return this.elementDescriptor;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return this == other || (other instanceof ListLikeDescriptor && (Intrinsics.areEqual(this.elementDescriptor, ((ListLikeDescriptor)other).elementDescriptor) && Intrinsics.areEqual(this.getSerialName(), ((ListLikeDescriptor)other).getSerialName())));
    }
    
    @Override
    public int hashCode() {
        return this.elementDescriptor.hashCode() * 31 + this.getSerialName().hashCode();
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.getSerialName() + '(' + this.elementDescriptor + ')';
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
