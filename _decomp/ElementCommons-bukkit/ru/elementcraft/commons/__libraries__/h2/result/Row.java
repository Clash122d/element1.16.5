// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.result;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.h2.value.Value;

public abstract class Row extends SearchRow
{
    public static Row get(final Value[] array, final int n) {
        return new DefaultRow(array, n);
    }
    
    public static Row get(final Value[] array, final int n, final long key) {
        final DefaultRow defaultRow = new DefaultRow(array, n);
        defaultRow.setKey(key);
        return defaultRow;
    }
    
    public abstract Value[] getValueList();
    
    public boolean hasSameValues(final Row row) {
        return Arrays.equals(this.getValueList(), row.getValueList());
    }
    
    public boolean hasSharedData(final Row row) {
        return false;
    }
}
