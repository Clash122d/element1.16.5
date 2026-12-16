// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

import java.util.function.Function;

final class DescriptorReconstruction
{
    static String fieldDescriptor(final FieldInfo field, final Function<String, Type> typeVariableSubstitution) {
        final FieldInternal internal = field.fieldInternal();
        final StringBuilder result = new StringBuilder();
        typeDescriptor(internal.type(), typeVariableSubstitution, result);
        return result.toString();
    }
    
    static String methodDescriptor(final MethodInfo method, final Function<String, Type> typeVariableSubstitution) {
        final MethodInternal internal = method.methodInternal();
        final StringBuilder result = new StringBuilder();
        result.append('(');
        for (final Type parameterType : internal.parameterTypesArray()) {
            typeDescriptor(parameterType, typeVariableSubstitution, result);
        }
        result.append(')');
        typeDescriptor(internal.returnType(), typeVariableSubstitution, result);
        return result.toString();
    }
    
    static String recordComponentDescriptor(final RecordComponentInfo recordComponent, final Function<String, Type> typeVariableSubstitution) {
        final RecordComponentInternal internal = recordComponent.recordComponentInternal();
        final StringBuilder result = new StringBuilder();
        typeDescriptor(internal.type(), typeVariableSubstitution, result);
        return result.toString();
    }
    
    static void typeDescriptor(final Type type, final Function<String, Type> substitution, final StringBuilder result) {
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
                    case CHAR: {
                        result.append('C');
                        return;
                    }
                    default: {
                        throw new IllegalArgumentException("unkown primitive type " + primitive);
                    }
                }
                break;
            }
            case ARRAY: {
                final ArrayType arrayType = type.asArrayType();
                for (int i = 0; i < arrayType.dimensions(); ++i) {
                    result.append('[');
                }
                typeDescriptor(arrayType.component(), substitution, result);
                break;
            }
            case CLASS:
            case PARAMETERIZED_TYPE:
            case WILDCARD_TYPE: {
                objectTypeDescriptor(type.name(), result);
                break;
            }
            case TYPE_VARIABLE: {
                typeVariableDescriptor(type, type.asTypeVariable().identifier(), substitution, result);
                break;
            }
            case UNRESOLVED_TYPE_VARIABLE: {
                typeVariableDescriptor(type, type.asUnresolvedTypeVariable().identifier(), substitution, result);
                break;
            }
            case TYPE_VARIABLE_REFERENCE: {
                typeVariableDescriptor(type, type.asTypeVariableReference().identifier(), substitution, result);
                break;
            }
            default: {
                throw new IllegalArgumentException("unknown type " + type);
            }
        }
    }
    
    static void objectTypeDescriptor(final DotName name, final StringBuilder result) {
        result.append('L').append(name.toString('/')).append(';');
    }
    
    private static void typeVariableDescriptor(final Type typeVariable, final String typeVariableIdentifier, final Function<String, Type> substitution, final StringBuilder result) {
        final Type type = (substitution == null) ? null : substitution.apply(typeVariableIdentifier);
        if (type == null || type == typeVariable) {
            objectTypeDescriptor(typeVariable.name(), result);
        }
        else {
            typeDescriptor(type, substitution, result);
        }
    }
}
