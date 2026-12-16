// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.value;

import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.result.SimpleResult;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;

public final class ValueRow extends ValueCollectionBase
{
    public static final ValueRow EMPTY;
    private TypeInfo type;
    
    private ValueRow(final TypeInfo type, final Value[] array) {
        super(array);
        final int length = array.length;
        if (length > 16384) {
            throw DbException.get(54011, "16384");
        }
        if (type != null) {
            if (type.getValueType() != 41 || ((ExtTypeInfoRow)type.getExtTypeInfo()).getFields().size() != length) {
                throw DbException.getInternalError();
            }
            this.type = type;
        }
    }
    
    public static ValueRow get(final Value[] array) {
        return new ValueRow(null, array);
    }
    
    public static ValueRow get(final ExtTypeInfoRow extTypeInfoRow, final Value[] array) {
        return new ValueRow(new TypeInfo(41, -1L, -1, extTypeInfoRow), array);
    }
    
    public static ValueRow get(final TypeInfo typeInfo, final Value[] array) {
        return new ValueRow(typeInfo, array);
    }
    
    @Override
    public TypeInfo getType() {
        TypeInfo type = this.type;
        if (type == null) {
            type = (this.type = TypeInfo.getTypeInfo(41, 0L, 0, new ExtTypeInfoRow(this.values)));
        }
        return type;
    }
    
    @Override
    public int getValueType() {
        return 41;
    }
    
    @Override
    public String getString() {
        final StringBuilder sb = new StringBuilder("ROW (");
        for (int i = 0; i < this.values.length; ++i) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(this.values[i].getString());
        }
        return sb.append(')').toString();
    }
    
    public SimpleResult getResult() {
        final SimpleResult simpleResult = new SimpleResult();
        int i = 0;
        while (i < this.values.length) {
            simpleResult.addColumn("C" + i, this.values[i++].getType());
        }
        simpleResult.addRow(this.values);
        return simpleResult;
    }
    
    @Override
    public int compareTypeSafe(final Value value, final CompareMode compareMode, final CastDataProvider castDataProvider) {
        final ValueRow valueRow = (ValueRow)value;
        if (this.values == valueRow.values) {
            return 0;
        }
        final int length = this.values.length;
        if (length != valueRow.values.length) {
            throw DbException.get(21002);
        }
        for (int i = 0; i < length; ++i) {
            final int compareTo = this.values[i].compareTo(valueRow.values[i], castDataProvider, compareMode);
            if (compareTo != 0) {
                return compareTo;
            }
        }
        return 0;
    }
    
    @Override
    public StringBuilder getSQL(final StringBuilder sb, final int n) {
        sb.append("ROW (");
        for (int length = this.values.length, i = 0; i < length; ++i) {
            if (i > 0) {
                sb.append(", ");
            }
            this.values[i].getSQL(sb, n);
        }
        return sb.append(')');
    }
    
    @Override
    public boolean equals(final Object o) {
        if (!(o instanceof ValueRow)) {
            return false;
        }
        final ValueRow valueRow = (ValueRow)o;
        if (this.values == valueRow.values) {
            return true;
        }
        final int length = this.values.length;
        if (length != valueRow.values.length) {
            return false;
        }
        for (int i = 0; i < length; ++i) {
            if (!this.values[i].equals(valueRow.values[i])) {
                return false;
            }
        }
        return true;
    }
    
    static {
        EMPTY = get(Value.EMPTY_VALUES);
    }
}
