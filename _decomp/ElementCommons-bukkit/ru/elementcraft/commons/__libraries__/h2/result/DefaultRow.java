// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.result;

import ru.elementcraft.commons.__libraries__.h2.value.ValueBigint;
import ru.elementcraft.commons.__libraries__.h2.value.Value;

public class DefaultRow extends Row
{
    public static final int MEMORY_CALCULATE = -1;
    protected final Value[] data;
    private int memory;
    
    DefaultRow(final int n) {
        this.data = new Value[n];
        this.memory = -1;
    }
    
    public DefaultRow(final Value[] data) {
        this.data = data;
        this.memory = -1;
    }
    
    public DefaultRow(final Value[] data, final int memory) {
        this.data = data;
        this.memory = memory;
    }
    
    @Override
    public Value getValue(final int n) {
        return (n == -1) ? ValueBigint.get(this.key) : this.data[n];
    }
    
    @Override
    public void setValue(final int n, final Value value) {
        if (n == -1) {
            this.key = value.getLong();
        }
        else {
            this.data[n] = value;
        }
    }
    
    @Override
    public int getColumnCount() {
        return this.data.length;
    }
    
    @Override
    public int getMemory() {
        if (this.memory != -1) {
            return this.memory;
        }
        return this.memory = this.calculateMemory();
    }
    
    @Override
    public String toString() {
        final StringBuilder append = new StringBuilder("( /* key:").append(this.key).append(" */ ");
        for (int i = 0; i < this.data.length; ++i) {
            if (i > 0) {
                append.append(", ");
            }
            final Value value = this.data[i];
            append.append((value == null) ? "null" : value.getTraceSQL());
        }
        return append.append(')').toString();
    }
    
    protected int calculateMemory() {
        int n = 64 + this.data.length * 8;
        for (final Value value : this.data) {
            if (value != null) {
                n += value.getMemory();
            }
        }
        return n;
    }
    
    @Override
    public Value[] getValueList() {
        return this.data;
    }
    
    @Override
    public boolean hasSharedData(final Row row) {
        return row instanceof DefaultRow && this.data == ((DefaultRow)row).data;
    }
    
    @Override
    public void copyFrom(final SearchRow searchRow) {
        this.setKey(searchRow.getKey());
        for (int i = 0; i < this.getColumnCount(); ++i) {
            this.setValue(i, searchRow.getValue(i));
        }
    }
}
