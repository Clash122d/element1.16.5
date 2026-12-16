// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.SimpleType;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;

public interface ClassDescriptor extends ClassOrPackageFragmentDescriptor, ClassifierDescriptorWithTypeParameters
{
    @NotNull
    MemberScope getMemberScope(@NotNull final TypeSubstitution p0);
    
    @NotNull
    MemberScope getUnsubstitutedMemberScope();
    
    @NotNull
    MemberScope getUnsubstitutedInnerClassesScope();
    
    @NotNull
    MemberScope getStaticScope();
    
    @NotNull
    Collection<ClassConstructorDescriptor> getConstructors();
    
    @NotNull
    DeclarationDescriptor getContainingDeclaration();
    
    @NotNull
    SimpleType getDefaultType();
    
    @Nullable
    ClassDescriptor getCompanionObjectDescriptor();
    
    @NotNull
    ClassKind getKind();
    
    @NotNull
    Modality getModality();
    
    @NotNull
    DescriptorVisibility getVisibility();
    
    boolean isCompanionObject();
    
    boolean isData();
    
    boolean isInline();
    
    boolean isFun();
    
    boolean isValue();
    
    @NotNull
    ReceiverParameterDescriptor getThisAsReceiverParameter();
    
    @NotNull
    List<ReceiverParameterDescriptor> getContextReceivers();
    
    @Nullable
    ClassConstructorDescriptor getUnsubstitutedPrimaryConstructor();
    
    @NotNull
    List<TypeParameterDescriptor> getDeclaredTypeParameters();
    
    @NotNull
    Collection<ClassDescriptor> getSealedSubclasses();
    
    @Nullable
    ValueClassRepresentation<SimpleType> getValueClassRepresentation();
    
    @NotNull
    ClassDescriptor getOriginal();
}
