// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.SpecialNames;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;

public class ReceiverParameterDescriptorImpl extends AbstractReceiverParameterDescriptor
{
    private final DeclarationDescriptor containingDeclaration;
    private ReceiverValue value;
    
    public ReceiverParameterDescriptorImpl(@NotNull final DeclarationDescriptor containingDeclaration, @NotNull final ReceiverValue value, @NotNull final Annotations annotations) {
        if (containingDeclaration == null) {
            $$$reportNull$$$0(0);
        }
        if (value == null) {
            $$$reportNull$$$0(1);
        }
        if (annotations == null) {
            $$$reportNull$$$0(2);
        }
        this(containingDeclaration, value, annotations, SpecialNames.THIS);
    }
    
    public ReceiverParameterDescriptorImpl(@NotNull final DeclarationDescriptor containingDeclaration, @NotNull final ReceiverValue value, @NotNull final Annotations annotations, @NotNull final Name name) {
        if (containingDeclaration == null) {
            $$$reportNull$$$0(3);
        }
        if (value == null) {
            $$$reportNull$$$0(4);
        }
        if (annotations == null) {
            $$$reportNull$$$0(5);
        }
        if (name == null) {
            $$$reportNull$$$0(6);
        }
        super(annotations, name);
        this.containingDeclaration = containingDeclaration;
        this.value = value;
    }
    
    @NotNull
    @Override
    public ReceiverValue getValue() {
        final ReceiverValue value = this.value;
        if (value == null) {
            $$$reportNull$$$0(7);
        }
        return value;
    }
    
    @NotNull
    @Override
    public DeclarationDescriptor getContainingDeclaration() {
        final DeclarationDescriptor containingDeclaration = this.containingDeclaration;
        if (containingDeclaration == null) {
            $$$reportNull$$$0(8);
        }
        return containingDeclaration;
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] args = new Object[switch (n) {
            default -> 3;
            case 7,  8 -> 2;
        }];
        switch (n) {
            default: {
                args[0] = "containingDeclaration";
                break;
            }
            case 1:
            case 4: {
                args[0] = "value";
                break;
            }
            case 2:
            case 5: {
                args[0] = "annotations";
                break;
            }
            case 6: {
                args[0] = "name";
                break;
            }
            case 7:
            case 8: {
                args[0] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
                break;
            }
            case 9: {
                args[0] = "newOwner";
                break;
            }
            case 10: {
                args[0] = "outType";
                break;
            }
        }
        switch (n) {
            default: {
                args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
                break;
            }
            case 7: {
                args[1] = "getValue";
                break;
            }
            case 8: {
                args[1] = "getContainingDeclaration";
                break;
            }
        }
        switch (n) {
            default: {
                args[2] = "<init>";
                break;
            }
            case 7:
            case 8: {
                break;
            }
            case 9: {
                args[2] = "copy";
                break;
            }
            case 10: {
                args[2] = "setOutType";
                break;
            }
        }
        final String format2 = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 7,  8 -> "@NotNull method %s.%s must not return null";
        }, args);
        throw switch (n) {
            default -> new IllegalArgumentException(format2);
            case 7,  8 -> new IllegalStateException(format2);
        };
    }
}
