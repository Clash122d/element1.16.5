// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public final class PrimitiveType extends Type
{
    public static final PrimitiveType BYTE;
    public static final PrimitiveType CHAR;
    public static final PrimitiveType DOUBLE;
    public static final PrimitiveType FLOAT;
    public static final PrimitiveType INT;
    public static final PrimitiveType LONG;
    public static final PrimitiveType SHORT;
    public static final PrimitiveType BOOLEAN;
    private static final Map<String, PrimitiveType> reverseMap;
    private static final Map<Primitive, ClassType> boxingMap;
    private static final Map<DotName, PrimitiveType> unboxingMap;
    private final Primitive primitive;
    
    private PrimitiveType(final Primitive primitive) {
        this(primitive, null);
    }
    
    private PrimitiveType(final Primitive primitive, final AnnotationInstance[] annotations) {
        super(new DotName(null, primitive.name().toLowerCase(Locale.ENGLISH), true, false), annotations);
        this.primitive = primitive;
    }
    
    @Override
    public Kind kind() {
        return Kind.PRIMITIVE;
    }
    
    public Primitive primitive() {
        return this.primitive;
    }
    
    public static ClassType box(final PrimitiveType primitiveType) {
        if (primitiveType == null) {
            return null;
        }
        return PrimitiveType.boxingMap.get(primitiveType.primitive);
    }
    
    public static PrimitiveType unbox(final ClassType classType) {
        if (classType == null) {
            return null;
        }
        return PrimitiveType.unboxingMap.get(classType.name());
    }
    
    @Override
    public PrimitiveType asPrimitiveType() {
        return this;
    }
    
    @Override
    Type copyType(final AnnotationInstance[] newAnnotations) {
        return new PrimitiveType(this.primitive, newAnnotations);
    }
    
    char toCode() {
        final Primitive primitive = this.primitive;
        if (primitive == Primitive.BYTE) {
            return 'B';
        }
        if (primitive == Primitive.CHAR) {
            return 'C';
        }
        if (primitive == Primitive.DOUBLE) {
            return 'D';
        }
        if (primitive == Primitive.FLOAT) {
            return 'F';
        }
        if (primitive == Primitive.INT) {
            return 'I';
        }
        if (primitive == Primitive.LONG) {
            return 'J';
        }
        if (primitive == Primitive.SHORT) {
            return 'S';
        }
        return 'Z';
    }
    
    static PrimitiveType decode(final String name) {
        return PrimitiveType.reverseMap.get(name);
    }
    
    static PrimitiveType decode(final char c) {
        switch (c) {
            case 'B': {
                return PrimitiveType.BYTE;
            }
            case 'C': {
                return PrimitiveType.CHAR;
            }
            case 'D': {
                return PrimitiveType.DOUBLE;
            }
            case 'F': {
                return PrimitiveType.FLOAT;
            }
            case 'I': {
                return PrimitiveType.INT;
            }
            case 'J': {
                return PrimitiveType.LONG;
            }
            case 'S': {
                return PrimitiveType.SHORT;
            }
            case 'Z': {
                return PrimitiveType.BOOLEAN;
            }
            default: {
                return null;
            }
        }
    }
    
    static PrimitiveType fromOridinal(final int ordinal) {
        switch (ordinal) {
            case 0: {
                return PrimitiveType.BYTE;
            }
            case 1: {
                return PrimitiveType.CHAR;
            }
            case 2: {
                return PrimitiveType.DOUBLE;
            }
            case 3: {
                return PrimitiveType.FLOAT;
            }
            case 4: {
                return PrimitiveType.INT;
            }
            case 5: {
                return PrimitiveType.LONG;
            }
            case 6: {
                return PrimitiveType.SHORT;
            }
            case 7: {
                return PrimitiveType.BOOLEAN;
            }
            default: {
                throw new IllegalArgumentException();
            }
        }
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PrimitiveType)) {
            return false;
        }
        final PrimitiveType that = (PrimitiveType)o;
        return super.equals(o) && this.primitive == that.primitive;
    }
    
    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + this.primitive.name().hashCode();
        return result;
    }
    
    @Override
    boolean internEquals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PrimitiveType)) {
            return false;
        }
        final PrimitiveType that = (PrimitiveType)o;
        return super.internEquals(o) && this.primitive == that.primitive;
    }
    
    @Override
    int internHashCode() {
        int result = super.internHashCode();
        result = 31 * result + this.primitive.name().hashCode();
        return result;
    }
    
    static {
        BYTE = new PrimitiveType(Primitive.BYTE);
        CHAR = new PrimitiveType(Primitive.CHAR);
        DOUBLE = new PrimitiveType(Primitive.DOUBLE);
        FLOAT = new PrimitiveType(Primitive.FLOAT);
        INT = new PrimitiveType(Primitive.INT);
        LONG = new PrimitiveType(Primitive.LONG);
        SHORT = new PrimitiveType(Primitive.SHORT);
        BOOLEAN = new PrimitiveType(Primitive.BOOLEAN);
        reverseMap = new HashMap<String, PrimitiveType>();
        boxingMap = new HashMap<Primitive, ClassType>();
        unboxingMap = new HashMap<DotName, PrimitiveType>();
        PrimitiveType.reverseMap.put("byte", PrimitiveType.BYTE);
        PrimitiveType.reverseMap.put("char", PrimitiveType.CHAR);
        PrimitiveType.reverseMap.put("double", PrimitiveType.DOUBLE);
        PrimitiveType.reverseMap.put("float", PrimitiveType.FLOAT);
        PrimitiveType.reverseMap.put("int", PrimitiveType.INT);
        PrimitiveType.reverseMap.put("long", PrimitiveType.LONG);
        PrimitiveType.reverseMap.put("short", PrimitiveType.SHORT);
        PrimitiveType.reverseMap.put("boolean", PrimitiveType.BOOLEAN);
        PrimitiveType.boxingMap.put(Primitive.BYTE, ClassType.BYTE_CLASS);
        PrimitiveType.boxingMap.put(Primitive.CHAR, ClassType.CHARACTER_CLASS);
        PrimitiveType.boxingMap.put(Primitive.DOUBLE, ClassType.DOUBLE_CLASS);
        PrimitiveType.boxingMap.put(Primitive.FLOAT, ClassType.FLOAT_CLASS);
        PrimitiveType.boxingMap.put(Primitive.INT, ClassType.INTEGER_CLASS);
        PrimitiveType.boxingMap.put(Primitive.LONG, ClassType.LONG_CLASS);
        PrimitiveType.boxingMap.put(Primitive.SHORT, ClassType.SHORT_CLASS);
        PrimitiveType.boxingMap.put(Primitive.BOOLEAN, ClassType.BOOLEAN_CLASS);
        PrimitiveType.unboxingMap.put(ClassType.BYTE_CLASS.name(), PrimitiveType.BYTE);
        PrimitiveType.unboxingMap.put(ClassType.CHARACTER_CLASS.name(), PrimitiveType.CHAR);
        PrimitiveType.unboxingMap.put(ClassType.DOUBLE_CLASS.name(), PrimitiveType.DOUBLE);
        PrimitiveType.unboxingMap.put(ClassType.FLOAT_CLASS.name(), PrimitiveType.FLOAT);
        PrimitiveType.unboxingMap.put(ClassType.INTEGER_CLASS.name(), PrimitiveType.INT);
        PrimitiveType.unboxingMap.put(ClassType.LONG_CLASS.name(), PrimitiveType.LONG);
        PrimitiveType.unboxingMap.put(ClassType.SHORT_CLASS.name(), PrimitiveType.SHORT);
        PrimitiveType.unboxingMap.put(ClassType.BOOLEAN_CLASS.name(), PrimitiveType.BOOLEAN);
    }
    
    public enum Primitive
    {
        BYTE, 
        CHAR, 
        DOUBLE, 
        FLOAT, 
        INT, 
        LONG, 
        SHORT, 
        BOOLEAN;
    }
}
