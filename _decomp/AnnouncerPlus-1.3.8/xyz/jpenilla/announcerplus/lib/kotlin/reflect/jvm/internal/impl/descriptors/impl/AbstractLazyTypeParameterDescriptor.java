// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.Variance;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.StorageManager;

public abstract class AbstractLazyTypeParameterDescriptor extends AbstractTypeParameterDescriptor
{
    public AbstractLazyTypeParameterDescriptor(@NotNull final StorageManager storageManager, @NotNull final DeclarationDescriptor containingDeclaration, @NotNull final Annotations annotations, @NotNull final Name name, @NotNull final Variance variance, final boolean isReified, final int index, @NotNull final SourceElement source, @NotNull final SupertypeLoopChecker supertypeLoopChecker) {
        if (storageManager == null) {
            $$$reportNull$$$0(0);
        }
        if (containingDeclaration == null) {
            $$$reportNull$$$0(1);
        }
        if (annotations == null) {
            $$$reportNull$$$0(2);
        }
        if (name == null) {
            $$$reportNull$$$0(3);
        }
        if (variance == null) {
            $$$reportNull$$$0(4);
        }
        if (source == null) {
            $$$reportNull$$$0(5);
        }
        if (supertypeLoopChecker == null) {
            $$$reportNull$$$0(6);
        }
        super(storageManager, containingDeclaration, annotations, name, variance, isReified, index, source, supertypeLoopChecker);
    }
    
    @Override
    public String toString() {
        return String.format("%s%s%s", this.isReified() ? "reified " : "", (this.getVariance() == Variance.INVARIANT) ? "" : (this.getVariance() + " "), this.getName());
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final String format = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        final Object[] args = new Object[3];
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
                args[0] = "annotations";
                break;
            }
            case 3: {
                args[0] = "name";
                break;
            }
            case 4: {
                args[0] = "variance";
                break;
            }
            case 5: {
                args[0] = "source";
                break;
            }
            case 6: {
                args[0] = "supertypeLoopChecker";
                break;
            }
        }
        args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractLazyTypeParameterDescriptor";
        args[2] = "<init>";
        throw new IllegalArgumentException(String.format(format, args));
    }
}
