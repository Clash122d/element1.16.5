// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorNonRoot;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import java.util.Collections;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.TransientReceiver;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.Variance;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.SpecialNames;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;

public abstract class AbstractReceiverParameterDescriptor extends DeclarationDescriptorImpl implements ReceiverParameterDescriptor
{
    public AbstractReceiverParameterDescriptor(@NotNull final Annotations annotations) {
        if (annotations == null) {
            $$$reportNull$$$0(0);
        }
        super(annotations, SpecialNames.THIS);
    }
    
    public AbstractReceiverParameterDescriptor(@NotNull final Annotations annotations, @NotNull final Name name) {
        if (annotations == null) {
            $$$reportNull$$$0(1);
        }
        if (name == null) {
            $$$reportNull$$$0(2);
        }
        super(annotations, name);
    }
    
    @Nullable
    @Override
    public ReceiverParameterDescriptor substitute(@NotNull final TypeSubstitutor substitutor) {
        if (substitutor == null) {
            $$$reportNull$$$0(3);
        }
        if (substitutor.isEmpty()) {
            return this;
        }
        KotlinType substitutedType;
        if (this.getContainingDeclaration() instanceof ClassDescriptor) {
            substitutedType = substitutor.substitute(this.getType(), Variance.OUT_VARIANCE);
        }
        else {
            substitutedType = substitutor.substitute(this.getType(), Variance.INVARIANT);
        }
        if (substitutedType == null) {
            return null;
        }
        if (substitutedType == this.getType()) {
            return this;
        }
        return new ReceiverParameterDescriptorImpl(this.getContainingDeclaration(), new TransientReceiver(substitutedType), this.getAnnotations());
    }
    
    @Override
    public <R, D> R accept(final DeclarationDescriptorVisitor<R, D> visitor, final D data) {
        return visitor.visitReceiverParameterDescriptor(this, data);
    }
    
    @NotNull
    @Override
    public List<ReceiverParameterDescriptor> getContextReceiverParameters() {
        final List<Object> emptyList = (List<Object>)Collections.emptyList();
        if (emptyList == null) {
            $$$reportNull$$$0(4);
        }
        return (List<ReceiverParameterDescriptor>)emptyList;
    }
    
    @Nullable
    @Override
    public ReceiverParameterDescriptor getExtensionReceiverParameter() {
        return null;
    }
    
    @Nullable
    @Override
    public ReceiverParameterDescriptor getDispatchReceiverParameter() {
        return null;
    }
    
    @NotNull
    @Override
    public List<TypeParameterDescriptor> getTypeParameters() {
        final List<Object> emptyList = (List<Object>)Collections.emptyList();
        if (emptyList == null) {
            $$$reportNull$$$0(5);
        }
        return (List<TypeParameterDescriptor>)emptyList;
    }
    
    @Nullable
    @Override
    public KotlinType getReturnType() {
        return this.getType();
    }
    
    @NotNull
    @Override
    public KotlinType getType() {
        final KotlinType type = this.getValue().getType();
        if (type == null) {
            $$$reportNull$$$0(6);
        }
        return type;
    }
    
    @NotNull
    @Override
    public List<ValueParameterDescriptor> getValueParameters() {
        final List<Object> emptyList = (List<Object>)Collections.emptyList();
        if (emptyList == null) {
            $$$reportNull$$$0(7);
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
            $$$reportNull$$$0(8);
        }
        return (Collection<? extends CallableDescriptor>)emptySet;
    }
    
    @NotNull
    @Override
    public DescriptorVisibility getVisibility() {
        final DescriptorVisibility local = DescriptorVisibilities.LOCAL;
        if (local == null) {
            $$$reportNull$$$0(9);
        }
        return local;
    }
    
    @NotNull
    @Override
    public ParameterDescriptor getOriginal() {
        if (this == null) {
            $$$reportNull$$$0(10);
        }
        return this;
    }
    
    @NotNull
    @Override
    public SourceElement getSource() {
        final SourceElement no_SOURCE = SourceElement.NO_SOURCE;
        if (no_SOURCE == null) {
            $$$reportNull$$$0(11);
        }
        return no_SOURCE;
    }
    
    @Nullable
    @Override
    public <V> V getUserData(final CallableDescriptor.UserDataKey<V> key) {
        return null;
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] args = new Object[switch (n) {
            default -> 3;
            case 4,  5,  6,  7,  8,  9,  10,  11 -> 2;
        }];
        switch (n) {
            default: {
                args[0] = "annotations";
                break;
            }
            case 2: {
                args[0] = "name";
                break;
            }
            case 3: {
                args[0] = "substitutor";
                break;
            }
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11: {
                args[0] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
                break;
            }
        }
        switch (n) {
            default: {
                args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
                break;
            }
            case 4: {
                args[1] = "getContextReceiverParameters";
                break;
            }
            case 5: {
                args[1] = "getTypeParameters";
                break;
            }
            case 6: {
                args[1] = "getType";
                break;
            }
            case 7: {
                args[1] = "getValueParameters";
                break;
            }
            case 8: {
                args[1] = "getOverriddenDescriptors";
                break;
            }
            case 9: {
                args[1] = "getVisibility";
                break;
            }
            case 10: {
                args[1] = "getOriginal";
                break;
            }
            case 11: {
                args[1] = "getSource";
                break;
            }
        }
        switch (n) {
            default: {
                args[2] = "<init>";
                break;
            }
            case 3: {
                args[2] = "substitute";
                break;
            }
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11: {
                break;
            }
        }
        final String format2 = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 4,  5,  6,  7,  8,  9,  10,  11 -> "@NotNull method %s.%s must not return null";
        }, args);
        throw switch (n) {
            default -> new IllegalArgumentException(format2);
            case 4,  5,  6,  7,  8,  9,  10,  11 -> new IllegalStateException(format2);
        };
    }
}
