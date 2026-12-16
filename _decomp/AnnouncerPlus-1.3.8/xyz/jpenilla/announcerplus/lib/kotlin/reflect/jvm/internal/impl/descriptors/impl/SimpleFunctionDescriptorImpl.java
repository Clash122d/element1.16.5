// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource;
import java.util.LinkedHashMap;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;

public class SimpleFunctionDescriptorImpl extends FunctionDescriptorImpl implements SimpleFunctionDescriptor
{
    protected SimpleFunctionDescriptorImpl(@NotNull final DeclarationDescriptor containingDeclaration, @Nullable final SimpleFunctionDescriptor original, @NotNull final Annotations annotations, @NotNull final Name name, @NotNull final CallableMemberDescriptor.Kind kind, @NotNull final SourceElement source) {
        if (containingDeclaration == null) {
            $$$reportNull$$$0(0);
        }
        if (annotations == null) {
            $$$reportNull$$$0(1);
        }
        if (name == null) {
            $$$reportNull$$$0(2);
        }
        if (kind == null) {
            $$$reportNull$$$0(3);
        }
        if (source == null) {
            $$$reportNull$$$0(4);
        }
        super(containingDeclaration, original, annotations, name, kind, source);
    }
    
    @NotNull
    public static SimpleFunctionDescriptorImpl create(@NotNull final DeclarationDescriptor containingDeclaration, @NotNull final Annotations annotations, @NotNull final Name name, @NotNull final CallableMemberDescriptor.Kind kind, @NotNull final SourceElement source) {
        if (containingDeclaration == null) {
            $$$reportNull$$$0(5);
        }
        if (annotations == null) {
            $$$reportNull$$$0(6);
        }
        if (name == null) {
            $$$reportNull$$$0(7);
        }
        if (kind == null) {
            $$$reportNull$$$0(8);
        }
        if (source == null) {
            $$$reportNull$$$0(9);
        }
        return new SimpleFunctionDescriptorImpl(containingDeclaration, null, annotations, name, kind, source);
    }
    
    @NotNull
    @Override
    public SimpleFunctionDescriptorImpl initialize(@Nullable final ReceiverParameterDescriptor extensionReceiverParameter, @Nullable final ReceiverParameterDescriptor dispatchReceiverParameter, @NotNull final List<ReceiverParameterDescriptor> contextReceiverParameters, @NotNull final List<? extends TypeParameterDescriptor> typeParameters, @NotNull final List<ValueParameterDescriptor> unsubstitutedValueParameters, @Nullable final KotlinType unsubstitutedReturnType, @Nullable final Modality modality, @NotNull final DescriptorVisibility visibility) {
        if (contextReceiverParameters == null) {
            $$$reportNull$$$0(14);
        }
        if (typeParameters == null) {
            $$$reportNull$$$0(15);
        }
        if (unsubstitutedValueParameters == null) {
            $$$reportNull$$$0(16);
        }
        if (visibility == null) {
            $$$reportNull$$$0(17);
        }
        final SimpleFunctionDescriptorImpl initialize = this.initialize(extensionReceiverParameter, dispatchReceiverParameter, contextReceiverParameters, typeParameters, unsubstitutedValueParameters, unsubstitutedReturnType, modality, visibility, null);
        if (initialize == null) {
            $$$reportNull$$$0(18);
        }
        return initialize;
    }
    
    @NotNull
    public SimpleFunctionDescriptorImpl initialize(@Nullable final ReceiverParameterDescriptor extensionReceiverParameter, @Nullable final ReceiverParameterDescriptor dispatchReceiverParameter, @NotNull final List<ReceiverParameterDescriptor> contextReceiverParameters, @NotNull final List<? extends TypeParameterDescriptor> typeParameters, @NotNull final List<ValueParameterDescriptor> unsubstitutedValueParameters, @Nullable final KotlinType unsubstitutedReturnType, @Nullable final Modality modality, @NotNull final DescriptorVisibility visibility, @Nullable final Map<? extends CallableDescriptor.UserDataKey<?>, ?> userData) {
        if (contextReceiverParameters == null) {
            $$$reportNull$$$0(19);
        }
        if (typeParameters == null) {
            $$$reportNull$$$0(20);
        }
        if (unsubstitutedValueParameters == null) {
            $$$reportNull$$$0(21);
        }
        if (visibility == null) {
            $$$reportNull$$$0(22);
        }
        super.initialize(extensionReceiverParameter, dispatchReceiverParameter, contextReceiverParameters, typeParameters, unsubstitutedValueParameters, unsubstitutedReturnType, modality, visibility);
        if (userData != null && !userData.isEmpty()) {
            this.userDataMap = new LinkedHashMap<CallableDescriptor.UserDataKey<?>, Object>(userData);
        }
        if (this == null) {
            $$$reportNull$$$0(23);
        }
        return this;
    }
    
    @NotNull
    @Override
    public SimpleFunctionDescriptor getOriginal() {
        final SimpleFunctionDescriptor simpleFunctionDescriptor = (SimpleFunctionDescriptor)super.getOriginal();
        if (simpleFunctionDescriptor == null) {
            $$$reportNull$$$0(24);
        }
        return simpleFunctionDescriptor;
    }
    
    @NotNull
    @Override
    protected FunctionDescriptorImpl createSubstitutedCopy(@NotNull final DeclarationDescriptor newOwner, @Nullable final FunctionDescriptor original, @NotNull final CallableMemberDescriptor.Kind kind, @Nullable final Name newName, @NotNull final Annotations annotations, @NotNull final SourceElement source) {
        if (newOwner == null) {
            $$$reportNull$$$0(25);
        }
        if (kind == null) {
            $$$reportNull$$$0(26);
        }
        if (annotations == null) {
            $$$reportNull$$$0(27);
        }
        if (source == null) {
            $$$reportNull$$$0(28);
        }
        return new SimpleFunctionDescriptorImpl(newOwner, (SimpleFunctionDescriptor)original, annotations, (newName != null) ? newName : this.getName(), kind, source);
    }
    
    @NotNull
    @Override
    public SimpleFunctionDescriptor copy(final DeclarationDescriptor newOwner, final Modality modality, final DescriptorVisibility visibility, final CallableMemberDescriptor.Kind kind, final boolean copyOverrides) {
        final SimpleFunctionDescriptor simpleFunctionDescriptor = (SimpleFunctionDescriptor)super.copy(newOwner, modality, visibility, kind, copyOverrides);
        if (simpleFunctionDescriptor == null) {
            $$$reportNull$$$0(29);
        }
        return simpleFunctionDescriptor;
    }
    
    @NotNull
    @Override
    public FunctionDescriptor.CopyBuilder<? extends SimpleFunctionDescriptor> newCopyBuilder() {
        final FunctionDescriptor.CopyBuilder<? extends FunctionDescriptor> copyBuilder = super.newCopyBuilder();
        if (copyBuilder == null) {
            $$$reportNull$$$0(30);
        }
        return (FunctionDescriptor.CopyBuilder<? extends SimpleFunctionDescriptor>)copyBuilder;
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] args = new Object[switch (n) {
            default -> 3;
            case 13,  18,  23,  24,  29,  30 -> 2;
        }];
        switch (n) {
            default: {
                args[0] = "containingDeclaration";
                break;
            }
            case 1:
            case 6:
            case 27: {
                args[0] = "annotations";
                break;
            }
            case 2:
            case 7: {
                args[0] = "name";
                break;
            }
            case 3:
            case 8:
            case 26: {
                args[0] = "kind";
                break;
            }
            case 4:
            case 9:
            case 28: {
                args[0] = "source";
                break;
            }
            case 10:
            case 15:
            case 20: {
                args[0] = "typeParameters";
                break;
            }
            case 11:
            case 16:
            case 21: {
                args[0] = "unsubstitutedValueParameters";
                break;
            }
            case 12:
            case 17:
            case 22: {
                args[0] = "visibility";
                break;
            }
            case 13:
            case 18:
            case 23:
            case 24:
            case 29:
            case 30: {
                args[0] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl";
                break;
            }
            case 14:
            case 19: {
                args[0] = "contextReceiverParameters";
                break;
            }
            case 25: {
                args[0] = "newOwner";
                break;
            }
        }
        switch (n) {
            default: {
                args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl";
                break;
            }
            case 13:
            case 18:
            case 23: {
                args[1] = "initialize";
                break;
            }
            case 24: {
                args[1] = "getOriginal";
                break;
            }
            case 29: {
                args[1] = "copy";
                break;
            }
            case 30: {
                args[1] = "newCopyBuilder";
                break;
            }
        }
        switch (n) {
            default: {
                args[2] = "<init>";
                break;
            }
            case 5:
            case 6:
            case 7:
            case 8:
            case 9: {
                args[2] = "create";
                break;
            }
            case 10:
            case 11:
            case 12:
            case 14:
            case 15:
            case 16:
            case 17:
            case 19:
            case 20:
            case 21:
            case 22: {
                args[2] = "initialize";
                break;
            }
            case 13:
            case 18:
            case 23:
            case 24:
            case 29:
            case 30: {
                break;
            }
            case 25:
            case 26:
            case 27:
            case 28: {
                args[2] = "createSubstitutedCopy";
                break;
            }
        }
        final String format2 = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 13,  18,  23,  24,  29,  30 -> "@NotNull method %s.%s must not return null";
        }, args);
        throw switch (n) {
            default -> new IllegalArgumentException(format2);
            case 13,  18,  23,  24,  29,  30 -> new IllegalStateException(format2);
        };
    }
}
