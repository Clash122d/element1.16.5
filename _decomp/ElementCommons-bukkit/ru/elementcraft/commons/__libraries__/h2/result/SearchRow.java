// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.result;

import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.value.CompareMode;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.Value;

public abstract class SearchRow extends Value
{
    public static final int ROWID_INDEX = -1;
    public static long MATCH_ALL_ROW_KEY;
    public static final int MEMORY_CALCULATE = -1;
    protected long key;
    
    public abstract int getColumnCount();
    
    public boolean isNull(final int n) {
        return this.getValue(n) == ValueNull.INSTANCE;
    }
    
    public abstract Value getValue(final int p0);
    
    public abstract void setValue(final int p0, final Value p1);
    
    public void setKey(final long key) {
        this.key = key;
    }
    
    public long getKey() {
        return this.key;
    }
    
    @Override
    public abstract int getMemory();
    
    public abstract void copyFrom(final SearchRow p0);
    
    @Override
    public TypeInfo getType() {
        return TypeInfo.TYPE_ROW_EMPTY;
    }
    
    @Override
    public int getValueType() {
        return 41;
    }
    
    @Override
    public StringBuilder getSQL(final StringBuilder sb, final int n) {
        sb.append("ROW (");
        for (int i = 0; i < this.getColumnCount(); ++i) {
            if (i != 0) {
                sb.append(", ");
            }
            this.getValue(i).getSQL(sb, n);
        }
        return sb.append(')');
    }
    
    @Override
    public String getString() {
        return this.getTraceSQL();
    }
    
    @Override
    public int hashCode() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean equals(final Object o) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public int compareTypeSafe(final Value value, final CompareMode compareMode, final CastDataProvider castDataProvider) {
        throw new UnsupportedOperationException();
    }
    
    static {
        SearchRow.MATCH_ALL_ROW_KEY = -9223372036854775807L;
    }
}
