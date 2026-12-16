// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotatedImpl;

public abstract class DeclarationDescriptorImpl extends AnnotatedImpl implements DeclarationDescriptor
{
    @NotNull
    private final Name name;
    
    public DeclarationDescriptorImpl(@NotNull final Annotations annotations, @NotNull final Name name) {
        if (annotations == null) {
            $$$reportNull$$$0(0);
        }
        if (name == null) {
            $$$reportNull$$$0(1);
        }
        super(annotations);
        this.name = name;
    }
    
    @NotNull
    @Override
    public Name getName() {
        final Name name = this.name;
        if (name == null) {
            $$$reportNull$$$0(2);
        }
        return name;
    }
    
    @NotNull
    @Override
    public DeclarationDescriptor getOriginal() {
        if (this == null) {
            $$$reportNull$$$0(3);
        }
        return this;
    }
    
    @Override
    public String toString() {
        return toString(this);
    }
    
    @NotNull
    public static String toString(@NotNull final DeclarationDescriptor descriptor) {
        if (descriptor == null) {
            $$$reportNull$$$0(4);
        }
        try {
            final String string = DescriptorRenderer.DEBUG_TEXT.render(descriptor) + "[" + descriptor.getClass().getSimpleName() + "@" + Integer.toHexString(System.identityHashCode(descriptor)) + "]";
            if (string == null) {
                $$$reportNull$$$0(5);
            }
            return string;
        }
        catch (final Throwable e) {
            final String string2 = descriptor.getClass().getSimpleName() + " " + descriptor.getName();
            if (string2 == null) {
                $$$reportNull$$$0(6);
            }
            return string2;
        }
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] args = new Object[switch (n) {
            default -> 3;
            case 2,  3,  5,  6 -> 2;
        }];
        switch (n) {
            default: {
                args[0] = "annotations";
                break;
            }
            case 1: {
                args[0] = "name";
                break;
            }
            case 2:
            case 3:
            case 5:
            case 6: {
                args[0] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorImpl";
                break;
            }
            case 4: {
                args[0] = "descriptor";
                break;
            }
        }
        switch (n) {
            default: {
                args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorImpl";
                break;
            }
            case 2: {
                args[1] = "getName";
                break;
            }
            case 3: {
                args[1] = "getOriginal";
                break;
            }
            case 5:
            case 6: {
                args[1] = "toString";
                break;
            }
        }
        switch (n) {
            default: {
                args[2] = "<init>";
                break;
            }
            case 2:
            case 3:
            case 5:
            case 6: {
                break;
            }
            case 4: {
                args[2] = "toString";
                break;
            }
        }
        final String format2 = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 2,  3,  5,  6 -> "@NotNull method %s.%s must not return null";
        }, args);
        throw switch (n) {
            default -> new IllegalArgumentException(format2);
            case 2,  3,  5,  6 -> new IllegalStateException(format2);
        };
    }
}
