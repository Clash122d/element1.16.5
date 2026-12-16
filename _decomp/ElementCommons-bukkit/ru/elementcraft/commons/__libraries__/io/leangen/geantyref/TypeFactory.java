// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.leangen.geantyref;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import java.util.Collections;
import java.util.Map;
import java.lang.reflect.AnnotatedArrayType;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.Modifier;
import java.lang.reflect.AnnotatedParameterizedType;
import java.lang.reflect.ParameterizedType;
import java.util.function.Function;
import java.util.Arrays;
import java.lang.reflect.AnnotatedType;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;

public class TypeFactory
{
    private static final WildcardType UNBOUND_WILDCARD;
    
    public static Type parameterizedClass(final Class<?> clazz, final Type... arguments) {
        return parameterizedInnerClass(null, clazz, arguments);
    }
    
    public static AnnotatedType annotatedClass(final Class<?> clazz, final Annotation[] annotations) {
        return parameterizedAnnotatedClass(clazz, annotations, new AnnotatedType[0]);
    }
    
    public static AnnotatedType parameterizedAnnotatedClass(final Class<?> clazz, final Annotation[] annotations, final AnnotatedType... arguments) {
        return parameterizedAnnotatedInnerClass(null, clazz, annotations, arguments);
    }
    
    public static AnnotatedType annotatedInnerClass(final Type owner, final Class<?> clazz, final Annotation[] annotations) {
        return parameterizedAnnotatedInnerClass(owner, clazz, annotations, new AnnotatedType[0]);
    }
    
    public static AnnotatedType parameterizedAnnotatedInnerClass(final Type owner, final Class<?> clazz, final Annotation[] annotations, final AnnotatedType... arguments) {
        if (arguments == null || arguments.length == 0) {
            return GenericTypeReflector.annotate(clazz, annotations);
        }
        final Type[] typeArguments = Arrays.stream(arguments).map((Function<? super AnnotatedType, ?>)AnnotatedType::getType).toArray(Type[]::new);
        return new AnnotatedParameterizedTypeImpl((ParameterizedType)parameterizedInnerClass(owner, clazz, typeArguments), annotations, arguments);
    }
    
    public static AnnotatedParameterizedType parameterizedAnnotatedType(final ParameterizedType type, final Annotation[] typeAnnotations, final Annotation[]... argumentAnnotations) {
        if (argumentAnnotations == null || argumentAnnotations.length == 0) {
            return (AnnotatedParameterizedType)GenericTypeReflector.annotate(type, typeAnnotations);
        }
        final AnnotatedType[] typeArguments = new AnnotatedType[type.getActualTypeArguments().length];
        for (int i = 0; i < typeArguments.length; ++i) {
            final Annotation[] annotations = (Annotation[])((argumentAnnotations.length > i) ? argumentAnnotations[i] : null);
            typeArguments[i] = GenericTypeReflector.annotate(type.getActualTypeArguments()[i], annotations);
        }
        return (AnnotatedParameterizedType)parameterizedAnnotatedClass(GenericTypeReflector.erase(type), typeAnnotations, typeArguments);
    }
    
    public static Type innerClass(final Type owner, final Class<?> clazz) {
        return parameterizedInnerClass(owner, clazz, (Type[])null);
    }
    
    public static Type parameterizedInnerClass(final Type owner, final Class<?> clazz, Type... arguments) {
        if (clazz.getDeclaringClass() == null && owner != null) {
            throw new IllegalArgumentException("Cannot specify an owner type for a top level class");
        }
        final Type realOwner = transformOwner(owner, clazz);
        if (arguments == null) {
            if (clazz.getTypeParameters().length != 0) {
                return clazz;
            }
            arguments = new Type[0];
        }
        else if (arguments.length != clazz.getTypeParameters().length) {
            throw new IllegalArgumentException("Incorrect number of type arguments for [" + clazz + "]: expected " + clazz.getTypeParameters().length + ", but got " + arguments.length);
        }
        if (!GenericTypeReflector.isMissingTypeParameters(clazz)) {
            return clazz;
        }
        if (realOwner != null && !Modifier.isStatic(clazz.getModifiers()) && GenericTypeReflector.isMissingTypeParameters(realOwner)) {
            return clazz;
        }
        final ParameterizedType result = new ParameterizedTypeImpl(clazz, arguments, realOwner);
        checkParametersWithinBound(result);
        return result;
    }
    
    private static void checkParametersWithinBound(final ParameterizedType type) {
        final Type[] arguments = type.getActualTypeArguments();
        final TypeVariable<?>[] typeParameters = ((Class)type.getRawType()).getTypeParameters();
        final VarMap varMap = new VarMap(type);
        for (int i = 0; i < arguments.length; ++i) {
            for (final Type bound : typeParameters[i].getBounds()) {
                final Type replacedBound = varMap.map(bound);
                if (arguments[i] instanceof WildcardType) {
                    final WildcardType wildcardTypeParameter = (WildcardType)arguments[i];
                    for (final Type wildcardUpperBound : wildcardTypeParameter.getUpperBounds()) {
                        if (!couldHaveCommonSubtype(replacedBound, wildcardUpperBound)) {
                            throw new TypeArgumentNotInBoundException(arguments[i], typeParameters[i], bound);
                        }
                    }
                    for (final Type wildcardLowerBound : wildcardTypeParameter.getLowerBounds()) {
                        if (!GenericTypeReflector.isSuperType(replacedBound, wildcardLowerBound)) {
                            throw new TypeArgumentNotInBoundException(arguments[i], typeParameters[i], bound);
                        }
                    }
                }
                else if (!GenericTypeReflector.isSuperType(replacedBound, arguments[i])) {
                    throw new TypeArgumentNotInBoundException(arguments[i], typeParameters[i], bound);
                }
            }
        }
    }
    
    private static boolean couldHaveCommonSubtype(final Type type1, final Type type2) {
        final Class<?> erased1 = GenericTypeReflector.erase(type1);
        final Class<?> erased2 = GenericTypeReflector.erase(type2);
        return erased1.isInterface() || erased2.isInterface() || erased1.isAssignableFrom(erased2) || erased2.isAssignableFrom(erased1);
    }
    
    private static Type transformOwner(final Type givenOwner, final Class<?> clazz) {
        if (givenOwner == null) {
            return clazz.getDeclaringClass();
        }
        final Type transformedOwner = GenericTypeReflector.getExactSuperType(GenericTypeReflector.annotate(givenOwner).getType(), clazz.getDeclaringClass());
        if (transformedOwner == null) {
            throw new IllegalArgumentException("Given owner type [" + givenOwner + "] is not appropriate for [" + clazz + "]: it should be a subtype of " + clazz.getDeclaringClass());
        }
        if (Modifier.isStatic(clazz.getModifiers())) {
            return GenericTypeReflector.erase(transformedOwner);
        }
        return transformedOwner;
    }
    
    public static WildcardType unboundWildcard() {
        return TypeFactory.UNBOUND_WILDCARD;
    }
    
    public static WildcardType wildcardExtends(final Type upperBound) {
        if (upperBound == null) {
            throw new NullPointerException();
        }
        return new WildcardTypeImpl(new Type[] { upperBound }, new Type[0]);
    }
    
    public static WildcardType wildcardSuper(final Type lowerBound) {
        if (lowerBound == null) {
            throw new NullPointerException();
        }
        return new WildcardTypeImpl(new Type[] { Object.class }, new Type[] { lowerBound });
    }
    
    public static Type arrayOf(final Type componentType) {
        return GenericArrayTypeImpl.createArrayType(componentType);
    }
    
    public static AnnotatedArrayType arrayOf(final AnnotatedType componentType, final Annotation[] annotations) {
        return AnnotatedArrayTypeImpl.createArrayType(componentType, annotations);
    }
    
    public static <A extends Annotation> A annotation(final Class<A> annotationType, final Map<String, Object> values) throws AnnotationFormatException {
        return (A)Proxy.newProxyInstance(annotationType.getClassLoader(), new Class[] { annotationType }, new AnnotationInvocationHandler(annotationType, (values == null) ? Collections.emptyMap() : values));
    }
    
    static {
        UNBOUND_WILDCARD = new WildcardTypeImpl(new Type[] { Object.class }, new Type[0]);
    }
}
