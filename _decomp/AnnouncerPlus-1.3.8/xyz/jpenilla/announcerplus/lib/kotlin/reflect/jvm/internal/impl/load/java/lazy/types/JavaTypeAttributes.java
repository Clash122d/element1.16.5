// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.SimpleType;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.ErasureTypeAttributes;

public final class JavaTypeAttributes extends ErasureTypeAttributes
{
    @NotNull
    private final TypeUsage howThisTypeIsUsed;
    @NotNull
    private final JavaTypeFlexibility flexibility;
    private final boolean isRaw;
    private final boolean isForAnnotationParameter;
    @Nullable
    private final Set<TypeParameterDescriptor> visitedTypeParameters;
    @Nullable
    private final SimpleType defaultType;
    
    public JavaTypeAttributes(@NotNull final TypeUsage howThisTypeIsUsed, @NotNull final JavaTypeFlexibility flexibility, final boolean isRaw, final boolean isForAnnotationParameter, @Nullable final Set<? extends TypeParameterDescriptor> visitedTypeParameters, @Nullable final SimpleType defaultType) {
        Intrinsics.checkNotNullParameter(howThisTypeIsUsed, "howThisTypeIsUsed");
        Intrinsics.checkNotNullParameter(flexibility, "flexibility");
        super(howThisTypeIsUsed, visitedTypeParameters, defaultType);
        this.howThisTypeIsUsed = howThisTypeIsUsed;
        this.flexibility = flexibility;
        this.isRaw = isRaw;
        this.isForAnnotationParameter = isForAnnotationParameter;
        this.visitedTypeParameters = (Set<TypeParameterDescriptor>)visitedTypeParameters;
        this.defaultType = defaultType;
    }
    
    @NotNull
    @Override
    public TypeUsage getHowThisTypeIsUsed() {
        return this.howThisTypeIsUsed;
    }
    
    @NotNull
    public final JavaTypeFlexibility getFlexibility() {
        return this.flexibility;
    }
    
    public final boolean isRaw() {
        return this.isRaw;
    }
    
    public final boolean isForAnnotationParameter() {
        return this.isForAnnotationParameter;
    }
    
    @Nullable
    @Override
    public Set<TypeParameterDescriptor> getVisitedTypeParameters() {
        return this.visitedTypeParameters;
    }
    
    @Nullable
    @Override
    public SimpleType getDefaultType() {
        return this.defaultType;
    }
    
    @NotNull
    public final JavaTypeAttributes withFlexibility(@NotNull final JavaTypeFlexibility flexibility) {
        Intrinsics.checkNotNullParameter(flexibility, "flexibility");
        return copy$default(this, null, flexibility, false, false, null, null, 61, null);
    }
    
    @NotNull
    public final JavaTypeAttributes markIsRaw(final boolean isRaw) {
        return copy$default(this, null, null, isRaw, false, null, null, 59, null);
    }
    
    @NotNull
    public JavaTypeAttributes withDefaultType(@Nullable final SimpleType type) {
        return copy$default(this, null, null, false, false, null, type, 31, null);
    }
    
    @NotNull
    @Override
    public JavaTypeAttributes withNewVisitedTypeParameter(@NotNull final TypeParameterDescriptor typeParameter) {
        Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
        return copy$default(this, null, null, false, false, (this.getVisitedTypeParameters() != null) ? SetsKt___SetsKt.plus(this.getVisitedTypeParameters(), typeParameter) : SetsKt__SetsJVMKt.setOf(typeParameter), null, 47, null);
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return other instanceof JavaTypeAttributes && Intrinsics.areEqual(((JavaTypeAttributes)other).getDefaultType(), this.getDefaultType()) && ((JavaTypeAttributes)other).getHowThisTypeIsUsed() == this.getHowThisTypeIsUsed() && ((JavaTypeAttributes)other).flexibility == this.flexibility && ((JavaTypeAttributes)other).isRaw == this.isRaw && ((JavaTypeAttributes)other).isForAnnotationParameter == this.isForAnnotationParameter;
    }
    
    @Override
    public int hashCode() {
        final SimpleType defaultType = this.getDefaultType();
        int result = (defaultType != null) ? defaultType.hashCode() : 0;
        result += 31 * result + this.getHowThisTypeIsUsed().hashCode();
        result += 31 * result + this.flexibility.hashCode();
        result += 31 * result + (this.isRaw ? 1 : 0);
        result += 31 * result + (this.isForAnnotationParameter ? 1 : 0);
        return result;
    }
    
    @NotNull
    public final JavaTypeAttributes copy(@NotNull final TypeUsage howThisTypeIsUsed, @NotNull final JavaTypeFlexibility flexibility, final boolean isRaw, final boolean isForAnnotationParameter, @Nullable final Set<? extends TypeParameterDescriptor> visitedTypeParameters, @Nullable final SimpleType defaultType) {
        Intrinsics.checkNotNullParameter(howThisTypeIsUsed, "howThisTypeIsUsed");
        Intrinsics.checkNotNullParameter(flexibility, "flexibility");
        return new JavaTypeAttributes(howThisTypeIsUsed, flexibility, isRaw, isForAnnotationParameter, visitedTypeParameters, defaultType);
    }
    
    public static /* synthetic */ JavaTypeAttributes copy$default(final JavaTypeAttributes javaTypeAttributes, TypeUsage howThisTypeIsUsed, JavaTypeFlexibility flexibility, boolean isRaw, boolean isForAnnotationParameter, Set visitedTypeParameters, SimpleType defaultType, final int n, final Object o) {
        if ((n & 0x1) != 0x0) {
            howThisTypeIsUsed = javaTypeAttributes.howThisTypeIsUsed;
        }
        if ((n & 0x2) != 0x0) {
            flexibility = javaTypeAttributes.flexibility;
        }
        if ((n & 0x4) != 0x0) {
            isRaw = javaTypeAttributes.isRaw;
        }
        if ((n & 0x8) != 0x0) {
            isForAnnotationParameter = javaTypeAttributes.isForAnnotationParameter;
        }
        if ((n & 0x10) != 0x0) {
            visitedTypeParameters = javaTypeAttributes.visitedTypeParameters;
        }
        if ((n & 0x20) != 0x0) {
            defaultType = javaTypeAttributes.defaultType;
        }
        return javaTypeAttributes.copy(howThisTypeIsUsed, flexibility, isRaw, isForAnnotationParameter, visitedTypeParameters, defaultType);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "JavaTypeAttributes(howThisTypeIsUsed=" + this.howThisTypeIsUsed + ", flexibility=" + this.flexibility + ", isRaw=" + this.isRaw + ", isForAnnotationParameter=" + this.isForAnnotationParameter + ", visitedTypeParameters=" + this.visitedTypeParameters + ", defaultType=" + this.defaultType + ')';
    }
}
