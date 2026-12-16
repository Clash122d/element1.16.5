// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mvstore.db;

import ru.elementcraft.commons.__libraries__.h2.value.VersionedValue;
import ru.elementcraft.commons.__libraries__.h2.mvstore.MVMap;
import ru.elementcraft.commons.__libraries__.h2.result.Row;
import java.util.List;
import ru.elementcraft.commons.__libraries__.h2.index.IndexType;
import ru.elementcraft.commons.__libraries__.h2.table.IndexColumn;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.index.Index;

public abstract class MVIndex<K, V> extends Index
{
    protected MVIndex(final Table table, final int n, final String s, final IndexColumn[] array, final int n2, final IndexType indexType) {
        super(table, n, s, array, n2, indexType);
    }
    
    public abstract void addRowsToBuffer(final List<Row> p0, final String p1);
    
    public abstract void addBufferedRows(final List<String> p0);
    
    public abstract MVMap<K, VersionedValue<V>> getMVMap();
}
