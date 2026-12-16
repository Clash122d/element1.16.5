// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorNonRoot;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeSubstitutionKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.Variance;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.SimpleType;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirementTable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeAliasDescriptor;

public final class DeserializedTypeAliasDescriptor extends AbstractTypeAliasDescriptor implements DeserializedMemberDescriptor
{
    @NotNull
    private final ProtoBuf.TypeAlias proto;
    @NotNull
    private final NameResolver nameResolver;
    @NotNull
    private final TypeTable typeTable;
    @NotNull
    private final VersionRequirementTable versionRequirementTable;
    @Nullable
    private final DeserializedContainerSource containerSource;
    private SimpleType underlyingType;
    private SimpleType expandedType;
    private List<? extends TypeParameterDescriptor> typeConstructorParameters;
    private SimpleType defaultTypeImpl;
    
    public DeserializedTypeAliasDescriptor(@NotNull final StorageManager storageManager, @NotNull final DeclarationDescriptor containingDeclaration, @NotNull final Annotations annotations, @NotNull final Name name, @NotNull final DescriptorVisibility visibility, @NotNull final ProtoBuf.TypeAlias proto, @NotNull final NameResolver nameResolver, @NotNull final TypeTable typeTable, @NotNull final VersionRequirementTable versionRequirementTable, @Nullable final DeserializedContainerSource containerSource) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(visibility, "visibility");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        Intrinsics.checkNotNullParameter(versionRequirementTable, "versionRequirementTable");
        final SourceElement no_SOURCE = SourceElement.NO_SOURCE;
        Intrinsics.checkNotNullExpressionValue(no_SOURCE, "NO_SOURCE");
        super(storageManager, containingDeclaration, annotations, name, no_SOURCE, visibility);
        this.proto = proto;
        this.nameResolver = nameResolver;
        this.typeTable = typeTable;
        this.versionRequirementTable = versionRequirementTable;
        this.containerSource = containerSource;
    }
    
    @NotNull
    @Override
    public ProtoBuf.TypeAlias getProto() {
        return this.proto;
    }
    
    @NotNull
    @Override
    public NameResolver getNameResolver() {
        return this.nameResolver;
    }
    
    @NotNull
    @Override
    public TypeTable getTypeTable() {
        return this.typeTable;
    }
    
    @NotNull
    public VersionRequirementTable getVersionRequirementTable() {
        return this.versionRequirementTable;
    }
    
    @Nullable
    @Override
    public DeserializedContainerSource getContainerSource() {
        return this.containerSource;
    }
    
    @NotNull
    @Override
    public SimpleType getUnderlyingType() {
        final SimpleType underlyingType = this.underlyingType;
        if (underlyingType != null) {
            return underlyingType;
        }
        Intrinsics.throwUninitializedPropertyAccessException("underlyingType");
        return null;
    }
    
    @NotNull
    @Override
    public SimpleType getExpandedType() {
        final SimpleType expandedType = this.expandedType;
        if (expandedType != null) {
            return expandedType;
        }
        Intrinsics.throwUninitializedPropertyAccessException("expandedType");
        return null;
    }
    
    public final void initialize(@NotNull final List<? extends TypeParameterDescriptor> declaredTypeParameters, @NotNull final SimpleType underlyingType, @NotNull final SimpleType expandedType) {
        Intrinsics.checkNotNullParameter(declaredTypeParameters, "declaredTypeParameters");
        Intrinsics.checkNotNullParameter(underlyingType, "underlyingType");
        Intrinsics.checkNotNullParameter(expandedType, "expandedType");
        this.initialize(declaredTypeParameters);
        this.underlyingType = underlyingType;
        this.expandedType = expandedType;
        this.typeConstructorParameters = TypeParameterUtilsKt.computeConstructorTypeParameters(this);
        this.defaultTypeImpl = this.computeDefaultType();
    }
    
    @Nullable
    @Override
    public ClassDescriptor getClassDescriptor() {
        ClassDescriptor classDescriptor;
        if (KotlinTypeKt.isError(this.getExpandedType())) {
            classDescriptor = null;
        }
        else {
            final ClassifierDescriptor declarationDescriptor = this.getExpandedType().getConstructor().getDeclarationDescriptor();
            classDescriptor = ((declarationDescriptor instanceof ClassDescriptor) ? ((ClassDescriptor)declarationDescriptor) : null);
        }
        return classDescriptor;
    }
    
    @NotNull
    @Override
    public SimpleType getDefaultType() {
        SimpleType defaultTypeImpl;
        if ((defaultTypeImpl = this.defaultTypeImpl) == null) {
            Intrinsics.throwUninitializedPropertyAccessException("defaultTypeImpl");
            defaultTypeImpl = null;
        }
        return defaultTypeImpl;
    }
    
    @NotNull
    @Override
    public TypeAliasDescriptor substitute(@NotNull final TypeSubstitutor substitutor) {
        Intrinsics.checkNotNullParameter(substitutor, "substitutor");
        if (substitutor.isEmpty()) {
            return this;
        }
        final StorageManager storageManager = this.getStorageManager();
        final DeclarationDescriptor containingDeclaration = this.getContainingDeclaration();
        Intrinsics.checkNotNullExpressionValue(containingDeclaration, "getContainingDeclaration(...)");
        final Annotations annotations = this.getAnnotations();
        Intrinsics.checkNotNullExpressionValue(annotations, "<get-annotations>(...)");
        final Name name = this.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        final DeserializedTypeAliasDescriptor deserializedTypeAliasDescriptor;
        final DeserializedTypeAliasDescriptor substituted = deserializedTypeAliasDescriptor = new DeserializedTypeAliasDescriptor(storageManager, containingDeclaration, annotations, name, this.getVisibility(), this.getProto(), this.getNameResolver(), this.getTypeTable(), this.getVersionRequirementTable(), this.getContainerSource());
        final List<TypeParameterDescriptor> declaredTypeParameters = this.getDeclaredTypeParameters();
        final KotlinType safeSubstitute = substitutor.safeSubstitute(this.getUnderlyingType(), Variance.INVARIANT);
        Intrinsics.checkNotNullExpressionValue(safeSubstitute, "safeSubstitute(...)");
        final SimpleType simpleType = TypeSubstitutionKt.asSimpleType(safeSubstitute);
        final KotlinType safeSubstitute2 = substitutor.safeSubstitute(this.getExpandedType(), Variance.INVARIANT);
        Intrinsics.checkNotNullExpressionValue(safeSubstitute2, "safeSubstitute(...)");
        deserializedTypeAliasDescriptor.initialize(declaredTypeParameters, simpleType, TypeSubstitutionKt.asSimpleType(safeSubstitute2));
        return substituted;
    }
    
    @NotNull
    @Override
    protected List<TypeParameterDescriptor> getTypeConstructorTypeParameters() {
        List<? extends TypeParameterDescriptor> typeConstructorParameters;
        if ((typeConstructorParameters = this.typeConstructorParameters) == null) {
            Intrinsics.throwUninitializedPropertyAccessException("typeConstructorParameters");
            typeConstructorParameters = null;
        }
        return (List<TypeParameterDescriptor>)typeConstructorParameters;
    }
}
