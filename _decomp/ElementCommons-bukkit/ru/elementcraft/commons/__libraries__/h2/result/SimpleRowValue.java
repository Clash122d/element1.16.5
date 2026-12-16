// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.result;

import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBigint;
import ru.elementcraft.commons.__libraries__.h2.value.Value;

public class SimpleRowValue extends SearchRow
{
    private int index;
    private final int virtualColumnCount;
    private Value data;
    
    public SimpleRowValue(final int virtualColumnCount) {
        this.virtualColumnCount = virtualColumnCount;
    }
    
    public SimpleRowValue(final int virtualColumnCount, final int index) {
        this.virtualColumnCount = virtualColumnCount;
        this.index = index;
    }
    
    @Override
    public int getColumnCount() {
        return this.virtualColumnCount;
    }
    
    @Override
    public Value getValue(final int n) {
        if (n == -1) {
            return ValueBigint.get(this.getKey());
        }
        return (n == this.index) ? this.data : null;
    }
    
    @Override
    public void setValue(final int index, final Value data) {
        if (index == -1) {
            this.setKey(data.getLong());
        }
        this.index = index;
        this.data = data;
    }
    
    @Override
    public String toString() {
        return "( /* " + this.key + " */ " + ((this.data == null) ? "null" : this.data.getTraceSQL()) + " )";
    }
    
    @Override
    public int getMemory() {
        return 40 + ((this.data == null) ? 0 : this.data.getMemory());
    }
    
    @Override
    public boolean isNull(final int n) {
        return n != this.index || this.data == null || this.data == ValueNull.INSTANCE;
    }
    
    @Override
    public void copyFrom(final SearchRow searchRow) {
        this.setKey(searchRow.getKey());
        this.setValue(this.index, searchRow.getValue(this.index));
    }
}
