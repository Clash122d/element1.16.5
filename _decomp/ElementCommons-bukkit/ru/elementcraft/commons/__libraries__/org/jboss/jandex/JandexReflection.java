// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

public class JandexReflection
{
    public static Class<?> loadRawType(final Type type) {
        if (type == null) {
            return null;
        }
        switch (type.kind()) {
            case VOID: {
                return Void.TYPE;
            }
            case PRIMITIVE: {
                switch (type.asPrimitiveType().primitive()) {
                    case BOOLEAN: {
                        return Boolean.TYPE;
                    }
                    case BYTE: {
                        return Byte.TYPE;
                    }
                    case SHORT: {
                        return Short.TYPE;
                    }
                    case INT: {
                        return Integer.TYPE;
                    }
                    case LONG: {
                        return Long.TYPE;
                    }
                    case FLOAT: {
                        return Float.TYPE;
                    }
                    case DOUBLE: {
                        return Double.TYPE;
                    }
                    case CHAR: {
                        return Character.TYPE;
                    }
                    default: {
                        throw new IllegalArgumentException("Unknown primitive type: " + type);
                    }
                }
                break;
            }
            case CLASS:
            case PARAMETERIZED_TYPE:
            case ARRAY:
            case WILDCARD_TYPE:
            case TYPE_VARIABLE:
            case TYPE_VARIABLE_REFERENCE: {
                return load(type.name());
            }
            case UNRESOLVED_TYPE_VARIABLE: {
                return Object.class;
            }
            default: {
                throw new IllegalArgumentException("Unknown type: " + type);
            }
        }
    }
    
    public static Class<?> loadClass(final ClassInfo clazz) {
        if (clazz == null) {
            return null;
        }
        return load(clazz.name());
    }
    
    private static Class<?> load(final DotName name) {
        try {
            ClassLoader cl = Thread.currentThread().getContextClassLoader();
            if (cl == null) {
                cl = JandexReflection.class.getClassLoader();
            }
            return Class.forName(name.toString(), false, cl);
        }
        catch (final ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}
