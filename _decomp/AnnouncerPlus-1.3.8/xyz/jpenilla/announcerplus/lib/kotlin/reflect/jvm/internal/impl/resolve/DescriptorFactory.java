// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ContextClassReceiver;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.NameUtils;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ContextReceiver;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl.ReceiverParameterDescriptorImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ExtensionReceiver;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.Variance;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import java.util.Collections;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl.SimpleFunctionDescriptorImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassConstructorDescriptorImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyGetterDescriptorImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertySetterDescriptorImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;

public class DescriptorFactory
{
    @NotNull
    public static PropertySetterDescriptorImpl createDefaultSetter(@NotNull final PropertyDescriptor propertyDescriptor, @NotNull final Annotations annotations, @NotNull final Annotations parameterAnnotations) {
        if (propertyDescriptor == null) {
            $$$reportNull$$$0(0);
        }
        if (annotations == null) {
            $$$reportNull$$$0(1);
        }
        if (parameterAnnotations == null) {
            $$$reportNull$$$0(2);
        }
        return createSetter(propertyDescriptor, annotations, parameterAnnotations, true, false, false, propertyDescriptor.getSource());
    }
    
    @NotNull
    public static PropertySetterDescriptorImpl createSetter(@NotNull final PropertyDescriptor propertyDescriptor, @NotNull final Annotations annotations, @NotNull final Annotations parameterAnnotations, final boolean isDefault, final boolean isExternal, final boolean isInline, @NotNull final SourceElement sourceElement) {
        if (propertyDescriptor == null) {
            $$$reportNull$$$0(3);
        }
        if (annotations == null) {
            $$$reportNull$$$0(4);
        }
        if (parameterAnnotations == null) {
            $$$reportNull$$$0(5);
        }
        if (sourceElement == null) {
            $$$reportNull$$$0(6);
        }
        return createSetter(propertyDescriptor, annotations, parameterAnnotations, isDefault, isExternal, isInline, propertyDescriptor.getVisibility(), sourceElement);
    }
    
    @NotNull
    public static PropertySetterDescriptorImpl createSetter(@NotNull final PropertyDescriptor propertyDescriptor, @NotNull final Annotations annotations, @NotNull final Annotations parameterAnnotations, final boolean isDefault, final boolean isExternal, final boolean isInline, @NotNull final DescriptorVisibility visibility, @NotNull final SourceElement sourceElement) {
        if (propertyDescriptor == null) {
            $$$reportNull$$$0(7);
        }
        if (annotations == null) {
            $$$reportNull$$$0(8);
        }
        if (parameterAnnotations == null) {
            $$$reportNull$$$0(9);
        }
        if (visibility == null) {
            $$$reportNull$$$0(10);
        }
        if (sourceElement == null) {
            $$$reportNull$$$0(11);
        }
        final PropertySetterDescriptorImpl setterDescriptor = new PropertySetterDescriptorImpl(propertyDescriptor, annotations, propertyDescriptor.getModality(), visibility, isDefault, isExternal, isInline, CallableMemberDescriptor.Kind.DECLARATION, null, sourceElement);
        final ValueParameterDescriptorImpl parameter = PropertySetterDescriptorImpl.createSetterParameter(setterDescriptor, propertyDescriptor.getType(), parameterAnnotations);
        setterDescriptor.initialize(parameter);
        final PropertySetterDescriptorImpl propertySetterDescriptorImpl = setterDescriptor;
        if (propertySetterDescriptorImpl == null) {
            $$$reportNull$$$0(12);
        }
        return propertySetterDescriptorImpl;
    }
    
    @NotNull
    public static PropertyGetterDescriptorImpl createDefaultGetter(@NotNull final PropertyDescriptor propertyDescriptor, @NotNull final Annotations annotations) {
        if (propertyDescriptor == null) {
            $$$reportNull$$$0(13);
        }
        if (annotations == null) {
            $$$reportNull$$$0(14);
        }
        return createGetter(propertyDescriptor, annotations, true, false, false);
    }
    
    @NotNull
    public static PropertyGetterDescriptorImpl createGetter(@NotNull final PropertyDescriptor propertyDescriptor, @NotNull final Annotations annotations, final boolean isDefault, final boolean isExternal, final boolean isInline) {
        if (propertyDescriptor == null) {
            $$$reportNull$$$0(15);
        }
        if (annotations == null) {
            $$$reportNull$$$0(16);
        }
        return createGetter(propertyDescriptor, annotations, isDefault, isExternal, isInline, propertyDescriptor.getSource());
    }
    
    @NotNull
    public static PropertyGetterDescriptorImpl createGetter(@NotNull final PropertyDescriptor propertyDescriptor, @NotNull final Annotations annotations, final boolean isDefault, final boolean isExternal, final boolean isInline, @NotNull final SourceElement sourceElement) {
        if (propertyDescriptor == null) {
            $$$reportNull$$$0(17);
        }
        if (annotations == null) {
            $$$reportNull$$$0(18);
        }
        if (sourceElement == null) {
            $$$reportNull$$$0(19);
        }
        return new PropertyGetterDescriptorImpl(propertyDescriptor, annotations, propertyDescriptor.getModality(), propertyDescriptor.getVisibility(), isDefault, isExternal, isInline, CallableMemberDescriptor.Kind.DECLARATION, null, sourceElement);
    }
    
    @NotNull
    public static ClassConstructorDescriptorImpl createPrimaryConstructorForObject(@NotNull final ClassDescriptor containingClass, @NotNull final SourceElement source) {
        if (containingClass == null) {
            $$$reportNull$$$0(20);
        }
        if (source == null) {
            $$$reportNull$$$0(21);
        }
        return new DefaultClassConstructorDescriptor(containingClass, source, false);
    }
    
    @NotNull
    public static SimpleFunctionDescriptor createEnumValuesMethod(@NotNull final ClassDescriptor enumClass) {
        if (enumClass == null) {
            $$$reportNull$$$0(22);
        }
        final SimpleFunctionDescriptorImpl values = SimpleFunctionDescriptorImpl.create(enumClass, Annotations.Companion.getEMPTY(), StandardNames.ENUM_VALUES, CallableMemberDescriptor.Kind.SYNTHESIZED, enumClass.getSource());
        final SimpleFunctionDescriptorImpl initialize = values.initialize(null, null, Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), DescriptorUtilsKt.getBuiltIns(enumClass).getArrayType(Variance.INVARIANT, enumClass.getDefaultType()), Modality.FINAL, DescriptorVisibilities.PUBLIC);
        if (initialize == null) {
            $$$reportNull$$$0(23);
        }
        return initialize;
    }
    
    @NotNull
    public static SimpleFunctionDescriptor createEnumValueOfMethod(@NotNull final ClassDescriptor enumClass) {
        if (enumClass == null) {
            $$$reportNull$$$0(24);
        }
        final SimpleFunctionDescriptorImpl valueOf = SimpleFunctionDescriptorImpl.create(enumClass, Annotations.Companion.getEMPTY(), StandardNames.ENUM_VALUE_OF, CallableMemberDescriptor.Kind.SYNTHESIZED, enumClass.getSource());
        final ValueParameterDescriptor parameterDescriptor = new ValueParameterDescriptorImpl(valueOf, null, 0, Annotations.Companion.getEMPTY(), Name.identifier("value"), DescriptorUtilsKt.getBuiltIns(enumClass).getStringType(), false, false, false, null, enumClass.getSource());
        final SimpleFunctionDescriptorImpl initialize = valueOf.initialize(null, null, Collections.emptyList(), Collections.emptyList(), Collections.singletonList(parameterDescriptor), enumClass.getDefaultType(), Modality.FINAL, DescriptorVisibilities.PUBLIC);
        if (initialize == null) {
            $$$reportNull$$$0(25);
        }
        return initialize;
    }
    
    @Nullable
    public static PropertyDescriptor createEnumEntriesProperty(@NotNull final ClassDescriptor enumClass) {
        if (enumClass == null) {
            $$$reportNull$$$0(26);
        }
        final ModuleDescriptor module = DescriptorUtils.getContainingModule(enumClass);
        final StdlibClassFinder stdlibClassFinder = StdlibClassFinderKt.getStdlibClassFinder(module);
        final ClassDescriptor enumEntriesClass = stdlibClassFinder.findEnumEntriesClass(module);
        if (enumEntriesClass == null) {
            return null;
        }
        final PropertyDescriptorImpl entries = PropertyDescriptorImpl.create(enumClass, Annotations.Companion.getEMPTY(), Modality.FINAL, DescriptorVisibilities.PUBLIC, false, StandardNames.ENUM_ENTRIES, CallableMemberDescriptor.Kind.SYNTHESIZED, enumClass.getSource(), false, false, false, false, false, false);
        final PropertyGetterDescriptorImpl getter = new PropertyGetterDescriptorImpl(entries, Annotations.Companion.getEMPTY(), Modality.FINAL, DescriptorVisibilities.PUBLIC, false, false, false, CallableMemberDescriptor.Kind.SYNTHESIZED, null, enumClass.getSource());
        entries.initialize(getter, null);
        entries.setType(KotlinTypeFactory.simpleType(TypeAttributes.Companion.getEmpty(), enumEntriesClass.getTypeConstructor(), Collections.singletonList(new TypeProjectionImpl(enumClass.getDefaultType())), false), Collections.emptyList(), null, null, Collections.emptyList());
        getter.initialize(entries.getReturnType());
        return entries;
    }
    
    public static boolean isEnumValuesMethod(@NotNull final FunctionDescriptor descriptor) {
        if (descriptor == null) {
            $$$reportNull$$$0(27);
        }
        return descriptor.getName().equals(StandardNames.ENUM_VALUES) && isEnumSpecialMethod(descriptor);
    }
    
    public static boolean isEnumValueOfMethod(@NotNull final FunctionDescriptor descriptor) {
        if (descriptor == null) {
            $$$reportNull$$$0(28);
        }
        return descriptor.getName().equals(StandardNames.ENUM_VALUE_OF) && isEnumSpecialMethod(descriptor);
    }
    
    private static boolean isEnumSpecialMethod(@NotNull final FunctionDescriptor descriptor) {
        if (descriptor == null) {
            $$$reportNull$$$0(29);
        }
        return descriptor.getKind() == CallableMemberDescriptor.Kind.SYNTHESIZED && DescriptorUtils.isEnumClass(descriptor.getContainingDeclaration());
    }
    
    @Nullable
    public static ReceiverParameterDescriptor createExtensionReceiverParameterForCallable(@NotNull final CallableDescriptor owner, @Nullable final KotlinType receiverParameterType, @NotNull final Annotations annotations) {
        if (owner == null) {
            $$$reportNull$$$0(30);
        }
        if (annotations == null) {
            $$$reportNull$$$0(31);
        }
        return (receiverParameterType == null) ? null : new ReceiverParameterDescriptorImpl(owner, new ExtensionReceiver(owner, receiverParameterType, null), annotations);
    }
    
    @Nullable
    public static ReceiverParameterDescriptor createContextReceiverParameterForCallable(@NotNull final CallableDescriptor owner, @Nullable final KotlinType receiverParameterType, @Nullable final Name customLabelName, @NotNull final Annotations annotations, final int index) {
        if (owner == null) {
            $$$reportNull$$$0(32);
        }
        if (annotations == null) {
            $$$reportNull$$$0(33);
        }
        return (receiverParameterType == null) ? null : new ReceiverParameterDescriptorImpl(owner, new ContextReceiver(owner, receiverParameterType, customLabelName, null), annotations, NameUtils.contextReceiverName(index));
    }
    
    @Nullable
    public static ReceiverParameterDescriptor createContextReceiverParameterForClass(@NotNull final ClassDescriptor owner, @Nullable final KotlinType receiverParameterType, @Nullable final Name customLabelName, @NotNull final Annotations annotations, final int index) {
        if (owner == null) {
            $$$reportNull$$$0(34);
        }
        if (annotations == null) {
            $$$reportNull$$$0(35);
        }
        return (receiverParameterType == null) ? null : new ReceiverParameterDescriptorImpl(owner, new ContextClassReceiver(owner, receiverParameterType, customLabelName, null), annotations, NameUtils.contextReceiverName(index));
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] args = new Object[switch (n) {
            default -> 3;
            case 12,  23,  25 -> 2;
        }];
        switch (n) {
            default: {
                args[0] = "propertyDescriptor";
                break;
            }
            case 1:
            case 4:
            case 8:
            case 14:
            case 16:
            case 18:
            case 31:
            case 33:
            case 35: {
                args[0] = "annotations";
                break;
            }
            case 2:
            case 5:
            case 9: {
                args[0] = "parameterAnnotations";
                break;
            }
            case 6:
            case 11:
            case 19: {
                args[0] = "sourceElement";
                break;
            }
            case 10: {
                args[0] = "visibility";
                break;
            }
            case 12:
            case 23:
            case 25: {
                args[0] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
                break;
            }
            case 20: {
                args[0] = "containingClass";
                break;
            }
            case 21: {
                args[0] = "source";
                break;
            }
            case 22:
            case 24:
            case 26: {
                args[0] = "enumClass";
                break;
            }
            case 27:
            case 28:
            case 29: {
                args[0] = "descriptor";
                break;
            }
            case 30:
            case 32:
            case 34: {
                args[0] = "owner";
                break;
            }
        }
        switch (n) {
            default: {
                args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
                break;
            }
            case 12: {
                args[1] = "createSetter";
                break;
            }
            case 23: {
                args[1] = "createEnumValuesMethod";
                break;
            }
            case 25: {
                args[1] = "createEnumValueOfMethod";
                break;
            }
        }
        switch (n) {
            default: {
                args[2] = "createDefaultSetter";
                break;
            }
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11: {
                args[2] = "createSetter";
                break;
            }
            case 12:
            case 23:
            case 25: {
                break;
            }
            case 13:
            case 14: {
                args[2] = "createDefaultGetter";
                break;
            }
            case 15:
            case 16:
            case 17:
            case 18:
            case 19: {
                args[2] = "createGetter";
                break;
            }
            case 20:
            case 21: {
                args[2] = "createPrimaryConstructorForObject";
                break;
            }
            case 22: {
                args[2] = "createEnumValuesMethod";
                break;
            }
            case 24: {
                args[2] = "createEnumValueOfMethod";
                break;
            }
            case 26: {
                args[2] = "createEnumEntriesProperty";
                break;
            }
            case 27: {
                args[2] = "isEnumValuesMethod";
                break;
            }
            case 28: {
                args[2] = "isEnumValueOfMethod";
                break;
            }
            case 29: {
                args[2] = "isEnumSpecialMethod";
                break;
            }
            case 30:
            case 31: {
                args[2] = "createExtensionReceiverParameterForCallable";
                break;
            }
            case 32:
            case 33: {
                args[2] = "createContextReceiverParameterForCallable";
                break;
            }
            case 34:
            case 35: {
                args[2] = "createContextReceiverParameterForClass";
                break;
            }
        }
        final String format2 = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 12,  23,  25 -> "@NotNull method %s.%s must not return null";
        }, args);
        throw switch (n) {
            default -> new IllegalArgumentException(format2);
            case 12,  23,  25 -> new IllegalStateException(format2);
        };
    }
    
    private static class DefaultClassConstructorDescriptor extends ClassConstructorDescriptorImpl
    {
        public DefaultClassConstructorDescriptor(@NotNull final ClassDescriptor containingClass, @NotNull final SourceElement source, final boolean freedomForSealedInterfacesSupported) {
            if (containingClass == null) {
                $$$reportNull$$$0(0);
            }
            if (source == null) {
                $$$reportNull$$$0(1);
            }
            super(containingClass, null, Annotations.Companion.getEMPTY(), true, CallableMemberDescriptor.Kind.DECLARATION, source);
            this.initialize(Collections.emptyList(), DescriptorUtils.getDefaultConstructorVisibility(containingClass, freedomForSealedInterfacesSupported));
        }
        
        private static /* synthetic */ void $$$reportNull$$$0(final int n) {
            final String format = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            final Object[] args = new Object[3];
            switch (n) {
                default: {
                    args[0] = "containingClass";
                    break;
                }
                case 1: {
                    args[0] = "source";
                    break;
                }
            }
            args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory$DefaultClassConstructorDescriptor";
            args[2] = "<init>";
            throw new IllegalArgumentException(String.format(format, args));
        }
    }
}
