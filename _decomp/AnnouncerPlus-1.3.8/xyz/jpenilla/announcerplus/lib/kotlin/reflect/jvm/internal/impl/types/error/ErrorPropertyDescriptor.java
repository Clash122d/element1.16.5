// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.error;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorNonRoot;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.FieldDescriptor;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PropertyAccessorDescriptor;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;

public final class ErrorPropertyDescriptor implements PropertyDescriptor
{
    private final /* synthetic */ PropertyDescriptorImpl $$delegate_0;
    
    public ErrorPropertyDescriptor() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokespecial   java/lang/Object.<init>:()V
        //     4: aload_0         /* this */
        //     5: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/error/ErrorUtils.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/error/ErrorUtils;
        //     8: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/error/ErrorUtils.getErrorClass:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/error/ErrorClassDescriptor;
        //    11: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //    14: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations$Companion;
        //    17: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations$Companion.getEMPTY:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //    20: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/Modality.OPEN:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/Modality;
        //    23: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities.PUBLIC:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibility;
        //    26: iconst_1       
        //    27: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/error/ErrorEntity.ERROR_PROPERTY:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/error/ErrorEntity;
        //    30: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/error/ErrorEntity.getDebugText:()Ljava/lang/String;
        //    33: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name.special:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //    36: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor$Kind.DECLARATION:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor$Kind;
        //    39: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SourceElement.NO_SOURCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SourceElement;
        //    42: iconst_0       
        //    43: iconst_0       
        //    44: iconst_0       
        //    45: iconst_0       
        //    46: iconst_0       
        //    47: iconst_0       
        //    48: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl.create:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/Modality;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibility;ZLxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor$Kind;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SourceElement;ZZZZZZ)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl;
        //    51: astore_1       
        //    52: aload_1        
        //    53: astore_2       
        //    54: astore          4
        //    56: iconst_0       
        //    57: istore_3       
        //    58: aload_2         /* $this$__delegate_0_u24lambda_u240 */
        //    59: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/error/ErrorUtils.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/error/ErrorUtils;
        //    62: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/error/ErrorUtils.getErrorPropertyType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    65: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //    68: aconst_null    
        //    69: aconst_null    
        //    70: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //    73: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl.setType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;Ljava/util/List;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;Ljava/util/List;)V
        //    76: nop            
        //    77: aload           4
        //    79: aload_1        
        //    80: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/error/ErrorPropertyDescriptor.$$delegate_0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl;
        //    83: return         
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public List<PropertyAccessorDescriptor> getAccessors() {
        final List<PropertyAccessorDescriptor> accessors = this.$$delegate_0.getAccessors();
        Intrinsics.checkNotNullExpressionValue(accessors, "getAccessors(...)");
        return accessors;
    }
    
    @NotNull
    @Override
    public PropertyDescriptor getOriginal() {
        final PropertyDescriptor original = this.$$delegate_0.getOriginal();
        Intrinsics.checkNotNullExpressionValue(original, "getOriginal(...)");
        return original;
    }
    
    @NotNull
    @Override
    public Collection<? extends PropertyDescriptor> getOverriddenDescriptors() {
        final Collection<? extends PropertyDescriptor> overriddenDescriptors = this.$$delegate_0.getOverriddenDescriptors();
        Intrinsics.checkNotNullExpressionValue(overriddenDescriptors, "getOverriddenDescriptors(...)");
        return overriddenDescriptors;
    }
    
    @Nullable
    @Override
    public FieldDescriptor getBackingField() {
        return this.$$delegate_0.getBackingField();
    }
    
    @Nullable
    @Override
    public FieldDescriptor getDelegateField() {
        return this.$$delegate_0.getDelegateField();
    }
    
    @Override
    public PropertyDescriptor substitute(@NotNull final TypeSubstitutor substitutor) {
        Intrinsics.checkNotNullParameter(substitutor, "substitutor");
        return this.$$delegate_0.substitute(substitutor);
    }
    
    @Override
    public boolean isVar() {
        return this.$$delegate_0.isVar();
    }
    
    @Nullable
    @Override
    public ConstantValue<?> getCompileTimeInitializer() {
        return this.$$delegate_0.getCompileTimeInitializer();
    }
    
    @Override
    public boolean isConst() {
        return this.$$delegate_0.isConst();
    }
    
    @Override
    public boolean isLateInit() {
        return this.$$delegate_0.isLateInit();
    }
    
    @NotNull
    @Override
    public KotlinType getType() {
        final KotlinType type = this.$$delegate_0.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        return type;
    }
    
    @NotNull
    @Override
    public DeclarationDescriptor getContainingDeclaration() {
        final DeclarationDescriptor containingDeclaration = this.$$delegate_0.getContainingDeclaration();
        Intrinsics.checkNotNullExpressionValue(containingDeclaration, "getContainingDeclaration(...)");
        return containingDeclaration;
    }
    
    @NotNull
    @Override
    public List<ReceiverParameterDescriptor> getContextReceiverParameters() {
        final List<ReceiverParameterDescriptor> contextReceiverParameters = this.$$delegate_0.getContextReceiverParameters();
        Intrinsics.checkNotNullExpressionValue(contextReceiverParameters, "getContextReceiverParameters(...)");
        return contextReceiverParameters;
    }
    
    @Nullable
    @Override
    public ReceiverParameterDescriptor getExtensionReceiverParameter() {
        return this.$$delegate_0.getExtensionReceiverParameter();
    }
    
    @Nullable
    @Override
    public ReceiverParameterDescriptor getDispatchReceiverParameter() {
        return this.$$delegate_0.getDispatchReceiverParameter();
    }
    
    @NotNull
    @Override
    public List<TypeParameterDescriptor> getTypeParameters() {
        final List<TypeParameterDescriptor> typeParameters = this.$$delegate_0.getTypeParameters();
        Intrinsics.checkNotNullExpressionValue(typeParameters, "getTypeParameters(...)");
        return typeParameters;
    }
    
    @Nullable
    @Override
    public KotlinType getReturnType() {
        return this.$$delegate_0.getReturnType();
    }
    
    @NotNull
    @Override
    public List<ValueParameterDescriptor> getValueParameters() {
        final List<ValueParameterDescriptor> valueParameters = this.$$delegate_0.getValueParameters();
        Intrinsics.checkNotNullExpressionValue(valueParameters, "getValueParameters(...)");
        return valueParameters;
    }
    
    @Override
    public boolean hasSynthesizedParameterNames() {
        return this.$$delegate_0.hasSynthesizedParameterNames();
    }
    
    @Nullable
    @Override
    public <V> V getUserData(final CallableDescriptor.UserDataKey<V> key) {
        return this.$$delegate_0.getUserData(key);
    }
    
    @NotNull
    @Override
    public DescriptorVisibility getVisibility() {
        final DescriptorVisibility visibility = this.$$delegate_0.getVisibility();
        Intrinsics.checkNotNullExpressionValue(visibility, "getVisibility(...)");
        return visibility;
    }
    
    @Override
    public <R, D> R accept(final DeclarationDescriptorVisitor<R, D> visitor, final D data) {
        return this.$$delegate_0.accept(visitor, data);
    }
    
    @NotNull
    @Override
    public Name getName() {
        final Name name = this.$$delegate_0.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }
    
    @NotNull
    @Override
    public SourceElement getSource() {
        final SourceElement source = this.$$delegate_0.getSource();
        Intrinsics.checkNotNullExpressionValue(source, "getSource(...)");
        return source;
    }
    
    @Override
    public void setOverriddenDescriptors(@NotNull final Collection<? extends CallableMemberDescriptor> overriddenDescriptors) {
        Intrinsics.checkNotNullParameter(overriddenDescriptors, "overriddenDescriptors");
        this.$$delegate_0.setOverriddenDescriptors(overriddenDescriptors);
    }
    
    @NotNull
    @Override
    public CallableMemberDescriptor.Kind getKind() {
        final CallableMemberDescriptor.Kind kind = this.$$delegate_0.getKind();
        Intrinsics.checkNotNullExpressionValue(kind, "getKind(...)");
        return kind;
    }
    
    @NotNull
    @Override
    public CallableMemberDescriptor copy(final DeclarationDescriptor newOwner, final Modality modality, final DescriptorVisibility visibility, final CallableMemberDescriptor.Kind kind, final boolean copyOverrides) {
        final PropertyDescriptor copy = this.$$delegate_0.copy(newOwner, modality, visibility, kind, copyOverrides);
        Intrinsics.checkNotNullExpressionValue(copy, "copy(...)");
        return copy;
    }
    
    @NotNull
    @Override
    public Modality getModality() {
        final Modality modality = this.$$delegate_0.getModality();
        Intrinsics.checkNotNullExpressionValue(modality, "getModality(...)");
        return modality;
    }
    
    @Override
    public boolean isExpect() {
        return this.$$delegate_0.isExpect();
    }
    
    @Override
    public boolean isActual() {
        return this.$$delegate_0.isActual();
    }
    
    @Override
    public boolean isExternal() {
        return this.$$delegate_0.isExternal();
    }
    
    @Nullable
    @Override
    public PropertyGetterDescriptor getGetter() {
        return this.$$delegate_0.getGetter();
    }
    
    @Nullable
    @Override
    public PropertySetterDescriptor getSetter() {
        return this.$$delegate_0.getSetter();
    }
    
    @Override
    public boolean isDelegated() {
        return this.$$delegate_0.isDelegated();
    }
    
    @NotNull
    @Override
    public Annotations getAnnotations() {
        final Annotations annotations = this.$$delegate_0.getAnnotations();
        Intrinsics.checkNotNullExpressionValue(annotations, "<get-annotations>(...)");
        return annotations;
    }
}
