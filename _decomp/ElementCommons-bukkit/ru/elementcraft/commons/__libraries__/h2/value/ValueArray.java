// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.value;

import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;

public final class ValueArray extends ValueCollectionBase
{
    public static final ValueArray EMPTY;
    private TypeInfo type;
    private TypeInfo componentType;
    
    private ValueArray(final TypeInfo componentType, final Value[] array, final CastDataProvider castDataProvider) {
        super(array);
        final int length = array.length;
        if (length > 65536) {
            final String typeName = Value.getTypeName(this.getValueType());
            throw DbException.getValueTooLongException(typeName, typeName, length);
        }
        for (int i = 0; i < length; ++i) {
            array[i] = array[i].castTo(componentType, castDataProvider);
        }
        this.componentType = componentType;
    }
    
    public static ValueArray get(final Value[] array, final CastDataProvider castDataProvider) {
        return new ValueArray(TypeInfo.getHigherType(array), array, castDataProvider);
    }
    
    public static ValueArray get(final TypeInfo typeInfo, final Value[] array, final CastDataProvider castDataProvider) {
        return new ValueArray(typeInfo, array, castDataProvider);
    }
    
    @Override
    public TypeInfo getType() {
        TypeInfo type = this.type;
        if (type == null) {
            type = (this.type = TypeInfo.getTypeInfo(this.getValueType(), this.values.length, 0, this.getComponentType()));
        }
        return type;
    }
    
    @Override
    public int getValueType() {
        return 40;
    }
    
    public TypeInfo getComponentType() {
        return this.componentType;
    }
    
    @Override
    public String getString() {
        final StringBuilder append = new StringBuilder().append('[');
        for (int i = 0; i < this.values.length; ++i) {
            if (i > 0) {
                append.append(", ");
            }
            append.append(this.values[i].getString());
        }
        return append.append(']').toString();
    }
    
    @Override
    public int compareTypeSafe(final Value value, final CompareMode compareMode, final CastDataProvider castDataProvider) {
        final ValueArray valueArray = (ValueArray)value;
        if (this.values == valueArray.values) {
            return 0;
        }
        final int length = this.values.length;
        final int length2 = valueArray.values.length;
        for (int min = Math.min(length, length2), i = 0; i < min; ++i) {
            final int compareTo = this.values[i].compareTo(valueArray.values[i], castDataProvider, compareMode);
            if (compareTo != 0) {
                return compareTo;
            }
        }
        return Integer.compare(length, length2);
    }
    
    @Override
    public StringBuilder getSQL(final StringBuilder sb, final int n) {
        sb.append("ARRAY [");
        for (int length = this.values.length, i = 0; i < length; ++i) {
            if (i > 0) {
                sb.append(", ");
            }
            this.values[i].getSQL(sb, n);
        }
        return sb.append(']');
    }
    
    @Override
    public boolean equals(final Object o) {
        if (!(o instanceof ValueArray)) {
            return false;
        }
        final ValueArray valueArray = (ValueArray)o;
        if (this.values == valueArray.values) {
            return true;
        }
        final int length = this.values.length;
        if (length != valueArray.values.length) {
            return false;
        }
        for (int i = 0; i < length; ++i) {
            if (!this.values[i].equals(valueArray.values[i])) {
                return false;
            }
        }
        return true;
    }
    
    static {
        EMPTY = get(TypeInfo.TYPE_NULL, Value.EMPTY_VALUES, null);
    }
}
