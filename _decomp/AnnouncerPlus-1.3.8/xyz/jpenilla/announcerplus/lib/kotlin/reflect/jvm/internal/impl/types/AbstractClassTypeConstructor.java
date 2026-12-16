// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import org.jetbrains.annotations.Nullable;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.utils.SmartList;
import java.util.Collections;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.StorageManager;

public abstract class AbstractClassTypeConstructor extends AbstractTypeConstructor
{
    public AbstractClassTypeConstructor(@NotNull final StorageManager storageManager) {
        if (storageManager == null) {
            $$$reportNull$$$0(0);
        }
        super(storageManager);
    }
    
    @NotNull
    @Override
    public abstract ClassDescriptor getDeclarationDescriptor();
    
    @NotNull
    @Override
    public KotlinBuiltIns getBuiltIns() {
        final KotlinBuiltIns builtIns = DescriptorUtilsKt.getBuiltIns(this.getDeclarationDescriptor());
        if (builtIns == null) {
            $$$reportNull$$$0(1);
        }
        return builtIns;
    }
    
    @Override
    protected boolean isSameClassifier(@NotNull final ClassifierDescriptor classifier) {
        if (classifier == null) {
            $$$reportNull$$$0(2);
        }
        return classifier instanceof ClassDescriptor && this.areFqNamesEqual(this.getDeclarationDescriptor(), classifier);
    }
    
    @NotNull
    @Override
    protected Collection<KotlinType> getAdditionalNeighboursInSupertypeGraph(final boolean useCompanions) {
        final DeclarationDescriptor containingDeclaration = this.getDeclarationDescriptor().getContainingDeclaration();
        if (!(containingDeclaration instanceof ClassDescriptor)) {
            final List<Object> emptyList = Collections.emptyList();
            if (emptyList == null) {
                $$$reportNull$$$0(3);
            }
            return (Collection<KotlinType>)emptyList;
        }
        final Collection<KotlinType> additionalNeighbours = new SmartList<KotlinType>();
        final ClassDescriptor containingClassDescriptor = (ClassDescriptor)containingDeclaration;
        additionalNeighbours.add(containingClassDescriptor.getDefaultType());
        final ClassDescriptor companion = containingClassDescriptor.getCompanionObjectDescriptor();
        if (useCompanions && companion != null) {
            additionalNeighbours.add(companion.getDefaultType());
        }
        final Collection<KotlinType> collection = additionalNeighbours;
        if (collection == null) {
            $$$reportNull$$$0(4);
        }
        return collection;
    }
    
    @Nullable
    @Override
    protected KotlinType defaultSupertypeIfEmpty() {
        if (KotlinBuiltIns.isSpecialClassWithNoSupertypes(this.getDeclarationDescriptor())) {
            return null;
        }
        return this.getBuiltIns().getAnyType();
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] args = new Object[switch (n) {
            default -> 3;
            case 1,  3,  4 -> 2;
        }];
        switch (n) {
            default: {
                args[0] = "storageManager";
                break;
            }
            case 1:
            case 3:
            case 4: {
                args[0] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor";
                break;
            }
            case 2: {
                args[0] = "classifier";
                break;
            }
        }
        switch (n) {
            default: {
                args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor";
                break;
            }
            case 1: {
                args[1] = "getBuiltIns";
                break;
            }
            case 3:
            case 4: {
                args[1] = "getAdditionalNeighboursInSupertypeGraph";
                break;
            }
        }
        switch (n) {
            default: {
                args[2] = "<init>";
                break;
            }
            case 1:
            case 3:
            case 4: {
                break;
            }
            case 2: {
                args[2] = "isSameClassifier";
                break;
            }
        }
        final String format2 = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 1,  3,  4 -> "@NotNull method %s.%s must not return null";
        }, args);
        throw switch (n) {
            default -> new IllegalArgumentException(format2);
            case 1,  3,  4 -> new IllegalStateException(format2);
        };
    }
}
