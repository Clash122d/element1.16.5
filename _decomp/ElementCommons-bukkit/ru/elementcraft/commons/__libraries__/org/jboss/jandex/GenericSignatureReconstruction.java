// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

import java.util.List;
import java.util.function.Function;
import java.util.Iterator;

final class GenericSignatureReconstruction
{
    static boolean requiresGenericSignature(final ClassInfo clazz) {
        if (!clazz.typeParameters().isEmpty()) {
            return true;
        }
        final Type superType = clazz.superClassType();
        if (superType.kind() == Type.Kind.PARAMETERIZED_TYPE) {
            return true;
        }
        for (final Type superType2 : clazz.interfaceTypes()) {
            if (superType2.kind() == Type.Kind.PARAMETERIZED_TYPE) {
                return true;
            }
        }
        return false;
    }
    
    static boolean requiresGenericSignature(final MethodInfo method) {
        if (!method.typeParameters().isEmpty()) {
            return true;
        }
        if (requiresGenericSignature(method.returnType())) {
            return true;
        }
        for (final Type parameterType : method.parameterTypes()) {
            if (requiresGenericSignature(parameterType)) {
                return true;
            }
        }
        return hasThrowsSignature(method);
    }
    
    static boolean requiresGenericSignature(final FieldInfo field) {
        return requiresGenericSignature(field.type());
    }
    
    static boolean requiresGenericSignature(final RecordComponentInfo recordComponent) {
        return requiresGenericSignature(recordComponent.type());
    }
    
    private static boolean requiresGenericSignature(final Type type) {
        return type.kind() == Type.Kind.TYPE_VARIABLE || type.kind() == Type.Kind.UNRESOLVED_TYPE_VARIABLE || type.kind() == Type.Kind.PARAMETERIZED_TYPE;
    }
    
    static String reconstructGenericSignature(final ClassInfo clazz, final Function<String, Type> typeVariableSubstitution) {
        final StringBuilder result = new StringBuilder();
        if (!clazz.typeParameters().isEmpty()) {
            typeParametersSignature(clazz.typeParameters(), typeVariableSubstitution, result);
        }
        typeSignature(clazz.superClassType(), typeVariableSubstitution, result);
        for (final Type interfaceType : clazz.interfaceTypes()) {
            typeSignature(interfaceType, typeVariableSubstitution, result);
        }
        return result.toString();
    }
    
    static String reconstructGenericSignature(final MethodInfo method, final Function<String, Type> typeVariableSubstitution) {
        final StringBuilder result = new StringBuilder();
        if (!method.typeParameters().isEmpty()) {
            typeParametersSignature(method.typeParameters(), typeVariableSubstitution, result);
        }
        result.append('(');
        for (final Type parameter : method.parameterTypes()) {
            typeSignature(parameter, typeVariableSubstitution, result);
        }
        result.append(')');
        typeSignature(method.returnType(), typeVariableSubstitution, result);
        if (hasThrowsSignature(method)) {
            for (final Type exception : method.exceptions()) {
                result.append('^');
                typeSignature(exception, typeVariableSubstitution, result);
            }
        }
        return result.toString();
    }
    
    static String reconstructGenericSignature(final FieldInfo field, final Function<String, Type> typeVariableSubstitution) {
        final StringBuilder result = new StringBuilder();
        typeSignature(field.type(), typeVariableSubstitution, result);
        return result.toString();
    }
    
    static String reconstructGenericSignature(final RecordComponentInfo recordComponent, final Function<String, Type> typeVariableSubstitution) {
        final StringBuilder result = new StringBuilder();
        typeSignature(recordComponent.type(), typeVariableSubstitution, result);
        return result.toString();
    }
    
    private static boolean hasThrowsSignature(final MethodInfo method) {
        for (final Type type : method.exceptions()) {
            if (type.kind() == Type.Kind.TYPE_VARIABLE || type.kind() == Type.Kind.UNRESOLVED_TYPE_VARIABLE) {
                return true;
            }
        }
        return false;
    }
    
    static void typeParametersSignature(final List<TypeVariable> typeParameters, final Function<String, Type> substitution, final StringBuilder result) {
        if (typeParameters.isEmpty()) {
            return;
        }
        result.append('<');
        for (final TypeVariable typeParameter : typeParameters) {
            result.append(typeParameter.identifier());
            if (typeParameter.hasImplicitObjectBound()) {
                result.append(':');
            }
            for (final Type bound : typeParameter.bounds()) {
                result.append(':');
                typeSignature(bound, substitution, result);
            }
        }
        result.append('>');
    }
    
    static void typeSignature(final Type type, final Function<String, Type> substitution, final StringBuilder result) {
        switch (type.kind()) {
            case VOID: {
                result.append('V');
                break;
            }
            case PRIMITIVE: {
                final PrimitiveType.Primitive primitive = type.asPrimitiveType().primitive();
                switch (primitive) {
                    case BOOLEAN: {
                        result.append('Z');
                        return;
                    }
                    case CHAR: {
                        result.append('C');
                        return;
                    }
                    case BYTE: {
                        result.append('B');
                        return;
                    }
                    case SHORT: {
                        result.append('S');
                        return;
                    }
                    case INT: {
                        result.append('I');
                        return;
                    }
                    case LONG: {
                        result.append('J');
                        return;
                    }
                    case FLOAT: {
                        result.append('F');
                        return;
                    }
                    case DOUBLE: {
                        result.append('D');
                        return;
                    }
                    default: {
                        throw new IllegalArgumentException("unkown primitive type " + primitive);
                    }
                }
                break;
            }
            case CLASS: {
                final ClassType classType = type.asClassType();
                result.append('L').append(classType.name().toString('/')).append(';');
                break;
            }
            case ARRAY: {
                final ArrayType arrayType = type.asArrayType();
                for (int i = 0; i < arrayType.dimensions(); ++i) {
                    result.append('[');
                }
                typeSignature(arrayType.component(), substitution, result);
                break;
            }
            case PARAMETERIZED_TYPE: {
                final ParameterizedType parameterizedType = type.asParameterizedType();
                final Type owner = parameterizedType.owner();
                if (owner != null && owner.kind() == Type.Kind.PARAMETERIZED_TYPE) {
                    typeSignature(owner, substitution, result);
                    assert result.charAt() == ';';
                    result.setCharAt();
                    result.append(parameterizedType.name().local());
                }
                else {
                    result.append('L').append(parameterizedType.name().toString('/'));
                }
                if (!parameterizedType.arguments().isEmpty()) {
                    result.append('<');
                    for (final Type argument : parameterizedType.arguments()) {
                        typeSignature(argument, substitution, result);
                    }
                    result.append('>');
                }
                result.append(';');
                break;
            }
            case TYPE_VARIABLE: {
                typeVariableSignature(type, type.asTypeVariable().identifier(), substitution, result);
                break;
            }
            case UNRESOLVED_TYPE_VARIABLE: {
                typeVariableSignature(type, type.asUnresolvedTypeVariable().identifier(), substitution, result);
                break;
            }
            case TYPE_VARIABLE_REFERENCE: {
                typeVariableSignature(type, type.asTypeVariableReference().identifier(), substitution, result);
                break;
            }
            case WILDCARD_TYPE: {
                final WildcardType wildcardType = type.asWildcardType();
                if (wildcardType.superBound() != null) {
                    result.append('-');
                    typeSignature(wildcardType.superBound(), substitution, result);
                    break;
                }
                if (ClassType.OBJECT_TYPE.equals(wildcardType.extendsBound())) {
                    result.append('*');
                    break;
                }
                result.append('+');
                typeSignature(wildcardType.extendsBound(), substitution, result);
                break;
            }
            default: {
                throw new IllegalArgumentException("unknown type " + type);
            }
        }
    }
    
    private static void typeVariableSignature(final Type typeVariable, final String typeVariableIdentifier, final Function<String, Type> substitution, final StringBuilder result) {
        final Type type = (substitution == null) ? null : substitution.apply(typeVariableIdentifier);
        if (type == null || type == typeVariable) {
            result.append('T').append(typeVariableIdentifier).append(';');
        }
        else {
            typeSignature(type, substitution, result);
        }
    }
}
