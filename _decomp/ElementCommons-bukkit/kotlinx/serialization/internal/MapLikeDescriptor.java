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
import kotlinx.serialization.descriptors.SerialDescriptor;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001B!\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0012H\u0016J\u0010\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0003H\u0016J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u0012H\u0016J\u0016\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u0016\u001a\u00020\u0012H\u0016J\u0010\u0010\u001e\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u0012H\u0016J\u0013\u0010\u001f\u001a\u00020\u001a2\b\u0010 \u001a\u0004\u0018\u00010!H\u0096\u0002J\b\u0010\"\u001a\u00020\u0012H\u0016J\b\u0010#\u001a\u00020\u0003H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u0012X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014\u0082\u0001\u0002$%¨\u0006&" }, d2 = { "Lkotlinx/serialization/internal/MapLikeDescriptor;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialName", "", "keyDescriptor", "valueDescriptor", "<init>", "(Ljava/lang/String;Lkotlinx/serialization/descriptors/SerialDescriptor;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "getSerialName", "()Ljava/lang/String;", "getKeyDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "getValueDescriptor", "kind", "Lkotlinx/serialization/descriptors/SerialKind;", "getKind", "()Lkotlinx/serialization/descriptors/SerialKind;", "elementsCount", "", "getElementsCount", "()I", "getElementName", "index", "getElementIndex", "name", "isElementOptional", "", "getElementAnnotations", "", "", "getElementDescriptor", "equals", "other", "", "hashCode", "toString", "Lkotlinx/serialization/internal/HashMapClassDesc;", "Lkotlinx/serialization/internal/LinkedHashMapClassDesc;", "kotlinx-serialization-core" })
@SourceDebugExtension({ "SMAP\nCollectionDescriptors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollectionDescriptors.kt\nkotlinx/serialization/internal/MapLikeDescriptor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,138:1\n1#2:139\n*E\n" })
public abstract class MapLikeDescriptor implements SerialDescriptor
{
    @NotNull
    private final String serialName;
    @NotNull
    private final SerialDescriptor keyDescriptor;
    @NotNull
    private final SerialDescriptor valueDescriptor;
    private final int elementsCount;
    
    private MapLikeDescriptor(final String serialName, final SerialDescriptor keyDescriptor, final SerialDescriptor valueDescriptor) {
        this.serialName = serialName;
        this.keyDescriptor = keyDescriptor;
        this.valueDescriptor = valueDescriptor;
        this.elementsCount = 2;
    }
    
    @NotNull
    @Override
    public String getSerialName() {
        return this.serialName;
    }
    
    @NotNull
    public final SerialDescriptor getKeyDescriptor() {
        return this.keyDescriptor;
    }
    
    @NotNull
    public final SerialDescriptor getValueDescriptor() {
        return this.valueDescriptor;
    }
    
    @NotNull
    @Override
    public SerialKind getKind() {
        return StructureKind.MAP.INSTANCE;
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
        throw new IllegalArgumentException(name + " is not a valid map index");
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
        return switch (index % 2) {
            case 0 -> this.keyDescriptor;
            case 1 -> this.valueDescriptor;
            default -> throw new IllegalStateException("Unreached".toString());
        };
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return this == other || (other instanceof MapLikeDescriptor && Intrinsics.areEqual(this.getSerialName(), ((MapLikeDescriptor)other).getSerialName()) && Intrinsics.areEqual(this.keyDescriptor, ((MapLikeDescriptor)other).keyDescriptor) && Intrinsics.areEqual(this.valueDescriptor, ((MapLikeDescriptor)other).valueDescriptor));
    }
    
    @Override
    public int hashCode() {
        int result = this.getSerialName().hashCode();
        result = 31 * result + this.keyDescriptor.hashCode();
        result = 31 * result + this.valueDescriptor.hashCode();
        return result;
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.getSerialName() + '(' + this.keyDescriptor + ", " + this.valueDescriptor + ')';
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
