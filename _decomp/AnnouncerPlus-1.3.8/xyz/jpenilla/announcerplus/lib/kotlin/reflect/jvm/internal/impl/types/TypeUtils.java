// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.utils.SmartSet;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.NewTypeVariableConstructor;
import java.util.Collection;
import java.util.Iterator;
import java.util.ArrayList;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.error.ErrorType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;

public class TypeUtils
{
    public static final SimpleType DONT_CARE;
    public static final SimpleType CANNOT_INFER_FUNCTION_PARAM_TYPE;
    @NotNull
    public static final SimpleType NO_EXPECTED_TYPE;
    public static final SimpleType UNIT_EXPECTED_TYPE;
    
    public static boolean noExpectedType(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(0);
        }
        return type == TypeUtils.NO_EXPECTED_TYPE || type == TypeUtils.UNIT_EXPECTED_TYPE;
    }
    
    public static boolean isDontCarePlaceholder(@Nullable final KotlinType type) {
        return type != null && type.getConstructor() == TypeUtils.DONT_CARE.getConstructor();
    }
    
    @NotNull
    public static KotlinType makeNullable(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(1);
        }
        return makeNullableAsSpecified(type, true);
    }
    
    @NotNull
    public static KotlinType makeNotNullable(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(2);
        }
        return makeNullableAsSpecified(type, false);
    }
    
    @NotNull
    public static KotlinType makeNullableAsSpecified(@NotNull final KotlinType type, final boolean nullable) {
        if (type == null) {
            $$$reportNull$$$0(3);
        }
        final UnwrappedType nullableAsSpecified = type.unwrap().makeNullableAsSpecified(nullable);
        if (nullableAsSpecified == null) {
            $$$reportNull$$$0(4);
        }
        return nullableAsSpecified;
    }
    
    @NotNull
    public static SimpleType makeNullableIfNeeded(@NotNull final SimpleType type, final boolean nullable) {
        if (type == null) {
            $$$reportNull$$$0(5);
        }
        if (nullable) {
            final SimpleType nullableAsSpecified = type.makeNullableAsSpecified(true);
            if (nullableAsSpecified == null) {
                $$$reportNull$$$0(6);
            }
            return nullableAsSpecified;
        }
        if (type == null) {
            $$$reportNull$$$0(7);
        }
        return type;
    }
    
    @NotNull
    public static KotlinType makeNullableIfNeeded(@NotNull final KotlinType type, final boolean nullable) {
        if (type == null) {
            $$$reportNull$$$0(8);
        }
        if (nullable) {
            return makeNullable(type);
        }
        if (type == null) {
            $$$reportNull$$$0(9);
        }
        return type;
    }
    
    @NotNull
    public static SimpleType makeUnsubstitutedType(final ClassifierDescriptor classifierDescriptor, final MemberScope unsubstitutedMemberScope, final Function1<KotlinTypeRefiner, SimpleType> refinedTypeFactory) {
        if (ErrorUtils.isError(classifierDescriptor)) {
            final ErrorType errorType = ErrorUtils.createErrorType(ErrorTypeKind.UNABLE_TO_SUBSTITUTE_TYPE, classifierDescriptor.toString());
            if (errorType == null) {
                $$$reportNull$$$0(11);
            }
            return errorType;
        }
        final TypeConstructor typeConstructor = classifierDescriptor.getTypeConstructor();
        return makeUnsubstitutedType(typeConstructor, unsubstitutedMemberScope, refinedTypeFactory);
    }
    
    @NotNull
    public static SimpleType makeUnsubstitutedType(@NotNull final TypeConstructor typeConstructor, @NotNull final MemberScope unsubstitutedMemberScope, @NotNull final Function1<KotlinTypeRefiner, SimpleType> refinedTypeFactory) {
        if (typeConstructor == null) {
            $$$reportNull$$$0(12);
        }
        if (unsubstitutedMemberScope == null) {
            $$$reportNull$$$0(13);
        }
        if (refinedTypeFactory == null) {
            $$$reportNull$$$0(14);
        }
        final List<TypeProjection> arguments = getDefaultTypeProjections(typeConstructor.getParameters());
        final SimpleType simpleTypeWithNonTrivialMemberScope = KotlinTypeFactory.simpleTypeWithNonTrivialMemberScope(TypeAttributes.Companion.getEmpty(), typeConstructor, arguments, false, unsubstitutedMemberScope, refinedTypeFactory);
        if (simpleTypeWithNonTrivialMemberScope == null) {
            $$$reportNull$$$0(15);
        }
        return simpleTypeWithNonTrivialMemberScope;
    }
    
    @NotNull
    public static List<TypeProjection> getDefaultTypeProjections(@NotNull final List<TypeParameterDescriptor> parameters) {
        if (parameters == null) {
            $$$reportNull$$$0(16);
        }
        final List<TypeProjection> result = new ArrayList<TypeProjection>(parameters.size());
        for (final TypeParameterDescriptor parameterDescriptor : parameters) {
            result.add(new TypeProjectionImpl(parameterDescriptor.getDefaultType()));
        }
        final List<Object> list = (List<Object>)CollectionsKt___CollectionsKt.toList((Iterable<? extends TypeProjection>)result);
        if (list == null) {
            $$$reportNull$$$0(17);
        }
        return (List<TypeProjection>)list;
    }
    
    @NotNull
    public static List<KotlinType> getImmediateSupertypes(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(18);
        }
        final TypeSubstitutor substitutor = TypeSubstitutor.create(type);
        final Collection<KotlinType> originalSupertypes = type.getConstructor().getSupertypes();
        final List<KotlinType> result = new ArrayList<KotlinType>(originalSupertypes.size());
        for (final KotlinType supertype : originalSupertypes) {
            final KotlinType substitutedType = createSubstitutedSupertype(type, supertype, substitutor);
            if (substitutedType != null) {
                result.add(substitutedType);
            }
        }
        final List<KotlinType> list = result;
        if (list == null) {
            $$$reportNull$$$0(19);
        }
        return list;
    }
    
    @Nullable
    public static KotlinType createSubstitutedSupertype(@NotNull final KotlinType subType, @NotNull final KotlinType superType, @NotNull final TypeSubstitutor substitutor) {
        if (subType == null) {
            $$$reportNull$$$0(20);
        }
        if (superType == null) {
            $$$reportNull$$$0(21);
        }
        if (substitutor == null) {
            $$$reportNull$$$0(22);
        }
        final KotlinType substitutedType = substitutor.substitute(superType, Variance.INVARIANT);
        if (substitutedType != null) {
            return makeNullableIfNeeded(substitutedType, subType.isMarkedNullable());
        }
        return null;
    }
    
    public static boolean isNullableType(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(27);
        }
        if (type.isMarkedNullable()) {
            return true;
        }
        if (FlexibleTypesKt.isFlexible(type) && isNullableType(FlexibleTypesKt.asFlexibleType(type).getUpperBound())) {
            return true;
        }
        if (SpecialTypesKt.isDefinitelyNotNullType(type)) {
            return false;
        }
        if (isTypeParameter(type)) {
            return hasNullableSuperType(type);
        }
        if (type instanceof AbstractStubType) {
            final NewTypeVariableConstructor typeVariableConstructor = ((AbstractStubType)type).getOriginalTypeVariable();
            final TypeParameterDescriptor typeParameter = typeVariableConstructor.getOriginalTypeParameter();
            return typeParameter == null || hasNullableSuperType(typeParameter.getDefaultType());
        }
        final TypeConstructor constructor = type.getConstructor();
        if (constructor instanceof IntersectionTypeConstructor) {
            for (final KotlinType supertype : constructor.getSupertypes()) {
                if (isNullableType(supertype)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public static boolean acceptsNullable(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(28);
        }
        return type.isMarkedNullable() || (FlexibleTypesKt.isFlexible(type) && acceptsNullable(FlexibleTypesKt.asFlexibleType(type).getUpperBound()));
    }
    
    public static boolean hasNullableSuperType(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(29);
        }
        if (type.getConstructor().getDeclarationDescriptor() instanceof ClassDescriptor) {
            return false;
        }
        for (final KotlinType supertype : getImmediateSupertypes(type)) {
            if (isNullableType(supertype)) {
                return true;
            }
        }
        return false;
    }
    
    @Nullable
    public static ClassDescriptor getClassDescriptor(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(30);
        }
        final DeclarationDescriptor declarationDescriptor = type.getConstructor().getDeclarationDescriptor();
        if (declarationDescriptor instanceof ClassDescriptor) {
            return (ClassDescriptor)declarationDescriptor;
        }
        return null;
    }
    
    public static boolean contains(@Nullable final KotlinType type, @NotNull final Function1<UnwrappedType, Boolean> isSpecialType) {
        if (isSpecialType == null) {
            $$$reportNull$$$0(43);
        }
        return contains(type, isSpecialType, null);
    }
    
    private static boolean contains(@Nullable final KotlinType type, @NotNull final Function1<UnwrappedType, Boolean> isSpecialType, SmartSet<KotlinType> visited) {
        if (isSpecialType == null) {
            $$$reportNull$$$0(44);
        }
        if (type == null) {
            return false;
        }
        final UnwrappedType unwrappedType = type.unwrap();
        if (noExpectedType(type)) {
            return isSpecialType.invoke(unwrappedType);
        }
        if (visited != null && visited.contains(type)) {
            return false;
        }
        if (isSpecialType.invoke(unwrappedType)) {
            return true;
        }
        if (visited == null) {
            visited = SmartSet.create();
        }
        visited.add(type);
        final FlexibleType flexibleType = (unwrappedType instanceof FlexibleType) ? ((FlexibleType)unwrappedType) : null;
        if (flexibleType != null && (contains(flexibleType.getLowerBound(), isSpecialType, visited) || contains(flexibleType.getUpperBound(), isSpecialType, visited))) {
            return true;
        }
        if (unwrappedType instanceof DefinitelyNotNullType && contains(((DefinitelyNotNullType)unwrappedType).getOriginal(), isSpecialType, visited)) {
            return true;
        }
        final TypeConstructor typeConstructor = type.getConstructor();
        if (typeConstructor instanceof IntersectionTypeConstructor) {
            final IntersectionTypeConstructor intersectionTypeConstructor = (IntersectionTypeConstructor)typeConstructor;
            for (final KotlinType supertype : intersectionTypeConstructor.getSupertypes()) {
                if (contains(supertype, isSpecialType, visited)) {
                    return true;
                }
            }
            return false;
        }
        for (final TypeProjection projection : type.getArguments()) {
            if (projection.isStarProjection()) {
                continue;
            }
            if (contains(projection.getType(), isSpecialType, visited)) {
                return true;
            }
        }
        return false;
    }
    
    @NotNull
    public static TypeProjection makeStarProjection(@NotNull final TypeParameterDescriptor parameterDescriptor) {
        if (parameterDescriptor == null) {
            $$$reportNull$$$0(45);
        }
        return new StarProjectionImpl(parameterDescriptor);
    }
    
    @NotNull
    public static TypeProjection makeStarProjection(@NotNull final TypeParameterDescriptor parameterDescriptor, final ErasureTypeAttributes attr) {
        if (parameterDescriptor == null) {
            $$$reportNull$$$0(46);
        }
        if (attr.getHowThisTypeIsUsed() == TypeUsage.SUPERTYPE) {
            return new TypeProjectionImpl(StarProjectionImplKt.starProjectionType(parameterDescriptor));
        }
        return new StarProjectionImpl(parameterDescriptor);
    }
    
    public static boolean isTypeParameter(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(60);
        }
        return getTypeParameterDescriptorOrNull(type) != null || type.getConstructor() instanceof NewTypeVariableConstructor;
    }
    
    @Nullable
    public static TypeParameterDescriptor getTypeParameterDescriptorOrNull(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(63);
        }
        if (type.getConstructor().getDeclarationDescriptor() instanceof TypeParameterDescriptor) {
            return (TypeParameterDescriptor)type.getConstructor().getDeclarationDescriptor();
        }
        return null;
    }
    
    static {
        DONT_CARE = ErrorUtils.createErrorType(ErrorTypeKind.DONT_CARE, new String[0]);
        CANNOT_INFER_FUNCTION_PARAM_TYPE = ErrorUtils.createErrorType(ErrorTypeKind.UNINFERRED_LAMBDA_PARAMETER_TYPE, new String[0]);
        NO_EXPECTED_TYPE = new SpecialType("NO_EXPECTED_TYPE");
        UNIT_EXPECTED_TYPE = new SpecialType("UNIT_EXPECTED_TYPE");
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] args = new Object[switch (n) {
            default -> 3;
            case 4,  6,  7,  9,  11,  15,  17,  19,  26,  
                 35,  48,  53,  56,  57,  58,  59 -> 2;
        }];
        switch (n) {
            default: {
                args[0] = "type";
                break;
            }
            case 4:
            case 6:
            case 7:
            case 9:
            case 11:
            case 15:
            case 17:
            case 19:
            case 26:
            case 35:
            case 48:
            case 53:
            case 56:
            case 57:
            case 58:
            case 59: {
                args[0] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeUtils";
                break;
            }
            case 12: {
                args[0] = "typeConstructor";
                break;
            }
            case 13: {
                args[0] = "unsubstitutedMemberScope";
                break;
            }
            case 14: {
                args[0] = "refinedTypeFactory";
                break;
            }
            case 16: {
                args[0] = "parameters";
                break;
            }
            case 20: {
                args[0] = "subType";
                break;
            }
            case 21: {
                args[0] = "superType";
                break;
            }
            case 22: {
                args[0] = "substitutor";
                break;
            }
            case 24: {
                args[0] = "result";
                break;
            }
            case 31:
            case 33: {
                args[0] = "clazz";
                break;
            }
            case 32: {
                args[0] = "typeArguments";
                break;
            }
            case 34: {
                args[0] = "projections";
                break;
            }
            case 36: {
                args[0] = "a";
                break;
            }
            case 37: {
                args[0] = "b";
                break;
            }
            case 39: {
                args[0] = "typeParameters";
                break;
            }
            case 41: {
                args[0] = "typeParameterConstructors";
                break;
            }
            case 42: {
                args[0] = "specialType";
                break;
            }
            case 43:
            case 44: {
                args[0] = "isSpecialType";
                break;
            }
            case 45:
            case 46: {
                args[0] = "parameterDescriptor";
                break;
            }
            case 47:
            case 51: {
                args[0] = "numberValueTypeConstructor";
                break;
            }
            case 49:
            case 50: {
                args[0] = "supertypes";
                break;
            }
            case 52:
            case 55: {
                args[0] = "expectedType";
                break;
            }
            case 54: {
                args[0] = "literalTypeConstructor";
                break;
            }
        }
        switch (n) {
            default: {
                args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeUtils";
                break;
            }
            case 4: {
                args[1] = "makeNullableAsSpecified";
                break;
            }
            case 6:
            case 7:
            case 9: {
                args[1] = "makeNullableIfNeeded";
                break;
            }
            case 11:
            case 15: {
                args[1] = "makeUnsubstitutedType";
                break;
            }
            case 17: {
                args[1] = "getDefaultTypeProjections";
                break;
            }
            case 19: {
                args[1] = "getImmediateSupertypes";
                break;
            }
            case 26: {
                args[1] = "getAllSupertypes";
                break;
            }
            case 35: {
                args[1] = "substituteProjectionsForParameters";
                break;
            }
            case 48: {
                args[1] = "getDefaultPrimitiveNumberType";
                break;
            }
            case 53:
            case 56:
            case 57:
            case 58:
            case 59: {
                args[1] = "getPrimitiveNumberType";
                break;
            }
        }
        switch (n) {
            default: {
                args[2] = "noExpectedType";
                break;
            }
            case 1: {
                args[2] = "makeNullable";
                break;
            }
            case 2: {
                args[2] = "makeNotNullable";
                break;
            }
            case 3: {
                args[2] = "makeNullableAsSpecified";
                break;
            }
            case 4:
            case 6:
            case 7:
            case 9:
            case 11:
            case 15:
            case 17:
            case 19:
            case 26:
            case 35:
            case 48:
            case 53:
            case 56:
            case 57:
            case 58:
            case 59: {
                break;
            }
            case 5:
            case 8: {
                args[2] = "makeNullableIfNeeded";
                break;
            }
            case 10: {
                args[2] = "canHaveSubtypes";
                break;
            }
            case 12:
            case 13:
            case 14: {
                args[2] = "makeUnsubstitutedType";
                break;
            }
            case 16: {
                args[2] = "getDefaultTypeProjections";
                break;
            }
            case 18: {
                args[2] = "getImmediateSupertypes";
                break;
            }
            case 20:
            case 21:
            case 22: {
                args[2] = "createSubstitutedSupertype";
                break;
            }
            case 23:
            case 24: {
                args[2] = "collectAllSupertypes";
                break;
            }
            case 25: {
                args[2] = "getAllSupertypes";
                break;
            }
            case 27: {
                args[2] = "isNullableType";
                break;
            }
            case 28: {
                args[2] = "acceptsNullable";
                break;
            }
            case 29: {
                args[2] = "hasNullableSuperType";
                break;
            }
            case 30: {
                args[2] = "getClassDescriptor";
                break;
            }
            case 31:
            case 32: {
                args[2] = "substituteParameters";
                break;
            }
            case 33:
            case 34: {
                args[2] = "substituteProjectionsForParameters";
                break;
            }
            case 36:
            case 37: {
                args[2] = "equalTypes";
                break;
            }
            case 38:
            case 39: {
                args[2] = "dependsOnTypeParameters";
                break;
            }
            case 40:
            case 41: {
                args[2] = "dependsOnTypeConstructors";
                break;
            }
            case 42:
            case 43:
            case 44: {
                args[2] = "contains";
                break;
            }
            case 45:
            case 46: {
                args[2] = "makeStarProjection";
                break;
            }
            case 47:
            case 49: {
                args[2] = "getDefaultPrimitiveNumberType";
                break;
            }
            case 50: {
                args[2] = "findByFqName";
                break;
            }
            case 51:
            case 52:
            case 54:
            case 55: {
                args[2] = "getPrimitiveNumberType";
                break;
            }
            case 60: {
                args[2] = "isTypeParameter";
                break;
            }
            case 61: {
                args[2] = "isReifiedTypeParameter";
                break;
            }
            case 62: {
                args[2] = "isNonReifiedTypeParameter";
                break;
            }
            case 63: {
                args[2] = "getTypeParameterDescriptorOrNull";
                break;
            }
        }
        final String format2 = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 4,  6,  7,  9,  11,  15,  17,  19,  26,  
                 35,  48,  53,  56,  57,  58,  59 -> "@NotNull method %s.%s must not return null";
        }, args);
        throw switch (n) {
            default -> new IllegalArgumentException(format2);
            case 4,  6,  7,  9,  11,  15,  17,  19,  26,  
                 35,  48,  53,  56,  57,  58,  59 -> new IllegalStateException(format2);
        };
    }
    
    public static class SpecialType extends DelegatingSimpleType
    {
        private final String name;
        
        public SpecialType(final String name) {
            this.name = name;
        }
        
        @NotNull
        @Override
        protected SimpleType getDelegate() {
            throw new IllegalStateException(this.name);
        }
        
        @NotNull
        @Override
        public SimpleType replaceAttributes(@NotNull final TypeAttributes newAttributes) {
            if (newAttributes == null) {
                $$$reportNull$$$0(0);
            }
            throw new IllegalStateException(this.name);
        }
        
        @NotNull
        @Override
        public SimpleType makeNullableAsSpecified(final boolean newNullability) {
            throw new IllegalStateException(this.name);
        }
        
        @NotNull
        @Override
        public String toString() {
            final String name = this.name;
            if (name == null) {
                $$$reportNull$$$0(1);
            }
            return name;
        }
        
        @NotNull
        @Override
        public DelegatingSimpleType replaceDelegate(@NotNull final SimpleType delegate) {
            if (delegate == null) {
                $$$reportNull$$$0(2);
            }
            throw new IllegalStateException(this.name);
        }
        
        @NotNull
        @Override
        public SpecialType refine(@NotNull final KotlinTypeRefiner kotlinTypeRefiner) {
            if (kotlinTypeRefiner == null) {
                $$$reportNull$$$0(3);
            }
            if (this == null) {
                $$$reportNull$$$0(4);
            }
            return this;
        }
        
        private static /* synthetic */ void $$$reportNull$$$0(final int n) {
            final Object[] args = new Object[switch (n) {
                default -> 3;
                case 1,  4 -> 2;
            }];
            switch (n) {
                default: {
                    args[0] = "newAttributes";
                    break;
                }
                case 1:
                case 4: {
                    args[0] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeUtils$SpecialType";
                    break;
                }
                case 2: {
                    args[0] = "delegate";
                    break;
                }
                case 3: {
                    args[0] = "xyz.jpenilla.announcerplus.lib.kotlinTypeRefiner";
                    break;
                }
            }
            switch (n) {
                default: {
                    args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeUtils$SpecialType";
                    break;
                }
                case 1: {
                    args[1] = "toString";
                    break;
                }
                case 4: {
                    args[1] = "refine";
                    break;
                }
            }
            switch (n) {
                default: {
                    args[2] = "replaceAttributes";
                    break;
                }
                case 1:
                case 4: {
                    break;
                }
                case 2: {
                    args[2] = "replaceDelegate";
                    break;
                }
                case 3: {
                    args[2] = "refine";
                    break;
                }
            }
            final String format2 = String.format(switch (n) {
                default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                case 1,  4 -> "@NotNull method %s.%s must not return null";
            }, args);
            throw switch (n) {
                default -> new IllegalArgumentException(format2);
                case 1,  4 -> new IllegalStateException(format2);
            };
        }
    }
}
