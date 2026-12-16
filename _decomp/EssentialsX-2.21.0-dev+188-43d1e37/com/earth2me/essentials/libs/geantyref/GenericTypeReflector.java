// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.geantyref;

import java.util.Collections;
import java.util.function.IntFunction;
import java.util.Objects;
import java.util.stream.Stream;
import java.util.function.Function;
import java.util.HashMap;
import java.util.Collection;
import java.util.Set;
import java.util.LinkedHashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;
import java.lang.reflect.Executable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.reflect.Modifier;
import java.lang.reflect.AnnotatedArrayType;
import java.lang.reflect.AnnotatedTypeVariable;
import java.lang.reflect.AnnotatedWildcardType;
import java.lang.reflect.AnnotatedParameterizedType;
import java.lang.reflect.AnnotatedType;
import java.util.function.Predicate;
import java.util.Arrays;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Map;
import java.lang.reflect.WildcardType;

public class GenericTypeReflector
{
    private static final WildcardType UNBOUND_WILDCARD;
    private static final Map<Class<?>, Class<?>> BOX_TYPES;
    
    public static Class<?> erase(final Type type) {
        if (type instanceof Class) {
            return (Class)type;
        }
        if (type instanceof ParameterizedType) {
            return (Class)((ParameterizedType)type).getRawType();
        }
        if (type instanceof TypeVariable) {
            final TypeVariable<?> tv = (TypeVariable<?>)type;
            if (tv.getBounds().length == 0) {
                return Object.class;
            }
            return erase(tv.getBounds()[0]);
        }
        else {
            if (type instanceof GenericArrayType) {
                final GenericArrayType aType = (GenericArrayType)type;
                return GenericArrayTypeImpl.createArrayType(erase(aType.getGenericComponentType()));
            }
            if (type instanceof WildcardType) {
                final WildcardType wildcardType = (WildcardType)type;
                final Type[] lowerBounds = wildcardType.getLowerBounds();
                return erase((lowerBounds.length > 0) ? lowerBounds[0] : wildcardType.getUpperBounds()[0]);
            }
            if (type instanceof CaptureType) {
                final CaptureType captureType = (CaptureType)type;
                final Type[] lowerBounds = captureType.getLowerBounds();
                return erase((lowerBounds.length > 0) ? lowerBounds[0] : captureType.getUpperBounds()[0]);
            }
            throw new RuntimeException("not supported: " + type.getClass());
        }
    }
    
    public static Type box(final Type type) {
        final Class<?> boxed = GenericTypeReflector.BOX_TYPES.get(type);
        return (boxed != null) ? boxed : type;
    }
    
    public static boolean isBoxType(final Type type) {
        return GenericTypeReflector.BOX_TYPES.containsValue(type);
    }
    
    public static boolean isFullyBound(final Type type) {
        if (type instanceof Class) {
            return true;
        }
        if (type instanceof ParameterizedType) {
            return Arrays.stream(((ParameterizedType)type).getActualTypeArguments()).allMatch(GenericTypeReflector::isFullyBound);
        }
        return type instanceof GenericArrayType && isFullyBound(((GenericArrayType)type).getGenericComponentType());
    }
    
    private static AnnotatedType mapTypeParameters(final AnnotatedType toMapType, final AnnotatedType typeAndParams) {
        return mapTypeParameters(toMapType, typeAndParams, VarMap.MappingMode.EXACT);
    }
    
    private static AnnotatedType mapTypeParameters(final AnnotatedType toMapType, final AnnotatedType typeAndParams, final VarMap.MappingMode mappingMode) {
        if (isMissingTypeParameters(typeAndParams.getType())) {
            return new AnnotatedTypeImpl(erase(toMapType.getType()), toMapType.getAnnotations());
        }
        final VarMap varMap = new VarMap();
        Type owner;
        for (AnnotatedType handlingTypeAndParams = typeAndParams; handlingTypeAndParams instanceof AnnotatedParameterizedType; handlingTypeAndParams = ((owner == null) ? null : annotate(owner))) {
            final AnnotatedParameterizedType pType = (AnnotatedParameterizedType)handlingTypeAndParams;
            final Class<?> clazz = (Class<?>)((ParameterizedType)pType.getType()).getRawType();
            final TypeVariable<?>[] vars = clazz.getTypeParameters();
            varMap.addAll(vars, pType.getAnnotatedActualTypeArguments());
            owner = ((ParameterizedType)pType.getType()).getOwnerType();
        }
        return varMap.map(toMapType, mappingMode);
    }
    
    public static AnnotatedType resolveExactType(final AnnotatedType unresolved, final AnnotatedType typeAndParams) {
        return resolveType(unresolved, expandGenerics(typeAndParams), VarMap.MappingMode.EXACT);
    }
    
    public static Type resolveExactType(final Type unresolved, final Type typeAndParams) {
        return resolveType(annotate(unresolved), annotate(typeAndParams, true), VarMap.MappingMode.EXACT).getType();
    }
    
    public static AnnotatedType resolveType(final AnnotatedType unresolved, final AnnotatedType typeAndParams) {
        return resolveType(unresolved, expandGenerics(typeAndParams), VarMap.MappingMode.ALLOW_INCOMPLETE);
    }
    
    public static Type resolveType(final Type unresolved, final Type typeAndParams) {
        return resolveType(annotate(unresolved), annotate(typeAndParams, true), VarMap.MappingMode.ALLOW_INCOMPLETE).getType();
    }
    
    private static AnnotatedType resolveType(final AnnotatedType unresolved, final AnnotatedType typeAndParams, final VarMap.MappingMode mappingMode) {
        if (unresolved instanceof AnnotatedParameterizedType) {
            final AnnotatedParameterizedType parameterizedType = (AnnotatedParameterizedType)unresolved;
            final AnnotatedType[] params = mapArray(parameterizedType.getAnnotatedActualTypeArguments(), AnnotatedType[]::new, p -> resolveType(p, typeAndParams, mappingMode));
            return replaceParameters(parameterizedType, params);
        }
        if (unresolved instanceof AnnotatedWildcardType) {
            final AnnotatedType[] lower = mapArray(((AnnotatedWildcardType)unresolved).getAnnotatedLowerBounds(), AnnotatedType[]::new, b -> resolveType(b, typeAndParams, mappingMode));
            final AnnotatedType[] upper = mapArray(((AnnotatedWildcardType)unresolved).getAnnotatedUpperBounds(), AnnotatedType[]::new, b -> resolveType(b, typeAndParams, mappingMode));
            return new AnnotatedWildcardTypeImpl((WildcardType)unresolved.getType(), unresolved.getAnnotations(), lower, upper);
        }
        if (unresolved instanceof AnnotatedTypeVariable) {
            final TypeVariable<?> var = (TypeVariable<?>)unresolved.getType();
            if (var.getGenericDeclaration() instanceof Class) {
                final AnnotatedType resolved = getTypeParameter(typeAndParams, (TypeVariable<? extends Class<?>>)var);
                if (resolved != null) {
                    return updateAnnotations(resolved, unresolved.getAnnotations());
                }
            }
            if (mappingMode.equals(VarMap.MappingMode.ALLOW_INCOMPLETE)) {
                return unresolved;
            }
            throw new IllegalArgumentException("Variable " + var.getName() + " is not declared by the given type " + typeAndParams.getType().getTypeName() + " or its super types");
        }
        else {
            if (unresolved instanceof AnnotatedArrayType) {
                final AnnotatedType componentType = resolveType(((AnnotatedArrayType)unresolved).getAnnotatedGenericComponentType(), typeAndParams, mappingMode);
                return new AnnotatedArrayTypeImpl(TypeFactory.arrayOf(componentType.getType()), unresolved.getAnnotations(), componentType);
            }
            return unresolved;
        }
    }
    
    public static boolean isMissingTypeParameters(final Type type) {
        if (type instanceof Class) {
            final Class<?> clazz = (Class<?>)type;
            if (Modifier.isStatic(clazz.getModifiers())) {
                return clazz.getTypeParameters().length != 0;
            }
            for (Class<?> enclosing = clazz; enclosing != null; enclosing = enclosing.getEnclosingClass()) {
                if (enclosing.getTypeParameters().length != 0) {
                    return true;
                }
            }
            return false;
        }
        else {
            if (type instanceof ParameterizedType) {
                return false;
            }
            throw new AssertionError((Object)("Unexpected type " + type.getClass()));
        }
    }
    
    public static Type addWildcardParameters(final Class<?> clazz) {
        if (clazz.isArray()) {
            return GenericArrayTypeImpl.createArrayType(addWildcardParameters(clazz.getComponentType()));
        }
        if (isMissingTypeParameters(clazz)) {
            final TypeVariable<?>[] vars = clazz.getTypeParameters();
            final Type[] arguments = new Type[vars.length];
            Arrays.fill(arguments, GenericTypeReflector.UNBOUND_WILDCARD);
            final Type owner = (clazz.getDeclaringClass() == null) ? null : addWildcardParameters(clazz.getDeclaringClass());
            return new ParameterizedTypeImpl(clazz, arguments, owner);
        }
        return clazz;
    }
    
    public static AnnotatedType getExactSuperType(final AnnotatedType subType, final Class<?> searchSuperClass) {
        if (subType instanceof AnnotatedParameterizedType || subType.getType() instanceof Class || subType instanceof AnnotatedArrayType) {
            final Class<?> superClass = erase(subType.getType());
            if (searchSuperClass == superClass) {
                return subType;
            }
            if (!searchSuperClass.isAssignableFrom(superClass)) {
                return null;
            }
        }
        for (final AnnotatedType superType : getExactDirectSuperTypes(subType)) {
            final AnnotatedType result = getExactSuperType(superType, searchSuperClass);
            if (result != null) {
                return result;
            }
        }
        return null;
    }
    
    public static Type getExactSuperType(final Type subType, final Class<?> searchSuperClass) {
        final AnnotatedType superType = getExactSuperType(annotate(subType), searchSuperClass);
        return (superType == null) ? null : superType.getType();
    }
    
    public static AnnotatedType getExactSubType(final AnnotatedType superType, final Class<?> searchSubClass) {
        Type subType = searchSubClass;
        if (searchSubClass.getTypeParameters().length > 0) {
            subType = TypeFactory.parameterizedClass(searchSubClass, (Type[])searchSubClass.getTypeParameters());
        }
        final AnnotatedType annotatedSubType = annotate(subType);
        final Class<?> rawSuperType = erase(superType.getType());
        if (searchSubClass.isArray() && superType instanceof AnnotatedArrayType) {
            if (rawSuperType.isAssignableFrom(searchSubClass)) {
                return AnnotatedArrayTypeImpl.createArrayType(getExactSubType(((AnnotatedArrayType)superType).getAnnotatedGenericComponentType(), searchSubClass.getComponentType()), new Annotation[0]);
            }
            return null;
        }
        else {
            if (searchSubClass.getTypeParameters().length == 0) {
                return annotatedSubType;
            }
            if (!(superType instanceof AnnotatedParameterizedType)) {
                return annotate(searchSubClass);
            }
            final AnnotatedParameterizedType parameterizedSuperType = (AnnotatedParameterizedType)superType;
            final AnnotatedParameterizedType matched = (AnnotatedParameterizedType)getExactSuperType(annotatedSubType, rawSuperType);
            if (matched == null) {
                return null;
            }
            final VarMap varMap = new VarMap();
            try {
                extractVariables(parameterizedSuperType, matched, searchSubClass, varMap);
                return varMap.map(annotatedSubType);
            }
            catch (final UnresolvedTypeVariableException e) {
                return annotate(searchSubClass);
            }
            catch (final IllegalArgumentException e2) {
                return null;
            }
        }
    }
    
    public static Type getExactSubType(final Type superType, final Class<?> searchSubClass) {
        final AnnotatedType resolvedSubtype = getExactSubType(annotate(superType), searchSubClass);
        return (resolvedSubtype == null) ? null : resolvedSubtype.getType();
    }
    
    public static AnnotatedType getTypeParameter(final AnnotatedType type, final TypeVariable<? extends Class<?>> variable) {
        final Class<?> clazz = (Class<?>)variable.getGenericDeclaration();
        final AnnotatedType superType = getExactSuperType(type, clazz);
        if (superType instanceof AnnotatedParameterizedType) {
            final int index = Arrays.asList(clazz.getTypeParameters()).indexOf(variable);
            final AnnotatedType resolvedVarType = ((AnnotatedParameterizedType)superType).getAnnotatedActualTypeArguments()[index];
            return updateAnnotations(resolvedVarType, variable.getAnnotations());
        }
        return null;
    }
    
    public static Type getTypeParameter(final Type type, final TypeVariable<? extends Class<?>> variable) {
        final AnnotatedType typeParameter = getTypeParameter(annotate(type), variable);
        return (typeParameter == null) ? null : typeParameter.getType();
    }
    
    public static boolean isSuperType(final Type superType, final Type subType) {
        if (superType instanceof ParameterizedType || superType instanceof Class || superType instanceof GenericArrayType) {
            final Class<?> superClass = erase(superType);
            final AnnotatedType annotatedMappedSubType = getExactSuperType(capture(annotate(subType)), superClass);
            final Type mappedSubType = (annotatedMappedSubType == null) ? null : annotatedMappedSubType.getType();
            if (mappedSubType == null) {
                return false;
            }
            if (superType instanceof Class) {
                return true;
            }
            if (mappedSubType instanceof Class) {
                return true;
            }
            if (mappedSubType instanceof GenericArrayType) {
                final Type superComponentType = getArrayComponentType(superType);
                assert superComponentType != null;
                final Type mappedSubComponentType = getArrayComponentType(mappedSubType);
                assert mappedSubComponentType != null;
                return isSuperType(superComponentType, mappedSubComponentType);
            }
            else {
                assert mappedSubType instanceof ParameterizedType;
                assert superType instanceof ParameterizedType;
                final ParameterizedType pMappedSubType = (ParameterizedType)mappedSubType;
                assert pMappedSubType.getRawType() == superClass;
                final ParameterizedType pSuperType = (ParameterizedType)superType;
                final Type[] superTypeArgs = pSuperType.getActualTypeArguments();
                final Type[] subTypeArgs = pMappedSubType.getActualTypeArguments();
                assert superTypeArgs.length == subTypeArgs.length;
                for (int i = 0; i < superTypeArgs.length; ++i) {
                    if (!contains(superTypeArgs[i], subTypeArgs[i])) {
                        return false;
                    }
                }
                return pSuperType.getOwnerType() == null || isSuperType(pSuperType.getOwnerType(), pMappedSubType.getOwnerType());
            }
        }
        else {
            if (!(superType instanceof CaptureType)) {
                throw new RuntimeException("Type not supported: " + superType.getClass());
            }
            if (superType.equals(subType)) {
                return true;
            }
            for (final Type lowerBound : ((CaptureType)superType).getLowerBounds()) {
                if (isSuperType(lowerBound, subType)) {
                    return true;
                }
            }
            return false;
        }
    }
    
    private static boolean isArraySupertype(final Type arraySuperType, final Type subType) {
        final Type superTypeComponent = getArrayComponentType(arraySuperType);
        assert superTypeComponent != null;
        final Type subTypeComponent = getArrayComponentType(subType);
        return subTypeComponent != null && isSuperType(superTypeComponent, subTypeComponent);
    }
    
    public static AnnotatedType getArrayComponentType(final AnnotatedType type) {
        if (type.getType() instanceof Class) {
            final Class<?> clazz = (Class<?>)type.getType();
            return new AnnotatedTypeImpl(clazz.getComponentType(), clazz.getAnnotations());
        }
        if (type instanceof AnnotatedArrayType) {
            final AnnotatedArrayType aType = (AnnotatedArrayType)type;
            return aType.getAnnotatedGenericComponentType();
        }
        return null;
    }
    
    public static Type getArrayComponentType(final Type type) {
        final AnnotatedType componentType = getArrayComponentType(annotate(type));
        return (componentType == null) ? null : componentType.getType();
    }
    
    private static boolean contains(final Type containingType, final Type containedType) {
        if (containingType instanceof WildcardType) {
            final WildcardType wContainingType = (WildcardType)containingType;
            for (final Type upperBound : wContainingType.getUpperBounds()) {
                if (!isSuperType(upperBound, containedType)) {
                    return false;
                }
            }
            for (final Type lowerBound : wContainingType.getLowerBounds()) {
                if (!isSuperType(containedType, lowerBound)) {
                    return false;
                }
            }
            return true;
        }
        return containingType.equals(containedType);
    }
    
    private static void extractVariables(final AnnotatedParameterizedType resolvedTyped, final AnnotatedParameterizedType unresolvedType, final Class<?> declaringClass, final VarMap variables) {
        for (int i = 0; i < resolvedTyped.getAnnotatedActualTypeArguments().length; ++i) {
            final AnnotatedType unresolvedParam = unresolvedType.getAnnotatedActualTypeArguments()[i];
            final AnnotatedType resolvedParam = resolvedTyped.getAnnotatedActualTypeArguments()[i];
            final Type var = unresolvedParam.getType();
            if (var instanceof TypeVariable && ((TypeVariable)var).getGenericDeclaration() == declaringClass) {
                variables.add((TypeVariable)var, resolvedParam);
            }
            else if (unresolvedParam instanceof AnnotatedParameterizedType) {
                if (!(resolvedParam instanceof AnnotatedParameterizedType) || !erase(unresolvedParam.getType()).equals(erase(resolvedParam.getType()))) {
                    throw new IllegalArgumentException("The provided types do not match in shape");
                }
                extractVariables((AnnotatedParameterizedType)resolvedParam, (AnnotatedParameterizedType)unresolvedParam, declaringClass, variables);
            }
        }
    }
    
    private static AnnotatedType[] getExactDirectSuperTypes(final AnnotatedType type) {
        if (type instanceof AnnotatedParameterizedType || (type != null && type.getType() instanceof Class)) {
            Class<?> clazz;
            if (type instanceof AnnotatedParameterizedType) {
                clazz = (Class)((ParameterizedType)type.getType()).getRawType();
            }
            else {
                clazz = (Class)type.getType();
                if (clazz.isArray()) {
                    return getArrayExactDirectSuperTypes(annotate(clazz));
                }
            }
            final AnnotatedType[] superInterfaces = clazz.getAnnotatedInterfaces();
            final AnnotatedType superClass = clazz.getAnnotatedSuperclass();
            if (superClass == null && superInterfaces.length == 0 && clazz.isInterface()) {
                return new AnnotatedType[] { new AnnotatedTypeImpl(Object.class) };
            }
            AnnotatedType[] result;
            int resultIndex;
            if (superClass == null) {
                result = new AnnotatedType[superInterfaces.length];
                resultIndex = 0;
            }
            else {
                result = new AnnotatedType[superInterfaces.length + 1];
                resultIndex = 1;
                result[0] = mapTypeParameters(superClass, type);
            }
            for (final AnnotatedType superInterface : superInterfaces) {
                result[resultIndex++] = mapTypeParameters(superInterface, type);
            }
            return result;
        }
        else {
            if (type instanceof AnnotatedTypeVariable) {
                final AnnotatedTypeVariable tv = (AnnotatedTypeVariable)type;
                return tv.getAnnotatedBounds();
            }
            if (type instanceof AnnotatedWildcardType) {
                return ((AnnotatedWildcardType)type).getAnnotatedUpperBounds();
            }
            if (type instanceof AnnotatedCaptureTypeImpl) {
                return ((AnnotatedCaptureTypeImpl)type).getAnnotatedUpperBounds();
            }
            if (type instanceof AnnotatedArrayType) {
                return getArrayExactDirectSuperTypes(type);
            }
            if (type == null) {
                throw new NullPointerException();
            }
            throw new RuntimeException("not implemented type: " + type);
        }
    }
    
    private static AnnotatedType[] getArrayExactDirectSuperTypes(final AnnotatedType arrayType) {
        final AnnotatedType typeComponent = getArrayComponentType(arrayType);
        int resultIndex;
        AnnotatedType[] result;
        if (typeComponent != null && typeComponent.getType() instanceof Class && ((Class)typeComponent.getType()).isPrimitive()) {
            resultIndex = 0;
            result = new AnnotatedType[3];
        }
        else {
            final AnnotatedType[] componentSupertypes = getExactDirectSuperTypes(typeComponent);
            result = new AnnotatedType[componentSupertypes.length + 3];
            for (resultIndex = 0; resultIndex < componentSupertypes.length; ++resultIndex) {
                result[resultIndex] = AnnotatedArrayTypeImpl.createArrayType(componentSupertypes[resultIndex], new Annotation[0]);
            }
        }
        result[resultIndex++] = new AnnotatedTypeImpl(Object.class);
        result[resultIndex++] = new AnnotatedTypeImpl(Cloneable.class);
        result[resultIndex++] = new AnnotatedTypeImpl(Serializable.class);
        return result;
    }
    
    public static AnnotatedType getExactReturnType(final Method m, final AnnotatedType declaringType) {
        return getReturnType(m, declaringType, VarMap.MappingMode.EXACT);
    }
    
    public static Type getExactReturnType(final Method m, final Type declaringType) {
        return getExactReturnType(m, annotate(declaringType)).getType();
    }
    
    public static AnnotatedType getReturnType(final Method m, final AnnotatedType declaringType) {
        return getReturnType(m, declaringType, VarMap.MappingMode.ALLOW_INCOMPLETE);
    }
    
    public static Type getReturnType(final Method m, final Type declaringType) {
        return getReturnType(m, annotate(declaringType)).getType();
    }
    
    private static AnnotatedType getReturnType(final Method m, final AnnotatedType declaringType, final VarMap.MappingMode mappingMode) {
        final AnnotatedType returnType = m.getAnnotatedReturnType();
        final AnnotatedType exactDeclaringType = getExactSuperType(capture(declaringType), m.getDeclaringClass());
        if (exactDeclaringType == null) {
            throw new IllegalArgumentException("The method " + m + " is not a member of type " + declaringType);
        }
        return mapTypeParameters(returnType, exactDeclaringType, mappingMode);
    }
    
    public static AnnotatedType getExactFieldType(final Field f, final AnnotatedType declaringType) {
        return getFieldType(f, declaringType, VarMap.MappingMode.EXACT);
    }
    
    public static Type getExactFieldType(final Field f, final Type type) {
        return getExactFieldType(f, annotate(type)).getType();
    }
    
    public static AnnotatedType getFieldType(final Field f, final AnnotatedType declaringType) {
        return getFieldType(f, declaringType, VarMap.MappingMode.ALLOW_INCOMPLETE);
    }
    
    public static Type getFieldType(final Field f, final Type type) {
        return getFieldType(f, annotate(type)).getType();
    }
    
    private static AnnotatedType getFieldType(final Field f, final AnnotatedType declaringType, final VarMap.MappingMode mappingMode) {
        final AnnotatedType returnType = f.getAnnotatedType();
        final AnnotatedType exactDeclaringType = getExactSuperType(capture(declaringType), f.getDeclaringClass());
        if (exactDeclaringType == null) {
            throw new IllegalArgumentException("The field " + f + " is not a member of type " + declaringType);
        }
        return mapTypeParameters(returnType, exactDeclaringType, mappingMode);
    }
    
    public static AnnotatedType[] getExactParameterTypes(final Executable exe, final AnnotatedType declaringType) {
        return getParameterTypes(exe, declaringType, VarMap.MappingMode.EXACT);
    }
    
    public static Type[] getExactParameterTypes(final Executable exe, final Type declaringType) {
        return mapArray(getExactParameterTypes(exe, annotate(declaringType)), Type[]::new, AnnotatedType::getType);
    }
    
    public static AnnotatedType[] getParameterTypes(final Executable exe, final AnnotatedType declaringType) {
        return getParameterTypes(exe, declaringType, VarMap.MappingMode.ALLOW_INCOMPLETE);
    }
    
    public static Type[] getParameterTypes(final Executable exe, final Type declaringType) {
        return mapArray(getParameterTypes(exe, annotate(declaringType)), Type[]::new, AnnotatedType::getType);
    }
    
    private static AnnotatedType[] getParameterTypes(final Executable exe, final AnnotatedType declaringType, final VarMap.MappingMode mappingMode) {
        final AnnotatedType[] parameterTypes = exe.getAnnotatedParameterTypes();
        final AnnotatedType exactDeclaringType = getExactSuperType(capture(declaringType), exe.getDeclaringClass());
        if (exactDeclaringType == null) {
            throw new IllegalArgumentException("The method/constructor " + exe + " is not a member of type " + declaringType);
        }
        final AnnotatedType[] result = new AnnotatedType[parameterTypes.length];
        for (int i = 0; i < parameterTypes.length; ++i) {
            result[i] = mapTypeParameters(parameterTypes[i], exactDeclaringType, mappingMode);
        }
        return result;
    }
    
    public static AnnotatedType capture(final AnnotatedType type) {
        if (type instanceof AnnotatedParameterizedType) {
            return capture((AnnotatedParameterizedType)type);
        }
        return type;
    }
    
    public static AnnotatedParameterizedType capture(final AnnotatedParameterizedType type) {
        final VarMap varMap = new VarMap();
        final List<AnnotatedCaptureTypeImpl> toInit = new ArrayList<AnnotatedCaptureTypeImpl>();
        final Class<?> clazz = (Class<?>)((ParameterizedType)type.getType()).getRawType();
        final AnnotatedType[] arguments = type.getAnnotatedActualTypeArguments();
        final TypeVariable<?>[] vars = clazz.getTypeParameters();
        final AnnotatedType[] capturedArguments = new AnnotatedType[arguments.length];
        assert arguments.length == vars.length;
        for (int i = 0; i < arguments.length; ++i) {
            AnnotatedType argument = arguments[i];
            if (argument instanceof AnnotatedWildcardType) {
                final AnnotatedCaptureTypeImpl captured = (AnnotatedCaptureTypeImpl)(argument = new AnnotatedCaptureTypeImpl((AnnotatedWildcardType)argument, new AnnotatedTypeVariableImpl(vars[i])));
                toInit.add(captured);
            }
            capturedArguments[i] = argument;
            varMap.add(vars[i], argument);
        }
        for (final AnnotatedCaptureTypeImpl captured2 : toInit) {
            captured2.init(varMap);
        }
        final ParameterizedType inner = (ParameterizedType)type.getType();
        final AnnotatedType ownerType = (inner.getOwnerType() == null) ? null : capture(annotate(inner.getOwnerType()));
        final Type[] rawArgs = mapArray(capturedArguments, Type[]::new, AnnotatedType::getType);
        final ParameterizedType nn = new ParameterizedTypeImpl(clazz, rawArgs, (ownerType == null) ? null : ownerType.getType());
        return new AnnotatedParameterizedTypeImpl(nn, type.getAnnotations(), capturedArguments);
    }
    
    public static String getTypeName(final Type type) {
        if (type instanceof Class) {
            final Class<?> clazz = (Class<?>)type;
            return clazz.isArray() ? (getTypeName(clazz.getComponentType()) + "[]") : clazz.getName();
        }
        return type.toString();
    }
    
    public static List<Class<?>> getUpperBoundClassAndInterfaces(final Type type) {
        final LinkedHashSet<Class<?>> result = new LinkedHashSet<Class<?>>();
        buildUpperBoundClassAndInterfaces(type, result);
        return new ArrayList<Class<?>>(result);
    }
    
    private static AnnotatedType annotate(final Type type, final boolean expandGenerics) {
        return annotate(type, expandGenerics, new HashMap<CaptureCacheKey, AnnotatedType>());
    }
    
    public static AnnotatedType annotate(final Type type) {
        return annotate(type, false);
    }
    
    public static AnnotatedType annotate(final Type type, final Annotation[] annotations) {
        return updateAnnotations(annotate(type), annotations);
    }
    
    private static AnnotatedType annotate(final Type type, final boolean expandGenerics, final Map<CaptureCacheKey, AnnotatedType> cache) {
        if (type instanceof ParameterizedType) {
            final ParameterizedType parameterized = (ParameterizedType)type;
            final AnnotatedType[] params = new AnnotatedType[parameterized.getActualTypeArguments().length];
            for (int i = 0; i < params.length; ++i) {
                final AnnotatedType param = annotate(parameterized.getActualTypeArguments()[i], expandGenerics, cache);
                params[i] = updateAnnotations(param, erase(type).getTypeParameters()[i].getAnnotations());
            }
            return new AnnotatedParameterizedTypeImpl(parameterized, erase(type).getAnnotations(), params);
        }
        if (type instanceof CaptureType) {
            final CaptureCacheKey key = new CaptureCacheKey((CaptureType)type);
            if (cache.containsKey(key)) {
                return cache.get(key);
            }
            final CaptureType capture = (CaptureType)type;
            final AnnotatedCaptureType annotatedCapture = new AnnotatedCaptureTypeImpl(capture, (AnnotatedWildcardType)annotate(capture.getWildcardType(), expandGenerics, cache), (AnnotatedTypeVariable)annotate(capture.getTypeVariable(), expandGenerics, cache));
            cache.put(new CaptureCacheKey(capture), annotatedCapture);
            final AnnotatedType[] upperBounds = mapArray(capture.getUpperBounds(), AnnotatedType[]::new, bound -> annotate(bound, expandGenerics, cache));
            annotatedCapture.setAnnotatedUpperBounds(upperBounds);
            return annotatedCapture;
        }
        else {
            if (type instanceof WildcardType) {
                final WildcardType wildcard = (WildcardType)type;
                final AnnotatedType[] lowerBounds = mapArray(wildcard.getLowerBounds(), AnnotatedType[]::new, bound -> annotate(bound, expandGenerics, cache));
                final AnnotatedType[] upperBounds2 = mapArray(wildcard.getUpperBounds(), AnnotatedType[]::new, bound -> annotate(bound, expandGenerics, cache));
                return new AnnotatedWildcardTypeImpl(wildcard, erase(type).getAnnotations(), lowerBounds, upperBounds2);
            }
            if (type instanceof TypeVariable) {
                return new AnnotatedTypeVariableImpl((TypeVariable<?>)type);
            }
            if (type instanceof GenericArrayType) {
                final GenericArrayType genArray = (GenericArrayType)type;
                return new AnnotatedArrayTypeImpl(genArray, new Annotation[0], annotate(genArray.getGenericComponentType(), expandGenerics, cache));
            }
            if (!(type instanceof Class)) {
                throw new IllegalArgumentException("Unrecognized type: " + type.getTypeName());
            }
            final Class<?> clazz = (Class<?>)type;
            if (clazz.isArray()) {
                final Class<?> componentClass = clazz.getComponentType();
                return AnnotatedArrayTypeImpl.createArrayType(new AnnotatedTypeImpl(componentClass, componentClass.getAnnotations()), new Annotation[0]);
            }
            if (clazz.getTypeParameters().length > 0 && expandGenerics) {
                return expandClassGenerics(clazz);
            }
            return new AnnotatedTypeImpl(clazz, clazz.getAnnotations());
        }
    }
    
    public static <T extends AnnotatedType> T replaceAnnotations(final T original, final Annotation[] annotations) {
        if (original instanceof AnnotatedParameterizedType) {
            return (T)new AnnotatedParameterizedTypeImpl((ParameterizedType)original.getType(), annotations, ((AnnotatedParameterizedType)original).getAnnotatedActualTypeArguments());
        }
        if (original instanceof AnnotatedCaptureType) {
            final AnnotatedCaptureTypeImpl capture = (AnnotatedCaptureTypeImpl)original;
            return (T)capture.setAnnotations(annotations);
        }
        if (original instanceof AnnotatedWildcardType) {
            return (T)new AnnotatedWildcardTypeImpl((WildcardType)original.getType(), annotations, ((AnnotatedWildcardType)original).getAnnotatedLowerBounds(), ((AnnotatedWildcardType)original).getAnnotatedUpperBounds());
        }
        if (original instanceof AnnotatedTypeVariableImpl) {
            return (T)((AnnotatedTypeVariableImpl)original).setAnnotations(annotations);
        }
        if (original instanceof AnnotatedTypeVariable) {
            return (T)new AnnotatedTypeVariableImpl((TypeVariable<?>)original.getType(), annotations);
        }
        if (original instanceof AnnotatedArrayType) {
            return (T)new AnnotatedArrayTypeImpl(original.getType(), annotations, ((AnnotatedArrayType)original).getAnnotatedGenericComponentType());
        }
        return (T)new AnnotatedTypeImpl(original.getType(), annotations);
    }
    
    public static <T extends AnnotatedType> T updateAnnotations(final T original, final Annotation[] annotations) {
        if (annotations == null || annotations.length == 0 || Arrays.equals(original.getAnnotations(), annotations)) {
            return original;
        }
        return (T)replaceAnnotations((AnnotatedType)original, merge(new Annotation[][] { original.getAnnotations(), annotations }));
    }
    
    public static <T extends AnnotatedType> T mergeAnnotations(final T t1, final T t2) {
        final Annotation[] merged = merge(new Annotation[][] { t1.getAnnotations(), t2.getAnnotations() });
        if (t1 instanceof AnnotatedParameterizedType) {
            final AnnotatedType[] p1 = ((AnnotatedParameterizedType)t1).getAnnotatedActualTypeArguments();
            final AnnotatedType[] p2 = ((AnnotatedParameterizedType)t2).getAnnotatedActualTypeArguments();
            final AnnotatedType[] params = new AnnotatedType[p1.length];
            for (int i = 0; i < p1.length; ++i) {
                params[i] = mergeAnnotations(p1[i], p2[i]);
            }
            return (T)new AnnotatedParameterizedTypeImpl((ParameterizedType)t1.getType(), merged, params);
        }
        if (t1 instanceof AnnotatedWildcardType) {
            final AnnotatedType[] l1 = ((AnnotatedWildcardType)t1).getAnnotatedLowerBounds();
            final AnnotatedType[] l2 = ((AnnotatedWildcardType)t2).getAnnotatedLowerBounds();
            final AnnotatedType[] lowerBounds = new AnnotatedType[l1.length];
            for (int i = 0; i < l1.length; ++i) {
                lowerBounds[i] = mergeAnnotations(l1[i], l2[i]);
            }
            final AnnotatedType[] u1 = ((AnnotatedWildcardType)t1).getAnnotatedUpperBounds();
            final AnnotatedType[] u2 = ((AnnotatedWildcardType)t2).getAnnotatedUpperBounds();
            final AnnotatedType[] upperBounds = new AnnotatedType[u1.length];
            for (int j = 0; j < u1.length; ++j) {
                upperBounds[j] = mergeAnnotations(u1[j], u2[j]);
            }
            return (T)new AnnotatedWildcardTypeImpl((WildcardType)t1.getType(), merged, lowerBounds, upperBounds);
        }
        if (t1 instanceof AnnotatedTypeVariable) {
            return (T)new AnnotatedTypeVariableImpl((TypeVariable<?>)t1.getType(), merged);
        }
        if (t1 instanceof AnnotatedArrayType) {
            final AnnotatedType componentType = mergeAnnotations(((AnnotatedArrayType)t1).getAnnotatedGenericComponentType(), ((AnnotatedArrayType)t2).getAnnotatedGenericComponentType());
            return (T)new AnnotatedArrayTypeImpl(t1.getType(), merged, componentType);
        }
        return (T)new AnnotatedTypeImpl(t1.getType(), merged);
    }
    
    public static AnnotatedParameterizedType replaceParameters(final AnnotatedParameterizedType type, final AnnotatedType[] typeParameters) {
        return replaceParameters(type, new Annotation[0], typeParameters);
    }
    
    private static AnnotatedParameterizedType replaceParameters(final AnnotatedParameterizedType type, final Annotation[] annotations, final AnnotatedType[] typeParameters) {
        final Type[] rawArguments = mapArray(typeParameters, Type[]::new, AnnotatedType::getType);
        final ParameterizedType inner = (ParameterizedType)type.getType();
        final ParameterizedType rawType = (ParameterizedType)TypeFactory.parameterizedInnerClass(inner.getOwnerType(), erase(inner), rawArguments);
        return new AnnotatedParameterizedTypeImpl(rawType, merge(new Annotation[][] { type.getAnnotations(), annotations }), typeParameters);
    }
    
    public static <T extends AnnotatedType> T toCanonical(final T type) {
        return toCanonical(type, Function.identity());
    }
    
    public static <T extends AnnotatedType> T toCanonicalBoxed(final T type) {
        return toCanonical(type, GenericTypeReflector::box);
    }
    
    private static <T extends AnnotatedType> T toCanonical(final T type, final Function<Type, Type> leafTransformer) {
        return (T)transform(type, new TypeVisitor() {
            @Override
            protected AnnotatedType visitClass(final AnnotatedType type) {
                Annotation[] annotations = type.getAnnotations();
                final Class<?> raw = (Class<?>)type.getType();
                annotations = GenericTypeReflector.merge(new Annotation[][] { annotations, raw.getAnnotations() });
                return new AnnotatedTypeImpl(leafTransformer.apply(type.getType()), annotations);
            }
            
            @Override
            protected AnnotatedType visitArray(final AnnotatedArrayType type) {
                return new AnnotatedArrayTypeImpl(leafTransformer.apply(type.getType()), type.getAnnotations(), GenericTypeReflector.transform(type.getAnnotatedGenericComponentType(), this));
            }
            
            @Override
            protected AnnotatedType visitParameterizedType(final AnnotatedParameterizedType type) {
                final AnnotatedType[] params = Arrays.stream(type.getAnnotatedActualTypeArguments()).map(param -> GenericTypeReflector.transform(param, this)).toArray(AnnotatedType[]::new);
                final Class<?> raw = (Class<?>)((ParameterizedType)type.getType()).getRawType();
                return replaceParameters(type, raw.getAnnotations(), params);
            }
        });
    }
    
    private static AnnotatedType expandGenerics(final AnnotatedType type) {
        return transform(type, new TypeVisitor() {
            public AnnotatedType visitClass(final AnnotatedType type) {
                final Class<?> clazz = (Class<?>)type.getType();
                if (clazz.getTypeParameters().length > 0) {
                    return expandClassGenerics(clazz);
                }
                return type;
            }
        });
    }
    
    public static AnnotatedType transform(final AnnotatedType type, final TypeVisitor visitor) {
        if (type instanceof AnnotatedParameterizedType) {
            return visitor.visitParameterizedType((AnnotatedParameterizedType)type);
        }
        if (type instanceof AnnotatedWildcardType) {
            return visitor.visitWildcardType((AnnotatedWildcardType)type);
        }
        if (type instanceof AnnotatedTypeVariable) {
            return visitor.visitVariable((AnnotatedTypeVariable)type);
        }
        if (type instanceof AnnotatedArrayType) {
            return visitor.visitArray((AnnotatedArrayType)type);
        }
        if (type instanceof AnnotatedCaptureType) {
            return visitor.visitCaptureType((AnnotatedCaptureType)type);
        }
        if (type.getType() instanceof Class) {
            return visitor.visitClass(type);
        }
        return visitor.visitUnmatched(type);
    }
    
    public static AnnotatedType reduceBounded(final AnnotatedType type) {
        final AnnotatedType capture = capture(type);
        return transform(capture, new TypeVisitor() {
            @Override
            protected AnnotatedType visitVariable(final AnnotatedTypeVariable type) {
                return GenericTypeReflector.updateAnnotations(GenericTypeReflector.transform(type.getAnnotatedBounds()[0], this), type.getAnnotations());
            }
            
            @Override
            protected AnnotatedType visitWildcardType(final AnnotatedWildcardType type) {
                return (type.getAnnotatedLowerBounds().length > 0) ? GenericTypeReflector.updateAnnotations(GenericTypeReflector.transform(type.getAnnotatedLowerBounds()[0], this), type.getAnnotations()) : GenericTypeReflector.updateAnnotations(GenericTypeReflector.transform(type.getAnnotatedUpperBounds()[0], this), type.getAnnotations());
            }
            
            @Override
            protected AnnotatedType visitCaptureType(final AnnotatedCaptureType type) {
                final AnnotatedType bound = (type.getAnnotatedLowerBounds().length > 0) ? type.getAnnotatedLowerBounds()[0] : type.getAnnotatedUpperBounds()[0];
                if (bound instanceof AnnotatedParameterizedType) {
                    final AnnotatedType[] annotatedActualTypeArguments;
                    final AnnotatedType[] typeArguments = annotatedActualTypeArguments = ((AnnotatedParameterizedType)bound).getAnnotatedActualTypeArguments();
                    for (final AnnotatedType typeArgument : annotatedActualTypeArguments) {
                        if (type.equals(typeArgument)) {
                            final ParameterizedType parameterizedType = (ParameterizedType)bound.getType();
                            return GenericTypeReflector.annotate(parameterizedType.getRawType(), GenericTypeReflector.merge(new Annotation[][] { type.getAnnotations(), bound.getAnnotations() }));
                        }
                    }
                }
                return GenericTypeReflector.updateAnnotations(GenericTypeReflector.transform(bound, this), type.getAnnotations());
            }
        });
    }
    
    private static AnnotatedParameterizedType expandClassGenerics(final Class<?> type) {
        final ParameterizedType inner = new ParameterizedTypeImpl(type, type.getTypeParameters(), type.getDeclaringClass());
        final AnnotatedType[] params = mapArray(type.getTypeParameters(), AnnotatedType[]::new, GenericTypeReflector::annotate);
        return new AnnotatedParameterizedTypeImpl(inner, type.getAnnotations(), params);
    }
    
    public static Annotation[] merge(final Annotation[]... annotations) {
        final Set<Annotation> result = new LinkedHashSet<Annotation>();
        for (final Annotation[] array : annotations) {
            final Annotation[] annos = array;
            for (final Annotation anno : array) {
                result.add(anno);
            }
        }
        return result.toArray(new Annotation[0]);
    }
    
    static boolean typeArraysEqual(final AnnotatedType[] t1, final AnnotatedType[] t2) {
        if (t1 == t2) {
            return true;
        }
        if (t1 == null) {
            return false;
        }
        if (t2 == null) {
            return false;
        }
        if (t1.length != t2.length) {
            return false;
        }
        for (int i = 0; i < t1.length; ++i) {
            if (!t1[i].getType().equals(t2[i].getType()) || !Arrays.equals(t1[i].getAnnotations(), t2[i].getAnnotations())) {
                return false;
            }
        }
        return true;
    }
    
    public static int hashCode(final AnnotatedType... types) {
        final int typeHash = Arrays.stream(types).mapToInt(t -> t.getType().hashCode()).reduce(0, (x, y) -> 127 * x ^ y);
        final int annotationHash = hashCode(Arrays.stream(types).flatMap(t -> Arrays.stream(t.getAnnotations())));
        return 31 * typeHash ^ annotationHash;
    }
    
    static int hashCode(final Stream<Annotation> annotations) {
        return annotations.mapToInt(a -> 31 * a.annotationType().hashCode() ^ a.hashCode()).reduce(0, (x, y) -> 127 * x ^ y);
    }
    
    public static boolean equals(AnnotatedType t1, AnnotatedType t2) {
        Objects.requireNonNull(t1);
        Objects.requireNonNull(t2);
        t1 = toCanonical(t1);
        t2 = toCanonical(t2);
        return t1.equals(t2);
    }
    
    private static void buildUpperBoundClassAndInterfaces(final Type type, final Set<Class<?>> result) {
        if (type instanceof ParameterizedType || type instanceof Class) {
            result.add(erase(type));
            return;
        }
        for (final AnnotatedType superType : getExactDirectSuperTypes(annotate(type))) {
            buildUpperBoundClassAndInterfaces(superType.getType(), result);
        }
    }
    
    private static <I, O> O[] mapArray(final I[] array, final IntFunction<O[]> resultCtor, final Function<I, O> mapper) {
        final O[] result = resultCtor.apply(array.length);
        for (int i = 0; i < array.length; ++i) {
            result[i] = mapper.apply(array[i]);
        }
        return result;
    }
    
    static {
        UNBOUND_WILDCARD = new WildcardTypeImpl(new Type[] { Object.class }, new Type[0]);
        final Map<Class<?>, Class<?>> boxTypes = new HashMap<Class<?>, Class<?>>();
        boxTypes.put(Boolean.TYPE, Boolean.class);
        boxTypes.put(Byte.TYPE, Byte.class);
        boxTypes.put(Character.TYPE, Character.class);
        boxTypes.put(Double.TYPE, Double.class);
        boxTypes.put(Float.TYPE, Float.class);
        boxTypes.put(Integer.TYPE, Integer.class);
        boxTypes.put(Long.TYPE, Long.class);
        boxTypes.put(Short.TYPE, Short.class);
        boxTypes.put(Void.TYPE, Void.class);
        BOX_TYPES = Collections.unmodifiableMap((Map<? extends Class<?>, ? extends Class<?>>)boxTypes);
    }
    
    static class CaptureCacheKey
    {
        CaptureType capture;
        
        CaptureCacheKey(final CaptureType capture) {
            this.capture = capture;
        }
        
        @Override
        public int hashCode() {
            return 127 * this.capture.getWildcardType().hashCode() ^ this.capture.getTypeVariable().hashCode();
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CaptureCacheKey)) {
                return false;
            }
            final CaptureType that = ((CaptureCacheKey)obj).capture;
            return this.capture == that || (this.capture.getWildcardType().equals(that.getWildcardType()) && this.capture.getTypeVariable().equals(that.getTypeVariable()) && Arrays.equals(this.capture.getUpperBounds(), that.getUpperBounds()));
        }
    }
    
    private static class AnnotatedCaptureCacheKey
    {
        AnnotatedCaptureType capture;
        CaptureType raw;
        
        AnnotatedCaptureCacheKey(final AnnotatedCaptureType capture) {
            this.capture = capture;
            this.raw = (CaptureType)capture.getType();
        }
        
        @Override
        public int hashCode() {
            return 127 * this.raw.getWildcardType().hashCode() ^ this.raw.getTypeVariable().hashCode() ^ GenericTypeReflector.hashCode(Arrays.stream(this.capture.getAnnotations()));
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AnnotatedCaptureCacheKey)) {
                return false;
            }
            final AnnotatedCaptureCacheKey that = (AnnotatedCaptureCacheKey)obj;
            return this.capture == that.capture || (new CaptureCacheKey(this.raw).equals(new CaptureCacheKey(that.raw)) && Arrays.equals(this.capture.getAnnotations(), that.capture.getAnnotations()));
        }
    }
}
