// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.value;

import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;

public abstract class ValueCollectionBase extends Value
{
    final Value[] values;
    private int hash;
    
    ValueCollectionBase(final Value[] values) {
        this.values = values;
    }
    
    public Value[] getList() {
        return this.values;
    }
    
    @Override
    public int hashCode() {
        if (this.hash != 0) {
            return this.hash;
        }
        int valueType = this.getValueType();
        final Value[] values = this.values;
        for (int length = values.length, i = 0; i < length; ++i) {
            valueType = valueType * 31 + values[i].hashCode();
        }
        return this.hash = valueType;
    }
    
    @Override
    public int compareWithNull(final Value value, final boolean b, final CastDataProvider castDataProvider, final CompareMode compareMode) {
        if (value == ValueNull.INSTANCE) {
            return Integer.MIN_VALUE;
        }
        final int valueType = this.getValueType();
        if (value.getValueType() != valueType) {
            throw value.getDataConversionError(valueType);
        }
        final ValueCollectionBase valueCollectionBase = (ValueCollectionBase)value;
        final Value[] values = this.values;
        final Value[] values2 = valueCollectionBase.values;
        final int length = values.length;
        final int length2 = values2.length;
        if (length != length2) {
            if (valueType == 41) {
                throw DbException.get(21002);
            }
            if (b) {
                return 1;
            }
        }
        if (b) {
            boolean b2 = false;
            for (int i = 0; i < length; ++i) {
                final int compareWithNull = values[i].compareWithNull(values2[i], b, castDataProvider, compareMode);
                if (compareWithNull != 0) {
                    if (compareWithNull != Integer.MIN_VALUE) {
                        return compareWithNull;
                    }
                    b2 = true;
                }
            }
            return b2 ? Integer.MIN_VALUE : 0;
        }
        for (int min = Math.min(length, length2), j = 0; j < min; ++j) {
            final int compareWithNull2 = values[j].compareWithNull(values2[j], b, castDataProvider, compareMode);
            if (compareWithNull2 != 0) {
                return compareWithNull2;
            }
        }
        return Integer.compare(length, length2);
    }
    
    @Override
    public boolean containsNull() {
        final Value[] values = this.values;
        for (int length = values.length, i = 0; i < length; ++i) {
            if (values[i].containsNull()) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public int getMemory() {
        int n = 72 + this.values.length * 8;
        final Value[] values = this.values;
        for (int length = values.length, i = 0; i < length; ++i) {
            n += values[i].getMemory();
        }
        return n;
    }
}
