// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl.TypeParameterDescriptorImpl;
import java.util.HashMap;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import java.util.List;

public class DescriptorSubstitutor
{
    @NotNull
    public static TypeSubstitutor substituteTypeParameters(@NotNull final List<TypeParameterDescriptor> typeParameters, @NotNull final TypeSubstitution originalSubstitution, @NotNull final DeclarationDescriptor newContainingDeclaration, @NotNull final List<TypeParameterDescriptor> result) {
        if (typeParameters == null) {
            $$$reportNull$$$0(0);
        }
        if (originalSubstitution == null) {
            $$$reportNull$$$0(1);
        }
        if (newContainingDeclaration == null) {
            $$$reportNull$$$0(2);
        }
        if (result == null) {
            $$$reportNull$$$0(3);
        }
        final TypeSubstitutor substitutor = substituteTypeParameters(typeParameters, originalSubstitution, newContainingDeclaration, result, null);
        if (substitutor == null) {
            throw new AssertionError((Object)"Substitution failed");
        }
        final TypeSubstitutor typeSubstitutor = substitutor;
        if (typeSubstitutor == null) {
            $$$reportNull$$$0(4);
        }
        return typeSubstitutor;
    }
    
    @Nullable
    public static TypeSubstitutor substituteTypeParameters(@NotNull final List<TypeParameterDescriptor> typeParameters, @NotNull final TypeSubstitution originalSubstitution, @NotNull final DeclarationDescriptor newContainingDeclaration, @NotNull final List<TypeParameterDescriptor> result, @Nullable final boolean[] wereChanges) {
        if (typeParameters == null) {
            $$$reportNull$$$0(5);
        }
        if (originalSubstitution == null) {
            $$$reportNull$$$0(6);
        }
        if (newContainingDeclaration == null) {
            $$$reportNull$$$0(7);
        }
        if (result == null) {
            $$$reportNull$$$0(8);
        }
        final Map<TypeConstructor, TypeProjection> mutableSubstitutionMap = new HashMap<TypeConstructor, TypeProjection>();
        final Map<TypeParameterDescriptor, TypeParameterDescriptorImpl> substitutedMap = new HashMap<TypeParameterDescriptor, TypeParameterDescriptorImpl>();
        int index = 0;
        for (final TypeParameterDescriptor descriptor : typeParameters) {
            final TypeParameterDescriptorImpl substituted = TypeParameterDescriptorImpl.createForFurtherModification(newContainingDeclaration, descriptor.getAnnotations(), descriptor.isReified(), descriptor.getVariance(), descriptor.getName(), index++, SourceElement.NO_SOURCE, descriptor.getStorageManager());
            mutableSubstitutionMap.put(descriptor.getTypeConstructor(), new TypeProjectionImpl(substituted.getDefaultType()));
            substitutedMap.put(descriptor, substituted);
            result.add(substituted);
        }
        final TypeConstructorSubstitution mutableSubstitution = TypeConstructorSubstitution.createByConstructorsMap(mutableSubstitutionMap);
        final TypeSubstitutor substitutor = TypeSubstitutor.createChainedSubstitutor(originalSubstitution, mutableSubstitution);
        final TypeSubstitutor nonApproximatingSubstitutor = TypeSubstitutor.createChainedSubstitutor(originalSubstitution.replaceWithNonApproximating(), mutableSubstitution);
        for (final TypeParameterDescriptor descriptor2 : typeParameters) {
            final TypeParameterDescriptorImpl substituted2 = substitutedMap.get(descriptor2);
            for (final KotlinType upperBound : descriptor2.getUpperBounds()) {
                final ClassifierDescriptor upperBoundDeclaration = upperBound.getConstructor().getDeclarationDescriptor();
                final TypeSubstitutor boundSubstitutor = (upperBoundDeclaration instanceof TypeParameterDescriptor && TypeUtilsKt.hasTypeParameterRecursiveBounds((TypeParameterDescriptor)upperBoundDeclaration)) ? substitutor : nonApproximatingSubstitutor;
                final KotlinType substitutedBound = boundSubstitutor.substitute(upperBound, Variance.OUT_VARIANCE);
                if (substitutedBound == null) {
                    return null;
                }
                if (substitutedBound != upperBound && wereChanges != null) {
                    wereChanges[0] = true;
                }
                substituted2.addUpperBound(substitutedBound);
            }
            substituted2.setInitialized();
        }
        return substitutor;
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] args = new Object[switch (n) {
            default -> 3;
            case 4 -> 2;
        }];
        switch (n) {
            default: {
                args[0] = "typeParameters";
                break;
            }
            case 1:
            case 6: {
                args[0] = "originalSubstitution";
                break;
            }
            case 2:
            case 7: {
                args[0] = "newContainingDeclaration";
                break;
            }
            case 3:
            case 8: {
                args[0] = "result";
                break;
            }
            case 4: {
                args[0] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
                break;
            }
        }
        switch (n) {
            default: {
                args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
                break;
            }
            case 4: {
                args[1] = "substituteTypeParameters";
                break;
            }
        }
        switch (n) {
            default: {
                args[2] = "substituteTypeParameters";
                break;
            }
            case 4: {
                break;
            }
        }
        final String format2 = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 4 -> "@NotNull method %s.%s must not return null";
        }, args);
        throw switch (n) {
            default -> new IllegalArgumentException(format2);
            case 4 -> new IllegalStateException(format2);
        };
    }
}
