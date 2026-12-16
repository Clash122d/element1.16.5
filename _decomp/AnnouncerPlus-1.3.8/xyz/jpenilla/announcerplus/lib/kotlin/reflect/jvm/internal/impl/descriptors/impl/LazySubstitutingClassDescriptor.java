// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorNonRoot;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ValueClassRepresentation;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import java.util.Collections;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.DefaultTypeAttributeTranslator;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.SimpleType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.SubstitutingScope;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import org.jetbrains.annotations.NotNull;
import java.util.Iterator;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.ClassTypeConstructorImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.Variance;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.DescriptorSubstitutor;
import java.util.ArrayList;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;

public class LazySubstitutingClassDescriptor extends ModuleAwareClassDescriptor
{
    private final ModuleAwareClassDescriptor original;
    private final TypeSubstitutor originalSubstitutor;
    private TypeSubstitutor newSubstitutor;
    private List<TypeParameterDescriptor> typeConstructorParameters;
    private List<TypeParameterDescriptor> declaredTypeParameters;
    private TypeConstructor typeConstructor;
    
    public LazySubstitutingClassDescriptor(final ModuleAwareClassDescriptor descriptor, final TypeSubstitutor substitutor) {
        this.original = descriptor;
        this.originalSubstitutor = substitutor;
    }
    
    private TypeSubstitutor getSubstitutor() {
        if (this.newSubstitutor == null) {
            if (this.originalSubstitutor.isEmpty()) {
                this.newSubstitutor = this.originalSubstitutor;
            }
            else {
                final List<TypeParameterDescriptor> originalTypeParameters = this.original.getTypeConstructor().getParameters();
                this.typeConstructorParameters = new ArrayList<TypeParameterDescriptor>(originalTypeParameters.size());
                this.newSubstitutor = DescriptorSubstitutor.substituteTypeParameters(originalTypeParameters, this.originalSubstitutor.getSubstitution(), this, this.typeConstructorParameters);
                this.declaredTypeParameters = CollectionsKt___CollectionsKt.filter((Iterable<? extends TypeParameterDescriptor>)this.typeConstructorParameters, (Function1<? super TypeParameterDescriptor, Boolean>)new Function1<TypeParameterDescriptor, Boolean>() {
                    @Override
                    public Boolean invoke(final TypeParameterDescriptor descriptor) {
                        return !descriptor.isCapturedFromOuterDeclaration();
                    }
                });
            }
        }
        return this.newSubstitutor;
    }
    
    @NotNull
    @Override
    public TypeConstructor getTypeConstructor() {
        final TypeConstructor originalTypeConstructor = this.original.getTypeConstructor();
        if (this.originalSubstitutor.isEmpty()) {
            final TypeConstructor typeConstructor = originalTypeConstructor;
            if (typeConstructor == null) {
                $$$reportNull$$$0(0);
            }
            return typeConstructor;
        }
        if (this.typeConstructor == null) {
            final TypeSubstitutor substitutor = this.getSubstitutor();
            final Collection<KotlinType> originalSupertypes = originalTypeConstructor.getSupertypes();
            final Collection<KotlinType> supertypes = new ArrayList<KotlinType>(originalSupertypes.size());
            for (final KotlinType supertype : originalSupertypes) {
                supertypes.add(substitutor.substitute(supertype, Variance.INVARIANT));
            }
            this.typeConstructor = new ClassTypeConstructorImpl(this, this.typeConstructorParameters, supertypes, LockBasedStorageManager.NO_LOCKS);
        }
        final TypeConstructor typeConstructor2 = this.typeConstructor;
        if (typeConstructor2 == null) {
            $$$reportNull$$$0(1);
        }
        return typeConstructor2;
    }
    
    @NotNull
    public MemberScope getMemberScope(@NotNull final TypeSubstitution typeSubstitution, @NotNull final KotlinTypeRefiner kotlinTypeRefiner) {
        if (typeSubstitution == null) {
            $$$reportNull$$$0(5);
        }
        if (kotlinTypeRefiner == null) {
            $$$reportNull$$$0(6);
        }
        final MemberScope memberScope = this.original.getMemberScope(typeSubstitution, kotlinTypeRefiner);
        if (this.originalSubstitutor.isEmpty()) {
            final MemberScope memberScope2 = memberScope;
            if (memberScope2 == null) {
                $$$reportNull$$$0(7);
            }
            return memberScope2;
        }
        return new SubstitutingScope(memberScope, this.getSubstitutor());
    }
    
    @NotNull
    @Override
    public MemberScope getMemberScope(@NotNull final TypeSubstitution typeSubstitution) {
        if (typeSubstitution == null) {
            $$$reportNull$$$0(10);
        }
        final MemberScope memberScope = this.getMemberScope(typeSubstitution, DescriptorUtilsKt.getKotlinTypeRefiner(DescriptorUtils.getContainingModule(this)));
        if (memberScope == null) {
            $$$reportNull$$$0(11);
        }
        return memberScope;
    }
    
    @NotNull
    @Override
    public MemberScope getUnsubstitutedMemberScope() {
        final MemberScope unsubstitutedMemberScope = this.getUnsubstitutedMemberScope(DescriptorUtilsKt.getKotlinTypeRefiner(DescriptorUtils.getContainingModule(this.original)));
        if (unsubstitutedMemberScope == null) {
            $$$reportNull$$$0(12);
        }
        return unsubstitutedMemberScope;
    }
    
    @NotNull
    public MemberScope getUnsubstitutedMemberScope(@NotNull final KotlinTypeRefiner kotlinTypeRefiner) {
        if (kotlinTypeRefiner == null) {
            $$$reportNull$$$0(13);
        }
        final MemberScope memberScope = this.original.getUnsubstitutedMemberScope(kotlinTypeRefiner);
        if (this.originalSubstitutor.isEmpty()) {
            final MemberScope memberScope2 = memberScope;
            if (memberScope2 == null) {
                $$$reportNull$$$0(14);
            }
            return memberScope2;
        }
        return new SubstitutingScope(memberScope, this.getSubstitutor());
    }
    
    @NotNull
    @Override
    public MemberScope getStaticScope() {
        final MemberScope staticScope = this.original.getStaticScope();
        if (staticScope == null) {
            $$$reportNull$$$0(15);
        }
        return staticScope;
    }
    
    @NotNull
    @Override
    public SimpleType getDefaultType() {
        final List<TypeProjection> typeProjections = TypeUtils.getDefaultTypeProjections(this.getTypeConstructor().getParameters());
        final SimpleType simpleTypeWithNonTrivialMemberScope = KotlinTypeFactory.simpleTypeWithNonTrivialMemberScope(DefaultTypeAttributeTranslator.INSTANCE.toAttributes(this.getAnnotations(), null, null), this.getTypeConstructor(), typeProjections, false, this.getUnsubstitutedMemberScope());
        if (simpleTypeWithNonTrivialMemberScope == null) {
            $$$reportNull$$$0(16);
        }
        return simpleTypeWithNonTrivialMemberScope;
    }
    
    @NotNull
    @Override
    public ReceiverParameterDescriptor getThisAsReceiverParameter() {
        throw new UnsupportedOperationException();
    }
    
    @NotNull
    @Override
    public List<ReceiverParameterDescriptor> getContextReceivers() {
        final List<Object> emptyList = (List<Object>)Collections.emptyList();
        if (emptyList == null) {
            $$$reportNull$$$0(17);
        }
        return (List<ReceiverParameterDescriptor>)emptyList;
    }
    
    @NotNull
    @Override
    public Collection<ClassConstructorDescriptor> getConstructors() {
        final Collection<ClassConstructorDescriptor> originalConstructors = this.original.getConstructors();
        final Collection<ClassConstructorDescriptor> result = new ArrayList<ClassConstructorDescriptor>(originalConstructors.size());
        for (final ClassConstructorDescriptor constructor : originalConstructors) {
            final ClassConstructorDescriptor copy = (ClassConstructorDescriptor)constructor.newCopyBuilder().setOriginal(constructor.getOriginal()).setModality(constructor.getModality()).setVisibility(constructor.getVisibility()).setKind(constructor.getKind()).setCopyOverrides(false).build();
            result.add(copy.substitute(this.getSubstitutor()));
        }
        final Collection<ClassConstructorDescriptor> collection = result;
        if (collection == null) {
            $$$reportNull$$$0(18);
        }
        return collection;
    }
    
    @NotNull
    @Override
    public Annotations getAnnotations() {
        final Annotations annotations = this.original.getAnnotations();
        if (annotations == null) {
            $$$reportNull$$$0(19);
        }
        return annotations;
    }
    
    @NotNull
    @Override
    public Name getName() {
        final Name name = this.original.getName();
        if (name == null) {
            $$$reportNull$$$0(20);
        }
        return name;
    }
    
    @NotNull
    @Override
    public ClassDescriptor getOriginal() {
        final ClassDescriptor original = this.original.getOriginal();
        if (original == null) {
            $$$reportNull$$$0(21);
        }
        return original;
    }
    
    @NotNull
    @Override
    public DeclarationDescriptor getContainingDeclaration() {
        final DeclarationDescriptor containingDeclaration = this.original.getContainingDeclaration();
        if (containingDeclaration == null) {
            $$$reportNull$$$0(22);
        }
        return containingDeclaration;
    }
    
    @NotNull
    @Override
    public ClassDescriptor substitute(@NotNull final TypeSubstitutor substitutor) {
        if (substitutor == null) {
            $$$reportNull$$$0(23);
        }
        if (substitutor.isEmpty()) {
            if (this == null) {
                $$$reportNull$$$0(24);
            }
            return this;
        }
        return new LazySubstitutingClassDescriptor(this, TypeSubstitutor.createChainedSubstitutor(substitutor.getSubstitution(), this.getSubstitutor().getSubstitution()));
    }
    
    @Override
    public ClassDescriptor getCompanionObjectDescriptor() {
        return this.original.getCompanionObjectDescriptor();
    }
    
    @NotNull
    @Override
    public ClassKind getKind() {
        final ClassKind kind = this.original.getKind();
        if (kind == null) {
            $$$reportNull$$$0(25);
        }
        return kind;
    }
    
    @NotNull
    @Override
    public Modality getModality() {
        final Modality modality = this.original.getModality();
        if (modality == null) {
            $$$reportNull$$$0(26);
        }
        return modality;
    }
    
    @NotNull
    @Override
    public DescriptorVisibility getVisibility() {
        final DescriptorVisibility visibility = this.original.getVisibility();
        if (visibility == null) {
            $$$reportNull$$$0(27);
        }
        return visibility;
    }
    
    @Override
    public boolean isInner() {
        return this.original.isInner();
    }
    
    @Override
    public boolean isData() {
        return this.original.isData();
    }
    
    @Override
    public boolean isInline() {
        return this.original.isInline();
    }
    
    @Override
    public boolean isFun() {
        return this.original.isFun();
    }
    
    @Override
    public boolean isValue() {
        return this.original.isValue();
    }
    
    @Override
    public boolean isExternal() {
        return this.original.isExternal();
    }
    
    @Override
    public boolean isCompanionObject() {
        return this.original.isCompanionObject();
    }
    
    @Override
    public boolean isExpect() {
        return this.original.isExpect();
    }
    
    @Override
    public boolean isActual() {
        return this.original.isActual();
    }
    
    @Override
    public <R, D> R accept(final DeclarationDescriptorVisitor<R, D> visitor, final D data) {
        return visitor.visitClassDescriptor(this, data);
    }
    
    @NotNull
    @Override
    public MemberScope getUnsubstitutedInnerClassesScope() {
        final MemberScope unsubstitutedInnerClassesScope = this.original.getUnsubstitutedInnerClassesScope();
        if (unsubstitutedInnerClassesScope == null) {
            $$$reportNull$$$0(28);
        }
        return unsubstitutedInnerClassesScope;
    }
    
    @Nullable
    @Override
    public ClassConstructorDescriptor getUnsubstitutedPrimaryConstructor() {
        return this.original.getUnsubstitutedPrimaryConstructor();
    }
    
    @NotNull
    @Override
    public SourceElement getSource() {
        final SourceElement no_SOURCE = SourceElement.NO_SOURCE;
        if (no_SOURCE == null) {
            $$$reportNull$$$0(29);
        }
        return no_SOURCE;
    }
    
    @NotNull
    @Override
    public List<TypeParameterDescriptor> getDeclaredTypeParameters() {
        this.getSubstitutor();
        final List<TypeParameterDescriptor> declaredTypeParameters = this.declaredTypeParameters;
        if (declaredTypeParameters == null) {
            $$$reportNull$$$0(30);
        }
        return declaredTypeParameters;
    }
    
    @NotNull
    @Override
    public Collection<ClassDescriptor> getSealedSubclasses() {
        final Collection<ClassDescriptor> sealedSubclasses = this.original.getSealedSubclasses();
        if (sealedSubclasses == null) {
            $$$reportNull$$$0(31);
        }
        return sealedSubclasses;
    }
    
    @Nullable
    @Override
    public ValueClassRepresentation<SimpleType> getValueClassRepresentation() {
        final ValueClassRepresentation<SimpleType> representation = this.original.getValueClassRepresentation();
        if (representation == null) {
            return null;
        }
        return representation.mapUnderlyingType((Function1<? super SimpleType, ? extends SimpleType>)new Function1<SimpleType, SimpleType>() {
            @Override
            public SimpleType invoke(final SimpleType type) {
                return LazySubstitutingClassDescriptor.this.substituteSimpleType(type);
            }
        });
    }
    
    @Nullable
    private SimpleType substituteSimpleType(@Nullable final SimpleType type) {
        if (type == null || this.originalSubstitutor.isEmpty()) {
            return type;
        }
        final TypeSubstitutor substitutor = this.getSubstitutor();
        final KotlinType substitutedType = substitutor.substitute(type, Variance.INVARIANT);
        assert substitutedType instanceof SimpleType : "Substitution for SimpleType should also be a SimpleType, but it is " + substitutedType + "\nUnsubstituted: " + type;
        return (SimpleType)substitutedType;
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] args = new Object[switch (n) {
            default -> 2;
            case 2,  3,  5,  6,  8,  10,  13,  23 -> 3;
        }];
        switch (n) {
            default: {
                args[0] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/LazySubstitutingClassDescriptor";
                break;
            }
            case 2:
            case 8: {
                args[0] = "typeArguments";
                break;
            }
            case 3:
            case 6:
            case 13: {
                args[0] = "xyz.jpenilla.announcerplus.lib.kotlinTypeRefiner";
                break;
            }
            case 5:
            case 10: {
                args[0] = "typeSubstitution";
                break;
            }
            case 23: {
                args[0] = "substitutor";
                break;
            }
        }
        switch (n) {
            default: {
                args[1] = "getTypeConstructor";
                break;
            }
            case 2:
            case 3:
            case 5:
            case 6:
            case 8:
            case 10:
            case 13:
            case 23: {
                args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/LazySubstitutingClassDescriptor";
                break;
            }
            case 4:
            case 7:
            case 9:
            case 11: {
                args[1] = "getMemberScope";
                break;
            }
            case 12:
            case 14: {
                args[1] = "getUnsubstitutedMemberScope";
                break;
            }
            case 15: {
                args[1] = "getStaticScope";
                break;
            }
            case 16: {
                args[1] = "getDefaultType";
                break;
            }
            case 17: {
                args[1] = "getContextReceivers";
                break;
            }
            case 18: {
                args[1] = "getConstructors";
                break;
            }
            case 19: {
                args[1] = "getAnnotations";
                break;
            }
            case 20: {
                args[1] = "getName";
                break;
            }
            case 21: {
                args[1] = "getOriginal";
                break;
            }
            case 22: {
                args[1] = "getContainingDeclaration";
                break;
            }
            case 24: {
                args[1] = "substitute";
                break;
            }
            case 25: {
                args[1] = "getKind";
                break;
            }
            case 26: {
                args[1] = "getModality";
                break;
            }
            case 27: {
                args[1] = "getVisibility";
                break;
            }
            case 28: {
                args[1] = "getUnsubstitutedInnerClassesScope";
                break;
            }
            case 29: {
                args[1] = "getSource";
                break;
            }
            case 30: {
                args[1] = "getDeclaredTypeParameters";
                break;
            }
            case 31: {
                args[1] = "getSealedSubclasses";
                break;
            }
        }
        switch (n) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 8:
            case 10: {
                args[2] = "getMemberScope";
                break;
            }
            case 13: {
                args[2] = "getUnsubstitutedMemberScope";
                break;
            }
            case 23: {
                args[2] = "substitute";
                break;
            }
        }
        final String format2 = String.format(switch (n) {
            default -> "@NotNull method %s.%s must not return null";
            case 2,  3,  5,  6,  8,  10,  13,  23 -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        }, args);
        throw switch (n) {
            default -> new IllegalStateException(format2);
            case 2,  3,  5,  6,  8,  10,  13,  23 -> new IllegalArgumentException(format2);
        };
    }
}
