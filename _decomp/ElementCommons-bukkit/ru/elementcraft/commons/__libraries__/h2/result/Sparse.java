// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.result;

import ru.elementcraft.commons.__libraries__.h2.value.ValueBigint;
import ru.elementcraft.commons.__libraries__.h2.value.Value;

public final class Sparse extends DefaultRow
{
    private final int columnCount;
    private final int[] map;
    
    Sparse(final int columnCount, final int n, final int[] map) {
        super(new Value[n]);
        this.columnCount = columnCount;
        this.map = map;
    }
    
    @Override
    public int getColumnCount() {
        return this.columnCount;
    }
    
    @Override
    public Value getValue(final int n) {
        if (n == -1) {
            return ValueBigint.get(this.getKey());
        }
        final int n2 = this.map[n];
        return (n2 > 0) ? super.getValue(n2 - 1) : null;
    }
    
    @Override
    public void setValue(final int n, final Value value) {
        if (n == -1) {
            this.setKey(value.getLong());
        }
        final int n2 = this.map[n];
        if (n2 > 0) {
            super.setValue(n2 - 1, value);
        }
    }
    
    @Override
    public void copyFrom(final SearchRow searchRow) {
        this.setKey(searchRow.getKey());
        for (int i = 0; i < this.map.length; ++i) {
            final int n = this.map[i];
            if (n > 0) {
                super.setValue(n - 1, searchRow.getValue(i));
            }
        }
    }
}
