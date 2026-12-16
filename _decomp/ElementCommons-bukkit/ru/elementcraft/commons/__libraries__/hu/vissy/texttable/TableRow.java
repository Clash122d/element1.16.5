// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.hu.vissy.texttable;

import java.util.Collections;
import java.util.List;
import java.util.Arrays;

public final class TableRow
{
    private String[] values;
    
    TableRow(final int columnCount) {
        Arrays.fill(this.values = new String[columnCount], "");
    }
    
    void setData(final int columnIndex, final String value) {
        this.values[columnIndex] = value;
    }
    
    public List<String> getValues() {
        return Collections.unmodifiableList((List<? extends String>)Arrays.asList((T[])this.values));
    }
    
    public String getValue(final int columnIndex) {
        return this.values[columnIndex];
    }
}
