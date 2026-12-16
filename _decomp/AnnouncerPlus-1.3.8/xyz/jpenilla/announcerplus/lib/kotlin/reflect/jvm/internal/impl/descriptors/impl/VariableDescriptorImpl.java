// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorNonRoot;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import java.util.Collection;
import java.util.Collections;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;

public abstract class VariableDescriptorImpl extends DeclarationDescriptorNonRootImpl implements VariableDescriptor
{
    protected KotlinType outType;
    
    public VariableDescriptorImpl(@NotNull final DeclarationDescriptor containingDeclaration, @NotNull final Annotations annotations, @NotNull final Name name, @Nullable final KotlinType outType, @NotNull final SourceElement source) {
        if (containingDeclaration == null) {
            $$$reportNull$$$0(0);
        }
        if (annotations == null) {
            $$$reportNull$$$0(1);
        }
        if (name == null) {
            $$$reportNull$$$0(2);
        }
        if (source == null) {
            $$$reportNull$$$0(3);
        }
        super(containingDeclaration, annotations, name, source);
        this.outType = outType;
    }
    
    @NotNull
    @Override
    public KotlinType getType() {
        final KotlinType outType = this.outType;
        if (outType == null) {
            $$$reportNull$$$0(4);
        }
        return outType;
    }
    
    public void setOutType(final KotlinType outType) {
        assert !(!TypeUtilsKt.shouldBeUpdated(this.outType));
        this.outType = outType;
    }
    
    @NotNull
    @Override
    public VariableDescriptor getOriginal() {
        final VariableDescriptor variableDescriptor = (VariableDescriptor)super.getOriginal();
        if (variableDescriptor == null) {
            $$$reportNull$$$0(5);
        }
        return variableDescriptor;
    }
    
    @NotNull
    @Override
    public List<ValueParameterDescriptor> getValueParameters() {
        final List<Object> emptyList = (List<Object>)Collections.emptyList();
        if (emptyList == null) {
            $$$reportNull$$$0(6);
        }
        return (List<ValueParameterDescriptor>)emptyList;
    }
    
    @Override
    public boolean hasSynthesizedParameterNames() {
        return false;
    }
    
    @NotNull
    @Override
    public Collection<? extends CallableDescriptor> getOverriddenDescriptors() {
        final Set<Object> emptySet = Collections.emptySet();
        if (emptySet == null) {
            $$$reportNull$$$0(7);
        }
        return (Collection<? extends CallableDescriptor>)emptySet;
    }
    
    @NotNull
    @Override
    public List<TypeParameterDescriptor> getTypeParameters() {
        final List<Object> emptyList = (List<Object>)Collections.emptyList();
        if (emptyList == null) {
            $$$reportNull$$$0(8);
        }
        return (List<TypeParameterDescriptor>)emptyList;
    }
    
    @NotNull
    @Override
    public List<ReceiverParameterDescriptor> getContextReceiverParameters() {
        final List<Object> emptyList = (List<Object>)Collections.emptyList();
        if (emptyList == null) {
            $$$reportNull$$$0(9);
        }
        return (List<ReceiverParameterDescriptor>)emptyList;
    }
    
    @Override
    public ReceiverParameterDescriptor getExtensionReceiverParameter() {
        return null;
    }
    
    @Override
    public ReceiverParameterDescriptor getDispatchReceiverParameter() {
        return null;
    }
    
    @NotNull
    @Override
    public KotlinType getReturnType() {
        final KotlinType type = this.getType();
        if (type == null) {
            $$$reportNull$$$0(10);
        }
        return type;
    }
    
    @Override
    public boolean isConst() {
        return false;
    }
    
    @Nullable
    @Override
    public <V> V getUserData(final CallableDescriptor.UserDataKey<V> key) {
        return null;
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] args = new Object[switch (n) {
            default -> 3;
            case 4,  5,  6,  7,  8,  9,  10 -> 2;
        }];
        switch (n) {
            default: {
                args[0] = "containingDeclaration";
                break;
            }
            case 1: {
                args[0] = "annotations";
                break;
            }
            case 2: {
                args[0] = "name";
                break;
            }
            case 3: {
                args[0] = "source";
                break;
            }
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10: {
                args[0] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorImpl";
                break;
            }
        }
        switch (n) {
            default: {
                args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorImpl";
                break;
            }
            case 4: {
                args[1] = "getType";
                break;
            }
            case 5: {
                args[1] = "getOriginal";
                break;
            }
            case 6: {
                args[1] = "getValueParameters";
                break;
            }
            case 7: {
                args[1] = "getOverriddenDescriptors";
                break;
            }
            case 8: {
                args[1] = "getTypeParameters";
                break;
            }
            case 9: {
                args[1] = "getContextReceiverParameters";
                break;
            }
            case 10: {
                args[1] = "getReturnType";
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
            case 6:
            case 7:
            case 8:
            case 9:
            case 10: {
                break;
            }
        }
        final String format2 = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 4,  5,  6,  7,  8,  9,  10 -> "@NotNull method %s.%s must not return null";
        }, args);
        throw switch (n) {
            default -> new IllegalArgumentException(format2);
            case 4,  5,  6,  7,  8,  9,  10 -> new IllegalStateException(format2);
        };
    }
}
