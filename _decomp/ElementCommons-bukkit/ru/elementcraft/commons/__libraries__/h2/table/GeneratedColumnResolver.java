// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.table;

import ru.elementcraft.commons.__libraries__.h2.value.ValueBigint;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.h2.result.Row;
import java.util.HashMap;

class GeneratedColumnResolver implements ColumnResolver
{
    private final Table table;
    private Column[] columns;
    private HashMap<String, Column> columnMap;
    private Row current;
    
    GeneratedColumnResolver(final Table table) {
        this.table = table;
    }
    
    void set(final Row current) {
        this.current = current;
    }
    
    @Override
    public Column[] getColumns() {
        Column[] columns = this.columns;
        if (columns == null) {
            columns = (this.columns = this.createColumns());
        }
        return columns;
    }
    
    private Column[] createColumns() {
        final Column[] columns = this.table.getColumns();
        int length;
        final int n = length = columns.length;
        for (int i = 0; i < n; ++i) {
            if (columns[i].isGenerated()) {
                --length;
            }
        }
        final Column[] array = new Column[length];
        int j = 0;
        int n2 = 0;
        while (j < n) {
            final Column column = columns[j];
            if (!column.isGenerated()) {
                array[n2++] = column;
            }
            ++j;
        }
        return array;
    }
    
    @Override
    public Column findColumn(final String key) {
        Map<K, V> columnMap = (Map<K, V>)this.columnMap;
        if (columnMap == null) {
            columnMap = (Map<K, V>)this.table.getDatabase().newStringMap();
            for (final Column value : this.getColumns()) {
                ((HashMap<String, Column>)columnMap).put(value.getName(), value);
            }
            this.columnMap = (HashMap<String, Column>)columnMap;
        }
        return (Column)((HashMap<Object, Object>)columnMap).get(key);
    }
    
    @Override
    public Value getValue(final Column column) {
        final int columnId = column.getColumnId();
        if (columnId == -1) {
            return ValueBigint.get(this.current.getKey());
        }
        return this.current.getValue(columnId);
    }
    
    @Override
    public Column getRowIdColumn() {
        return this.table.getRowIdColumn();
    }
}
