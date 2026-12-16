// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;

public abstract class ClassDescriptorBase extends AbstractClassDescriptor
{
    private final DeclarationDescriptor containingDeclaration;
    private final SourceElement source;
    private final boolean isExternal;
    
    protected ClassDescriptorBase(@NotNull final StorageManager storageManager, @NotNull final DeclarationDescriptor containingDeclaration, @NotNull final Name name, @NotNull final SourceElement source, final boolean isExternal) {
        if (storageManager == null) {
            $$$reportNull$$$0(0);
        }
        if (containingDeclaration == null) {
            $$$reportNull$$$0(1);
        }
        if (name == null) {
            $$$reportNull$$$0(2);
        }
        if (source == null) {
            $$$reportNull$$$0(3);
        }
        super(storageManager, name);
        this.containingDeclaration = containingDeclaration;
        this.source = source;
        this.isExternal = isExternal;
    }
    
    @Override
    public boolean isExternal() {
        return this.isExternal;
    }
    
    @NotNull
    @Override
    public DeclarationDescriptor getContainingDeclaration() {
        final DeclarationDescriptor containingDeclaration = this.containingDeclaration;
        if (containingDeclaration == null) {
            $$$reportNull$$$0(4);
        }
        return containingDeclaration;
    }
    
    @NotNull
    @Override
    public SourceElement getSource() {
        final SourceElement source = this.source;
        if (source == null) {
            $$$reportNull$$$0(5);
        }
        return source;
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] args = new Object[switch (n) {
            default -> 3;
            case 4,  5 -> 2;
        }];
        switch (n) {
            default: {
                args[0] = "storageManager";
                break;
            }
            case 1: {
                args[0] = "containingDeclaration";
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
            case 5: {
                args[0] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
                break;
            }
        }
        switch (n) {
            default: {
                args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
                break;
            }
            case 4: {
                args[1] = "getContainingDeclaration";
                break;
            }
            case 5: {
                args[1] = "getSource";
                break;
            }
        }
        switch (n) {
            default: {
                args[2] = "<init>";
                break;
            }
            case 4:
            case 5: {
                break;
            }
        }
        final String format2 = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 4,  5 -> "@NotNull method %s.%s must not return null";
        }, args);
        throw switch (n) {
            default -> new IllegalArgumentException(format2);
            case 4,  5 -> new IllegalStateException(format2);
        };
    }
}
