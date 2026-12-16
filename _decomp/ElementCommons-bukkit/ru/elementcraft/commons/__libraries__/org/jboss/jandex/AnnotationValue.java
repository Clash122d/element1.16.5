// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

import java.util.Collection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public abstract class AnnotationValue
{
    static final AnnotationValue[] EMPTY_ARRAY;
    private final String name;
    
    AnnotationValue(final String name) {
        this.name = name;
    }
    
    public static AnnotationValue createByteValue(final String name, final byte b) {
        return new ByteValue(name, b);
    }
    
    public static AnnotationValue createShortValue(final String name, final short s) {
        return new ShortValue(name, s);
    }
    
    public static AnnotationValue createIntegerValue(final String name, final int i) {
        return new IntegerValue(name, i);
    }
    
    public static AnnotationValue createCharacterValue(final String name, final char c) {
        return new CharacterValue(name, c);
    }
    
    public static AnnotationValue createFloatValue(final String name, final float f) {
        return new FloatValue(name, f);
    }
    
    @Deprecated
    public static AnnotationValue createDouleValue(final String name, final double d) {
        return createDoubleValue(name, d);
    }
    
    public static AnnotationValue createDoubleValue(final String name, final double d) {
        return new DoubleValue(name, d);
    }
    
    @Deprecated
    public static AnnotationValue createLongalue(final String name, final long l) {
        return createLongValue(name, l);
    }
    
    public static AnnotationValue createLongValue(final String name, final long l) {
        return new LongValue(name, l);
    }
    
    public static AnnotationValue createBooleanValue(final String name, final boolean bool) {
        return new BooleanValue(name, bool);
    }
    
    public static AnnotationValue createStringValue(final String name, final String string) {
        return new StringValue(name, string);
    }
    
    public static AnnotationValue createClassValue(final String name, final Type type) {
        return new ClassValue(name, type);
    }
    
    public static AnnotationValue createEnumValue(final String name, final DotName typeName, final String value) {
        return new EnumValue(name, typeName, value);
    }
    
    public static AnnotationValue createArrayValue(final String name, final AnnotationValue[] values) {
        return new ArrayValue(name, values);
    }
    
    public static AnnotationValue createArrayValue(final String name, final List<AnnotationValue> values) {
        return createArrayValue(name, values.toArray(AnnotationValue.EMPTY_ARRAY));
    }
    
    public static AnnotationValue createNestedAnnotationValue(final String name, final AnnotationInstance instance) {
        return new NestedAnnotation(name, instance);
    }
    
    public final String name() {
        return this.name;
    }
    
    public abstract Object value();
    
    public abstract Kind kind();
    
    public Kind componentKind() {
        throw new IllegalArgumentException("Not an array");
    }
    
    public int asInt() {
        throw new IllegalArgumentException("Not a number");
    }
    
    public long asLong() {
        throw new IllegalArgumentException("Not a number");
    }
    
    public short asShort() {
        throw new IllegalArgumentException("Not a number");
    }
    
    public byte asByte() {
        throw new IllegalArgumentException("Not a number");
    }
    
    public float asFloat() {
        throw new IllegalArgumentException("Not a number");
    }
    
    public double asDouble() {
        throw new IllegalArgumentException("Not a number");
    }
    
    public char asChar() {
        throw new IllegalArgumentException("Not a character");
    }
    
    public boolean asBoolean() {
        throw new IllegalArgumentException("Not a boolean");
    }
    
    public String asString() {
        return this.value().toString();
    }
    
    public String asEnum() {
        throw new IllegalArgumentException("Not an enum");
    }
    
    public DotName asEnumType() {
        throw new IllegalArgumentException("Not an enum");
    }
    
    public Type asClass() {
        throw new IllegalArgumentException("Not a class");
    }
    
    public AnnotationInstance asNested() {
        throw new IllegalArgumentException("Not a nested annotation");
    }
    
    AnnotationValue[] asArray() {
        throw new IllegalArgumentException("Not an array");
    }
    
    public List<AnnotationValue> asArrayList() {
        throw new IllegalArgumentException("Not an array");
    }
    
    public int[] asIntArray() {
        throw new IllegalArgumentException("Not a numerical array");
    }
    
    public long[] asLongArray() {
        throw new IllegalArgumentException("Not a numerical array");
    }
    
    public short[] asShortArray() {
        throw new IllegalArgumentException("Not a numerical array");
    }
    
    public byte[] asByteArray() {
        throw new IllegalArgumentException("Not a numerical array");
    }
    
    public float[] asFloatArray() {
        throw new IllegalArgumentException("Not a numerical array");
    }
    
    public double[] asDoubleArray() {
        throw new IllegalArgumentException("Not a numerical array");
    }
    
    public char[] asCharArray() {
        throw new IllegalArgumentException("Not a character array");
    }
    
    public boolean[] asBooleanArray() {
        throw new IllegalArgumentException("Not a boolean array");
    }
    
    public String[] asStringArray() {
        throw new IllegalArgumentException("Not a string array");
    }
    
    public String[] asEnumArray() {
        throw new IllegalArgumentException("Not an enum array");
    }
    
    public DotName[] asEnumTypeArray() {
        throw new IllegalArgumentException("Not an enum array");
    }
    
    public Type[] asClassArray() {
        throw new IllegalArgumentException("Not a class array");
    }
    
    public AnnotationInstance[] asNestedArray() {
        throw new IllegalArgumentException("Not a nested annotation array");
    }
    
    @Override
    public String toString() {
        return this.toString(true);
    }
    
    String toString(final boolean includeName) {
        final StringBuilder builder = new StringBuilder();
        if (includeName && this.name.length() > 0) {
            builder.append(this.name).append(" = ");
        }
        return builder.append(this.value()).toString();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final AnnotationValue that = (AnnotationValue)o;
        return this.name.equals(that.name);
    }
    
    @Override
    public int hashCode() {
        return this.name.hashCode();
    }
    
    static {
        EMPTY_ARRAY = new AnnotationValue[0];
    }
    
    public enum Kind
    {
        BYTE, 
        SHORT, 
        INTEGER, 
        CHARACTER, 
        FLOAT, 
        DOUBLE, 
        LONG, 
        BOOLEAN, 
        CLASS, 
        STRING, 
        ENUM, 
        ARRAY, 
        NESTED, 
        UNKNOWN;
    }
    
    static final class StringValue extends AnnotationValue
    {
        private final String value;
        
        StringValue(final String name, final String value) {
            super(name);
            this.value = value;
        }
        
        @Override
        public String value() {
            return this.value;
        }
        
        @Override
        public Kind kind() {
            return Kind.STRING;
        }
        
        @Override
        String toString(final boolean includeName) {
            final StringBuilder builder = new StringBuilder();
            if (includeName && this.name.length() > 0) {
                builder.append(this.name).append(" = ");
            }
            return builder.append('\"').append(this.value).append('\"').toString();
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final StringValue that = (StringValue)o;
            return super.equals(o) && this.value.equals(that.value);
        }
        
        @Override
        public int hashCode() {
            int result = super.hashCode();
            result = 31 * result + this.value.hashCode();
            return result;
        }
    }
    
    static final class ByteValue extends AnnotationValue
    {
        private final byte value;
        
        ByteValue(final String name, final byte value) {
            super(name);
            this.value = value;
        }
        
        @Override
        public Byte value() {
            return this.value;
        }
        
        @Override
        public Kind kind() {
            return Kind.BYTE;
        }
        
        @Override
        public int asInt() {
            return this.value;
        }
        
        @Override
        public long asLong() {
            return this.value;
        }
        
        @Override
        public short asShort() {
            return this.value;
        }
        
        @Override
        public byte asByte() {
            return this.value;
        }
        
        @Override
        public float asFloat() {
            return this.value;
        }
        
        @Override
        public double asDouble() {
            return this.value;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final ByteValue byteValue = (ByteValue)o;
            return this.value == byteValue.value && super.equals(o);
        }
        
        @Override
        public int hashCode() {
            int result = super.hashCode();
            result = 31 * result + this.value;
            return result;
        }
    }
    
    static final class CharacterValue extends AnnotationValue
    {
        private final char value;
        
        CharacterValue(final String name, final char value) {
            super(name);
            this.value = value;
        }
        
        @Override
        public Character value() {
            return this.value;
        }
        
        @Override
        public Kind kind() {
            return Kind.CHARACTER;
        }
        
        @Override
        public char asChar() {
            return this.value;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final CharacterValue that = (CharacterValue)o;
            return this.value == that.value && super.equals(o);
        }
        
        @Override
        public int hashCode() {
            int result = super.hashCode();
            result = 31 * result + this.value;
            return result;
        }
    }
    
    static final class DoubleValue extends AnnotationValue
    {
        private final double value;
        
        public DoubleValue(final String name, final double value) {
            super(name);
            this.value = value;
        }
        
        @Override
        public Double value() {
            return this.value;
        }
        
        @Override
        public Kind kind() {
            return Kind.DOUBLE;
        }
        
        @Override
        public int asInt() {
            return (int)this.value;
        }
        
        @Override
        public long asLong() {
            return (long)this.value;
        }
        
        @Override
        public short asShort() {
            return (short)this.value;
        }
        
        @Override
        public byte asByte() {
            return (byte)this.value;
        }
        
        @Override
        public float asFloat() {
            return (float)this.value;
        }
        
        @Override
        public double asDouble() {
            return this.value;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final DoubleValue that = (DoubleValue)o;
            return Double.compare(that.value, this.value) == 0 && super.equals(o);
        }
        
        @Override
        public int hashCode() {
            int result = super.hashCode();
            final long temp = Double.doubleToLongBits(this.value);
            result = 31 * result + (int)(temp ^ temp >>> 32);
            return result;
        }
    }
    
    static final class FloatValue extends AnnotationValue
    {
        private final float value;
        
        FloatValue(final String name, final float value) {
            super(name);
            this.value = value;
        }
        
        @Override
        public Float value() {
            return this.value;
        }
        
        @Override
        public Kind kind() {
            return Kind.FLOAT;
        }
        
        @Override
        public int asInt() {
            return (int)this.value;
        }
        
        @Override
        public long asLong() {
            return (long)this.value;
        }
        
        @Override
        public short asShort() {
            return (short)this.value;
        }
        
        @Override
        public byte asByte() {
            return (byte)this.value;
        }
        
        @Override
        public float asFloat() {
            return this.value;
        }
        
        @Override
        public double asDouble() {
            return this.value;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final FloatValue that = (FloatValue)o;
            return Float.compare(that.value, this.value) == 0 && super.equals(o);
        }
        
        @Override
        public int hashCode() {
            int result = super.hashCode();
            result = 31 * result + ((this.value != 0.0f) ? Float.floatToIntBits(this.value) : 0);
            return result;
        }
    }
    
    static final class ShortValue extends AnnotationValue
    {
        private final short value;
        
        ShortValue(final String name, final short value) {
            super(name);
            this.value = value;
        }
        
        @Override
        public Short value() {
            return this.value;
        }
        
        @Override
        public Kind kind() {
            return Kind.SHORT;
        }
        
        @Override
        public int asInt() {
            return this.value;
        }
        
        @Override
        public long asLong() {
            return this.value;
        }
        
        @Override
        public short asShort() {
            return this.value;
        }
        
        @Override
        public byte asByte() {
            return (byte)this.value;
        }
        
        @Override
        public float asFloat() {
            return this.value;
        }
        
        @Override
        public double asDouble() {
            return this.value;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final ShortValue that = (ShortValue)o;
            return this.value == that.value && super.equals(o);
        }
        
        @Override
        public int hashCode() {
            int result = super.hashCode();
            result = 31 * result + this.value;
            return result;
        }
    }
    
    static final class IntegerValue extends AnnotationValue
    {
        private final int value;
        
        IntegerValue(final String name, final int value) {
            super(name);
            this.value = value;
        }
        
        @Override
        public Integer value() {
            return this.value;
        }
        
        @Override
        public Kind kind() {
            return Kind.INTEGER;
        }
        
        @Override
        public int asInt() {
            return this.value;
        }
        
        @Override
        public long asLong() {
            return this.value;
        }
        
        @Override
        public short asShort() {
            return (short)this.value;
        }
        
        @Override
        public byte asByte() {
            return (byte)this.value;
        }
        
        @Override
        public float asFloat() {
            return (float)this.value;
        }
        
        @Override
        public double asDouble() {
            return this.value;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final IntegerValue that = (IntegerValue)o;
            return this.value == that.value && super.equals(o);
        }
        
        @Override
        public int hashCode() {
            int result = super.hashCode();
            result = 31 * result + this.value;
            return result;
        }
    }
    
    static final class LongValue extends AnnotationValue
    {
        private final long value;
        
        LongValue(final String name, final long value) {
            super(name);
            this.value = value;
        }
        
        @Override
        public Long value() {
            return this.value;
        }
        
        @Override
        public Kind kind() {
            return Kind.LONG;
        }
        
        @Override
        public int asInt() {
            return (int)this.value;
        }
        
        @Override
        public long asLong() {
            return this.value;
        }
        
        @Override
        public short asShort() {
            return (short)this.value;
        }
        
        @Override
        public byte asByte() {
            return (byte)this.value;
        }
        
        @Override
        public float asFloat() {
            return (float)this.value;
        }
        
        @Override
        public double asDouble() {
            return (double)this.value;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final LongValue longValue = (LongValue)o;
            return this.value == longValue.value && super.equals(o);
        }
        
        @Override
        public int hashCode() {
            int result = super.hashCode();
            result = 31 * result + (int)(this.value ^ this.value >>> 32);
            return result;
        }
    }
    
    static final class BooleanValue extends AnnotationValue
    {
        private final boolean value;
        
        BooleanValue(final String name, final boolean value) {
            super(name);
            this.value = value;
        }
        
        @Override
        public Boolean value() {
            return this.value;
        }
        
        @Override
        public Kind kind() {
            return Kind.BOOLEAN;
        }
        
        @Override
        public boolean asBoolean() {
            return this.value;
        }
        
        @Override
        public int hashCode() {
            int result = super.hashCode();
            result = 31 * result + (this.value ? 1231 : 1237);
            return result;
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (this == obj) {
                return true;
            }
            if (!super.equals(obj)) {
                return false;
            }
            if (this.getClass() != obj.getClass()) {
                return false;
            }
            final BooleanValue other = (BooleanValue)obj;
            return this.value == other.value;
        }
    }
    
    static final class EnumValue extends AnnotationValue
    {
        private final String value;
        private final DotName typeName;
        
        EnumValue(final String name, final DotName typeName, final String value) {
            super(name);
            this.typeName = typeName;
            this.value = value;
        }
        
        @Override
        public String value() {
            return this.value;
        }
        
        @Override
        public Kind kind() {
            return Kind.ENUM;
        }
        
        @Override
        public String asEnum() {
            return this.value;
        }
        
        @Override
        public DotName asEnumType() {
            return this.typeName;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final EnumValue enumValue = (EnumValue)o;
            return super.equals(o) && this.typeName.equals(enumValue.typeName) && this.value.equals(enumValue.value);
        }
        
        @Override
        public int hashCode() {
            int result = super.hashCode();
            result = 31 * result + this.value.hashCode();
            result = 31 * result + this.typeName.hashCode();
            return result;
        }
    }
    
    static final class ClassValue extends AnnotationValue
    {
        private final Type type;
        
        ClassValue(final String name, final Type type) {
            super(name);
            this.type = type;
        }
        
        @Override
        public Type value() {
            return this.type;
        }
        
        @Override
        public Kind kind() {
            return Kind.CLASS;
        }
        
        @Override
        public Type asClass() {
            return this.type;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final ClassValue that = (ClassValue)o;
            return super.equals(o) && this.type.equals(that.type);
        }
        
        @Override
        public int hashCode() {
            int result = super.hashCode();
            result = 31 * result + this.type.hashCode();
            return result;
        }
    }
    
    static final class NestedAnnotation extends AnnotationValue
    {
        private final AnnotationInstance value;
        
        NestedAnnotation(final String name, final AnnotationInstance value) {
            super(name);
            this.value = value;
        }
        
        @Override
        public AnnotationInstance value() {
            return this.value;
        }
        
        @Override
        public Kind kind() {
            return Kind.NESTED;
        }
        
        @Override
        public AnnotationInstance asNested() {
            return this.value;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final NestedAnnotation that = (NestedAnnotation)o;
            return super.equals(o) && this.value.equals(that.value);
        }
        
        @Override
        public int hashCode() {
            int result = super.hashCode();
            result = 31 * result + this.value.hashCode();
            return result;
        }
    }
    
    static final class ArrayValue extends AnnotationValue
    {
        private final AnnotationValue[] value;
        
        ArrayValue(final String name, final AnnotationValue[] value) {
            super(name);
            this.value = ((value.length > 0) ? value : ArrayValue.EMPTY_ARRAY);
        }
        
        @Override
        public AnnotationValue[] value() {
            return this.value;
        }
        
        @Override
        public Kind kind() {
            return Kind.ARRAY;
        }
        
        @Override
        public Kind componentKind() {
            return (this.value.length > 0) ? this.value[0].kind() : Kind.UNKNOWN;
        }
        
        @Override
        AnnotationValue[] asArray() {
            return this.value;
        }
        
        @Override
        public List<AnnotationValue> asArrayList() {
            return new ArrayList<AnnotationValue>(Arrays.asList(this.value));
        }
        
        @Override
        String toString(final boolean includeName) {
            final StringBuilder builder = new StringBuilder();
            if (includeName && this.name.length() > 0) {
                builder.append(this.name).append(" = ");
            }
            builder.append('[');
            for (int i = 0; i < this.value.length; ++i) {
                builder.append(this.value[i]);
                if (i < this.value.length - 1) {
                    builder.append(',');
                }
            }
            return builder.append(']').toString();
        }
        
        @Override
        public int[] asIntArray() {
            final int length = this.value.length;
            final int[] array = new int[length];
            for (int i = 0; i < length; ++i) {
                array[i] = this.value[i].asInt();
            }
            return array;
        }
        
        @Override
        public long[] asLongArray() {
            final int length = this.value.length;
            final long[] array = new long[length];
            for (int i = 0; i < length; ++i) {
                array[i] = this.value[i].asLong();
            }
            return array;
        }
        
        @Override
        public short[] asShortArray() {
            final int length = this.value.length;
            final short[] array = new short[length];
            for (int i = 0; i < length; ++i) {
                array[i] = this.value[i].asShort();
            }
            return array;
        }
        
        @Override
        public byte[] asByteArray() {
            final int length = this.value.length;
            final byte[] array = new byte[length];
            for (int i = 0; i < length; ++i) {
                array[i] = this.value[i].asByte();
            }
            return array;
        }
        
        @Override
        public float[] asFloatArray() {
            final int length = this.value.length;
            final float[] array = new float[length];
            for (int i = 0; i < length; ++i) {
                array[i] = this.value[i].asFloat();
            }
            return array;
        }
        
        @Override
        public double[] asDoubleArray() {
            final int length = this.value.length;
            final double[] array = new double[length];
            for (int i = 0; i < length; ++i) {
                array[i] = this.value[i].asDouble();
            }
            return array;
        }
        
        @Override
        public char[] asCharArray() {
            final int length = this.value.length;
            final char[] array = new char[length];
            for (int i = 0; i < length; ++i) {
                array[i] = this.value[i].asChar();
            }
            return array;
        }
        
        @Override
        public boolean[] asBooleanArray() {
            final int length = this.value.length;
            final boolean[] array = new boolean[length];
            for (int i = 0; i < length; ++i) {
                array[i] = this.value[i].asBoolean();
            }
            return array;
        }
        
        @Override
        public String[] asStringArray() {
            final int length = this.value.length;
            final String[] array = new String[length];
            for (int i = 0; i < length; ++i) {
                array[i] = this.value[i].asString();
            }
            return array;
        }
        
        @Override
        public String[] asEnumArray() {
            final int length = this.value.length;
            final String[] array = new String[length];
            for (int i = 0; i < length; ++i) {
                array[i] = this.value[i].asEnum();
            }
            return array;
        }
        
        @Override
        public Type[] asClassArray() {
            final int length = this.value.length;
            final Type[] array = new Type[length];
            for (int i = 0; i < length; ++i) {
                array[i] = this.value[i].asClass();
            }
            return array;
        }
        
        @Override
        public AnnotationInstance[] asNestedArray() {
            final int length = this.value.length;
            final AnnotationInstance[] array = new AnnotationInstance[length];
            for (int i = 0; i < length; ++i) {
                array[i] = this.value[i].asNested();
            }
            return array;
        }
        
        @Override
        public DotName[] asEnumTypeArray() {
            final int length = this.value.length;
            final DotName[] array = new DotName[length];
            for (int i = 0; i < length; ++i) {
                array[i] = this.value[i].asEnumType();
            }
            return array;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final ArrayValue that = (ArrayValue)o;
            return super.equals(o) && Arrays.equals(this.value, that.value);
        }
        
        @Override
        public int hashCode() {
            int result = super.hashCode();
            result = 31 * result + Arrays.hashCode(this.value);
            return result;
        }
    }
}
