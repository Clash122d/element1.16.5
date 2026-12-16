// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.SimpleType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.Variance;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

final class CapturedTypeParameterDescriptor implements TypeParameterDescriptor
{
    @NotNull
    private final TypeParameterDescriptor originalDescriptor;
    @NotNull
    private final DeclarationDescriptor declarationDescriptor;
    private final int declaredTypeParametersCount;
    
    public CapturedTypeParameterDescriptor(@NotNull final TypeParameterDescriptor originalDescriptor, @NotNull final DeclarationDescriptor declarationDescriptor, final int declaredTypeParametersCount) {
        Intrinsics.checkNotNullParameter(originalDescriptor, "originalDescriptor");
        Intrinsics.checkNotNullParameter(declarationDescriptor, "declarationDescriptor");
        this.originalDescriptor = originalDescriptor;
        this.declarationDescriptor = declarationDescriptor;
        this.declaredTypeParametersCount = declaredTypeParametersCount;
    }
    
    @Override
    public boolean isReified() {
        return this.originalDescriptor.isReified();
    }
    
    @NotNull
    @Override
    public Variance getVariance() {
        final Variance variance = this.originalDescriptor.getVariance();
        Intrinsics.checkNotNullExpressionValue(variance, "getVariance(...)");
        return variance;
    }
    
    @NotNull
    @Override
    public List<KotlinType> getUpperBounds() {
        final List<KotlinType> upperBounds = this.originalDescriptor.getUpperBounds();
        Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
        return upperBounds;
    }
    
    @NotNull
    @Override
    public TypeConstructor getTypeConstructor() {
        final TypeConstructor typeConstructor = this.originalDescriptor.getTypeConstructor();
        Intrinsics.checkNotNullExpressionValue(typeConstructor, "getTypeConstructor(...)");
        return typeConstructor;
    }
    
    @NotNull
    @Override
    public StorageManager getStorageManager() {
        final StorageManager storageManager = this.originalDescriptor.getStorageManager();
        Intrinsics.checkNotNullExpressionValue(storageManager, "getStorageManager(...)");
        return storageManager;
    }
    
    @NotNull
    @Override
    public SimpleType getDefaultType() {
        final SimpleType defaultType = this.originalDescriptor.getDefaultType();
        Intrinsics.checkNotNullExpressionValue(defaultType, "getDefaultType(...)");
        return defaultType;
    }
    
    @NotNull
    @Override
    public SourceElement getSource() {
        final SourceElement source = this.originalDescriptor.getSource();
        Intrinsics.checkNotNullExpressionValue(source, "getSource(...)");
        return source;
    }
    
    @Override
    public <R, D> R accept(final DeclarationDescriptorVisitor<R, D> visitor, final D data) {
        return this.originalDescriptor.accept(visitor, data);
    }
    
    @NotNull
    @Override
    public Name getName() {
        final Name name = this.originalDescriptor.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }
    
    @NotNull
    @Override
    public Annotations getAnnotations() {
        return this.originalDescriptor.getAnnotations();
    }
    
    @Override
    public boolean isCapturedFromOuterDeclaration() {
        return true;
    }
    
    @NotNull
    @Override
    public TypeParameterDescriptor getOriginal() {
        final TypeParameterDescriptor original = this.originalDescriptor.getOriginal();
        Intrinsics.checkNotNullExpressionValue(original, "getOriginal(...)");
        return original;
    }
    
    @NotNull
    @Override
    public DeclarationDescriptor getContainingDeclaration() {
        return this.declarationDescriptor;
    }
    
    @Override
    public int getIndex() {
        return this.declaredTypeParametersCount + this.originalDescriptor.getIndex();
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.originalDescriptor + "[inner-copy]";
    }
}
