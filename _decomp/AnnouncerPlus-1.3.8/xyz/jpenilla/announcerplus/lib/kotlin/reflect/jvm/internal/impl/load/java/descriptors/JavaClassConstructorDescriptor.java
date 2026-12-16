// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.Pair;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassConstructorDescriptorImpl;

public class JavaClassConstructorDescriptor extends ClassConstructorDescriptorImpl implements JavaCallableMemberDescriptor
{
    private Boolean hasStableParameterNames;
    private Boolean hasSynthesizedParameterNames;
    
    protected JavaClassConstructorDescriptor(@NotNull final ClassDescriptor containingDeclaration, @Nullable final JavaClassConstructorDescriptor original, @NotNull final Annotations annotations, final boolean isPrimary, @NotNull final CallableMemberDescriptor.Kind kind, @NotNull final SourceElement source) {
        if (containingDeclaration == null) {
            $$$reportNull$$$0(0);
        }
        if (annotations == null) {
            $$$reportNull$$$0(1);
        }
        if (kind == null) {
            $$$reportNull$$$0(2);
        }
        if (source == null) {
            $$$reportNull$$$0(3);
        }
        super(containingDeclaration, original, annotations, isPrimary, kind, source);
        this.hasStableParameterNames = null;
        this.hasSynthesizedParameterNames = null;
    }
    
    @NotNull
    public static JavaClassConstructorDescriptor createJavaConstructor(@NotNull final ClassDescriptor containingDeclaration, @NotNull final Annotations annotations, final boolean isPrimary, @NotNull final SourceElement source) {
        if (containingDeclaration == null) {
            $$$reportNull$$$0(4);
        }
        if (annotations == null) {
            $$$reportNull$$$0(5);
        }
        if (source == null) {
            $$$reportNull$$$0(6);
        }
        return new JavaClassConstructorDescriptor(containingDeclaration, null, annotations, isPrimary, CallableMemberDescriptor.Kind.DECLARATION, source);
    }
    
    @Override
    public boolean hasStableParameterNames() {
        assert this.hasStableParameterNames != null : "hasStableParameterNames was not set: " + this;
        return this.hasStableParameterNames;
    }
    
    @Override
    public void setHasStableParameterNames(final boolean hasStableParameterNames) {
        this.hasStableParameterNames = hasStableParameterNames;
    }
    
    @Override
    public boolean hasSynthesizedParameterNames() {
        assert this.hasSynthesizedParameterNames != null : "hasSynthesizedParameterNames was not set: " + this;
        return this.hasSynthesizedParameterNames;
    }
    
    @Override
    public void setHasSynthesizedParameterNames(final boolean hasSynthesizedParameterNames) {
        this.hasSynthesizedParameterNames = hasSynthesizedParameterNames;
    }
    
    @NotNull
    @Override
    protected JavaClassConstructorDescriptor createSubstitutedCopy(@NotNull final DeclarationDescriptor newOwner, @Nullable final FunctionDescriptor original, @NotNull final CallableMemberDescriptor.Kind kind, @Nullable final Name newName, @NotNull final Annotations annotations, @NotNull final SourceElement source) {
        if (newOwner == null) {
            $$$reportNull$$$0(7);
        }
        if (kind == null) {
            $$$reportNull$$$0(8);
        }
        if (annotations == null) {
            $$$reportNull$$$0(9);
        }
        if (source == null) {
            $$$reportNull$$$0(10);
        }
        if (kind != CallableMemberDescriptor.Kind.DECLARATION && kind != CallableMemberDescriptor.Kind.SYNTHESIZED) {
            throw new IllegalStateException("Attempt at creating a constructor that is not a declaration: \ncopy from: " + this + "\nnewOwner: " + newOwner + "\nkind: " + kind);
        }
        assert newName == null : "Attempt to rename constructor: " + this;
        final JavaClassConstructorDescriptor result = this.createDescriptor((ClassDescriptor)newOwner, (JavaClassConstructorDescriptor)original, kind, source, annotations);
        result.setHasStableParameterNames(this.hasStableParameterNames());
        result.setHasSynthesizedParameterNames(this.hasSynthesizedParameterNames());
        final JavaClassConstructorDescriptor javaClassConstructorDescriptor = result;
        if (javaClassConstructorDescriptor == null) {
            $$$reportNull$$$0(11);
        }
        return javaClassConstructorDescriptor;
    }
    
    @NotNull
    protected JavaClassConstructorDescriptor createDescriptor(@NotNull final ClassDescriptor newOwner, @Nullable final JavaClassConstructorDescriptor original, @NotNull final CallableMemberDescriptor.Kind kind, @NotNull final SourceElement sourceElement, @NotNull final Annotations annotations) {
        if (newOwner == null) {
            $$$reportNull$$$0(12);
        }
        if (kind == null) {
            $$$reportNull$$$0(13);
        }
        if (sourceElement == null) {
            $$$reportNull$$$0(14);
        }
        if (annotations == null) {
            $$$reportNull$$$0(15);
        }
        return new JavaClassConstructorDescriptor(newOwner, original, annotations, this.isPrimary, kind, sourceElement);
    }
    
    @NotNull
    @Override
    public JavaClassConstructorDescriptor enhance(@Nullable final KotlinType enhancedReceiverType, @NotNull final List<KotlinType> enhancedValueParameterTypes, @NotNull final KotlinType enhancedReturnType, @Nullable final Pair<CallableDescriptor.UserDataKey<?>, ?> additionalUserData) {
        if (enhancedValueParameterTypes == null) {
            $$$reportNull$$$0(16);
        }
        if (enhancedReturnType == null) {
            $$$reportNull$$$0(17);
        }
        final JavaClassConstructorDescriptor enhanced = this.createSubstitutedCopy(this.getContainingDeclaration(), null, this.getKind(), null, this.getAnnotations(), this.getSource());
        final ReceiverParameterDescriptor enhancedReceiver = (enhancedReceiverType == null) ? null : DescriptorFactory.createExtensionReceiverParameterForCallable(enhanced, enhancedReceiverType, Annotations.Companion.getEMPTY());
        enhanced.initialize(enhancedReceiver, this.getDispatchReceiverParameter(), CollectionsKt__CollectionsKt.emptyList(), this.getTypeParameters(), UtilKt.copyValueParameters(enhancedValueParameterTypes, this.getValueParameters(), enhanced), enhancedReturnType, this.getModality(), this.getVisibility());
        if (additionalUserData != null) {
            enhanced.putInUserDataMap(additionalUserData.getFirst(), additionalUserData.getSecond());
        }
        final JavaClassConstructorDescriptor javaClassConstructorDescriptor = enhanced;
        if (javaClassConstructorDescriptor == null) {
            $$$reportNull$$$0(18);
        }
        return javaClassConstructorDescriptor;
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] args = new Object[switch (n) {
            default -> 3;
            case 11,  18 -> 2;
        }];
        switch (n) {
            default: {
                args[0] = "containingDeclaration";
                break;
            }
            case 1:
            case 5:
            case 9:
            case 15: {
                args[0] = "annotations";
                break;
            }
            case 2:
            case 8:
            case 13: {
                args[0] = "kind";
                break;
            }
            case 3:
            case 6:
            case 10: {
                args[0] = "source";
                break;
            }
            case 7:
            case 12: {
                args[0] = "newOwner";
                break;
            }
            case 11:
            case 18: {
                args[0] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
                break;
            }
            case 14: {
                args[0] = "sourceElement";
                break;
            }
            case 16: {
                args[0] = "enhancedValueParameterTypes";
                break;
            }
            case 17: {
                args[0] = "enhancedReturnType";
                break;
            }
        }
        switch (n) {
            default: {
                args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
                break;
            }
            case 11: {
                args[1] = "createSubstitutedCopy";
                break;
            }
            case 18: {
                args[1] = "enhance";
                break;
            }
        }
        switch (n) {
            default: {
                args[2] = "<init>";
                break;
            }
            case 4:
            case 5:
            case 6: {
                args[2] = "createJavaConstructor";
                break;
            }
            case 7:
            case 8:
            case 9:
            case 10: {
                args[2] = "createSubstitutedCopy";
                break;
            }
            case 11:
            case 18: {
                break;
            }
            case 12:
            case 13:
            case 14:
            case 15: {
                args[2] = "createDescriptor";
                break;
            }
            case 16:
            case 17: {
                args[2] = "enhance";
                break;
            }
        }
        final String format2 = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 11,  18 -> "@NotNull method %s.%s must not return null";
        }, args);
        throw switch (n) {
            default -> new IllegalArgumentException(format2);
            case 11,  18 -> new IllegalStateException(format2);
        };
    }
}
