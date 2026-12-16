// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.result;

import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.h2.engine.Session;
import ru.elementcraft.commons.__libraries__.h2.value.ExtTypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import java.util.ArrayList;

public class SimpleResult implements ResultInterface, ResultTarget
{
    private final ArrayList<Column> columns;
    private final ArrayList<Value[]> rows;
    private final String schemaName;
    private final String tableName;
    private int rowId;
    
    public SimpleResult() {
        this("", "");
    }
    
    public SimpleResult(final String schemaName, final String tableName) {
        this.columns = Utils.newSmallArrayList();
        this.rows = new ArrayList<Value[]>();
        this.schemaName = schemaName;
        this.tableName = tableName;
        this.rowId = -1;
    }
    
    private SimpleResult(final ArrayList<Column> columns, final ArrayList<Value[]> rows, final String schemaName, final String tableName) {
        this.columns = columns;
        this.rows = rows;
        this.schemaName = schemaName;
        this.tableName = tableName;
        this.rowId = -1;
    }
    
    public void addColumn(final String s, final String s2, final int n, final long n2, final int n3) {
        this.addColumn(s, s2, TypeInfo.getTypeInfo(n, n2, n3, null));
    }
    
    public void addColumn(final String s, final TypeInfo typeInfo) {
        this.addColumn(new Column(s, s, typeInfo));
    }
    
    public void addColumn(final String s, final String s2, final TypeInfo typeInfo) {
        this.addColumn(new Column(s, s2, typeInfo));
    }
    
    void addColumn(final Column e) {
        assert this.rows.isEmpty();
        this.columns.add(e);
    }
    
    @Override
    public void addRow(final Value... e) {
        assert e.length == this.columns.size();
        this.rows.add(e);
    }
    
    @Override
    public void reset() {
        this.rowId = -1;
    }
    
    @Override
    public Value[] currentRow() {
        return this.rows.get(this.rowId);
    }
    
    @Override
    public boolean next() {
        final int size = this.rows.size();
        return this.rowId < size && ++this.rowId < size;
    }
    
    @Override
    public long getRowId() {
        return this.rowId;
    }
    
    @Override
    public boolean isAfterLast() {
        return this.rowId >= this.rows.size();
    }
    
    @Override
    public int getVisibleColumnCount() {
        return this.columns.size();
    }
    
    @Override
    public long getRowCount() {
        return this.rows.size();
    }
    
    @Override
    public boolean hasNext() {
        return this.rowId < this.rows.size() - 1;
    }
    
    @Override
    public boolean needToClose() {
        return false;
    }
    
    @Override
    public void close() {
    }
    
    @Override
    public String getAlias(final int index) {
        return this.columns.get(index).alias;
    }
    
    @Override
    public String getSchemaName(final int n) {
        return this.schemaName;
    }
    
    @Override
    public String getTableName(final int n) {
        return this.tableName;
    }
    
    @Override
    public String getColumnName(final int index) {
        return this.columns.get(index).columnName;
    }
    
    @Override
    public TypeInfo getColumnType(final int index) {
        return this.columns.get(index).columnType;
    }
    
    @Override
    public boolean isIdentity(final int n) {
        return false;
    }
    
    @Override
    public int getNullable(final int n) {
        return 2;
    }
    
    @Override
    public void setFetchSize(final int n) {
    }
    
    @Override
    public int getFetchSize() {
        return 1;
    }
    
    @Override
    public boolean isLazy() {
        return false;
    }
    
    @Override
    public boolean isClosed() {
        return false;
    }
    
    @Override
    public SimpleResult createShallowCopy(final Session session) {
        return new SimpleResult(this.columns, this.rows, this.schemaName, this.tableName);
    }
    
    @Override
    public void limitsWereApplied() {
    }
    
    public void sortRows(final Comparator<? super Value[]> c) {
        this.rows.sort(c);
    }
    
    static final class Column
    {
        final String alias;
        final String columnName;
        final TypeInfo columnType;
        
        Column(final String alias, final String columnName, final TypeInfo columnType) {
            if (alias == null || columnName == null) {
                throw new NullPointerException();
            }
            this.alias = alias;
            this.columnName = columnName;
            this.columnType = columnType;
        }
        
        @Override
        public int hashCode() {
            return 31 * (31 * 1 + this.alias.hashCode()) + this.columnName.hashCode();
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final Column column = (Column)o;
            return this.alias.equals(column.alias) && this.columnName.equals(column.columnName);
        }
        
        @Override
        public String toString() {
            if (this.alias.equals(this.columnName)) {
                return this.columnName;
            }
            return this.columnName + ' ' + this.alias;
        }
    }
}
