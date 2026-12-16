// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.Pair;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.util.OperatorChecks;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl.SimpleFunctionDescriptorImpl;

public class JavaMethodDescriptor extends SimpleFunctionDescriptorImpl implements JavaCallableMemberDescriptor
{
    public static final CallableDescriptor.UserDataKey<ValueParameterDescriptor> ORIGINAL_VALUE_PARAMETER_FOR_EXTENSION_RECEIVER;
    public static final CallableDescriptor.UserDataKey<Boolean> HAS_ERASED_VALUE_PARAMETERS;
    private ParameterNamesStatus parameterNamesStatus;
    private final boolean isForRecordComponent;
    
    protected JavaMethodDescriptor(@NotNull final DeclarationDescriptor containingDeclaration, @Nullable final SimpleFunctionDescriptor original, @NotNull final Annotations annotations, @NotNull final Name name, @NotNull final CallableMemberDescriptor.Kind kind, @NotNull final SourceElement source, final boolean isForRecordComponent) {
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
        this.parameterNamesStatus = null;
        this.isForRecordComponent = isForRecordComponent;
    }
    
    @NotNull
    public static JavaMethodDescriptor createJavaMethod(@NotNull final DeclarationDescriptor containingDeclaration, @NotNull final Annotations annotations, @NotNull final Name name, @NotNull final SourceElement source, final boolean isForRecordComponent) {
        if (containingDeclaration == null) {
            $$$reportNull$$$0(5);
        }
        if (annotations == null) {
            $$$reportNull$$$0(6);
        }
        if (name == null) {
            $$$reportNull$$$0(7);
        }
        if (source == null) {
            $$$reportNull$$$0(8);
        }
        return new JavaMethodDescriptor(containingDeclaration, null, annotations, name, CallableMemberDescriptor.Kind.DECLARATION, source, isForRecordComponent);
    }
    
    @NotNull
    @Override
    public SimpleFunctionDescriptorImpl initialize(@Nullable final ReceiverParameterDescriptor extensionReceiverParameter, @Nullable final ReceiverParameterDescriptor dispatchReceiverParameter, @NotNull final List<ReceiverParameterDescriptor> contextReceiverParameters, @NotNull final List<? extends TypeParameterDescriptor> typeParameters, @NotNull final List<ValueParameterDescriptor> unsubstitutedValueParameters, @Nullable final KotlinType unsubstitutedReturnType, @Nullable final Modality modality, @NotNull final DescriptorVisibility visibility, @Nullable final Map<? extends CallableDescriptor.UserDataKey<?>, ?> userData) {
        if (contextReceiverParameters == null) {
            $$$reportNull$$$0(9);
        }
        if (typeParameters == null) {
            $$$reportNull$$$0(10);
        }
        if (unsubstitutedValueParameters == null) {
            $$$reportNull$$$0(11);
        }
        if (visibility == null) {
            $$$reportNull$$$0(12);
        }
        final SimpleFunctionDescriptorImpl descriptor = super.initialize(extensionReceiverParameter, dispatchReceiverParameter, contextReceiverParameters, typeParameters, unsubstitutedValueParameters, unsubstitutedReturnType, modality, visibility, userData);
        this.setOperator(OperatorChecks.INSTANCE.check(descriptor).isSuccess());
        final SimpleFunctionDescriptorImpl simpleFunctionDescriptorImpl = descriptor;
        if (simpleFunctionDescriptorImpl == null) {
            $$$reportNull$$$0(13);
        }
        return simpleFunctionDescriptorImpl;
    }
    
    @Override
    public boolean hasStableParameterNames() {
        assert this.parameterNamesStatus != null : "Parameter names status was not set: " + this;
        return this.parameterNamesStatus.isStable;
    }
    
    @Override
    public boolean hasSynthesizedParameterNames() {
        assert this.parameterNamesStatus != null : "Parameter names status was not set: " + this;
        return this.parameterNamesStatus.isSynthesized;
    }
    
    public void setParameterNamesStatus(final boolean hasStableParameterNames, final boolean hasSynthesizedParameterNames) {
        this.parameterNamesStatus = ParameterNamesStatus.get(hasStableParameterNames, hasSynthesizedParameterNames);
    }
    
    @NotNull
    @Override
    protected JavaMethodDescriptor createSubstitutedCopy(@NotNull final DeclarationDescriptor newOwner, @Nullable final FunctionDescriptor original, @NotNull final CallableMemberDescriptor.Kind kind, @Nullable final Name newName, @NotNull final Annotations annotations, @NotNull final SourceElement source) {
        if (newOwner == null) {
            $$$reportNull$$$0(14);
        }
        if (kind == null) {
            $$$reportNull$$$0(15);
        }
        if (annotations == null) {
            $$$reportNull$$$0(16);
        }
        if (source == null) {
            $$$reportNull$$$0(17);
        }
        final JavaMethodDescriptor result = new JavaMethodDescriptor(newOwner, (SimpleFunctionDescriptor)original, annotations, (newName != null) ? newName : this.getName(), kind, source, this.isForRecordComponent);
        result.setParameterNamesStatus(this.hasStableParameterNames(), this.hasSynthesizedParameterNames());
        final JavaMethodDescriptor javaMethodDescriptor = result;
        if (javaMethodDescriptor == null) {
            $$$reportNull$$$0(18);
        }
        return javaMethodDescriptor;
    }
    
    @NotNull
    @Override
    public JavaMethodDescriptor enhance(@Nullable final KotlinType enhancedReceiverType, @NotNull final List<KotlinType> enhancedValueParameterTypes, @NotNull final KotlinType enhancedReturnType, @Nullable final Pair<CallableDescriptor.UserDataKey<?>, ?> additionalUserData) {
        if (enhancedValueParameterTypes == null) {
            $$$reportNull$$$0(19);
        }
        if (enhancedReturnType == null) {
            $$$reportNull$$$0(20);
        }
        final List<ValueParameterDescriptor> enhancedValueParameters = UtilKt.copyValueParameters(enhancedValueParameterTypes, this.getValueParameters(), this);
        final ReceiverParameterDescriptor enhancedReceiver = (enhancedReceiverType == null) ? null : DescriptorFactory.createExtensionReceiverParameterForCallable(this, enhancedReceiverType, Annotations.Companion.getEMPTY());
        final JavaMethodDescriptor enhancedMethod = (JavaMethodDescriptor)this.newCopyBuilder().setValueParameters(enhancedValueParameters).setReturnType(enhancedReturnType).setExtensionReceiverParameter(enhancedReceiver).setDropOriginalInContainingParts().setPreserveSourceElement().build();
        assert enhancedMethod != null : "null after substitution while enhancing " + this;
        if (additionalUserData != null) {
            enhancedMethod.putInUserDataMap(additionalUserData.getFirst(), additionalUserData.getSecond());
        }
        final JavaMethodDescriptor javaMethodDescriptor = enhancedMethod;
        if (javaMethodDescriptor == null) {
            $$$reportNull$$$0(21);
        }
        return javaMethodDescriptor;
    }
    
    static {
        ORIGINAL_VALUE_PARAMETER_FOR_EXTENSION_RECEIVER = new CallableDescriptor.UserDataKey<ValueParameterDescriptor>() {};
        HAS_ERASED_VALUE_PARAMETERS = new CallableDescriptor.UserDataKey<Boolean>() {};
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] args = new Object[switch (n) {
            default -> 3;
            case 13,  18,  21 -> 2;
        }];
        switch (n) {
            default: {
                args[0] = "containingDeclaration";
                break;
            }
            case 1:
            case 6:
            case 16: {
                args[0] = "annotations";
                break;
            }
            case 2:
            case 7: {
                args[0] = "name";
                break;
            }
            case 3:
            case 15: {
                args[0] = "kind";
                break;
            }
            case 4:
            case 8:
            case 17: {
                args[0] = "source";
                break;
            }
            case 9: {
                args[0] = "contextReceiverParameters";
                break;
            }
            case 10: {
                args[0] = "typeParameters";
                break;
            }
            case 11: {
                args[0] = "unsubstitutedValueParameters";
                break;
            }
            case 12: {
                args[0] = "visibility";
                break;
            }
            case 13:
            case 18:
            case 21: {
                args[0] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
                break;
            }
            case 14: {
                args[0] = "newOwner";
                break;
            }
            case 19: {
                args[0] = "enhancedValueParameterTypes";
                break;
            }
            case 20: {
                args[0] = "enhancedReturnType";
                break;
            }
        }
        switch (n) {
            default: {
                args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
                break;
            }
            case 13: {
                args[1] = "initialize";
                break;
            }
            case 18: {
                args[1] = "createSubstitutedCopy";
                break;
            }
            case 21: {
                args[1] = "enhance";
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
            case 8: {
                args[2] = "createJavaMethod";
                break;
            }
            case 9:
            case 10:
            case 11:
            case 12: {
                args[2] = "initialize";
                break;
            }
            case 13:
            case 18:
            case 21: {
                break;
            }
            case 14:
            case 15:
            case 16:
            case 17: {
                args[2] = "createSubstitutedCopy";
                break;
            }
            case 19:
            case 20: {
                args[2] = "enhance";
                break;
            }
        }
        final String format2 = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 13,  18,  21 -> "@NotNull method %s.%s must not return null";
        }, args);
        throw switch (n) {
            default -> new IllegalArgumentException(format2);
            case 13,  18,  21 -> new IllegalStateException(format2);
        };
    }
    
    private enum ParameterNamesStatus
    {
        NON_STABLE_DECLARED(false, false), 
        STABLE_DECLARED(true, false), 
        NON_STABLE_SYNTHESIZED(false, true), 
        STABLE_SYNTHESIZED(true, true);
        
        public final boolean isStable;
        public final boolean isSynthesized;
        
        private ParameterNamesStatus(final boolean isStable, final boolean isSynthesized) {
            this.isStable = isStable;
            this.isSynthesized = isSynthesized;
        }
        
        @NotNull
        public static ParameterNamesStatus get(final boolean stable, final boolean synthesized) {
            ParameterNamesStatus parameterNamesStatus2;
            final ParameterNamesStatus parameterNamesStatus = stable ? (synthesized ? (parameterNamesStatus2 = ParameterNamesStatus.STABLE_SYNTHESIZED) : (parameterNamesStatus2 = ParameterNamesStatus.STABLE_DECLARED)) : (synthesized ? (parameterNamesStatus2 = ParameterNamesStatus.NON_STABLE_SYNTHESIZED) : (parameterNamesStatus2 = ParameterNamesStatus.NON_STABLE_DECLARED));
            if (parameterNamesStatus2 == null) {
                $$$reportNull$$$0(0);
            }
            return parameterNamesStatus;
        }
        
        private static /* synthetic */ void $$$reportNull$$$0(final int n) {
            throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor$ParameterNamesStatus", "get"));
        }
    }
}
