// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.table;

import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.result.Row;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.result.SearchRow;
import ru.elementcraft.commons.__libraries__.h2.value.ValueVarchar;
import ru.elementcraft.commons.__libraries__.h2.value.ValueVarcharIgnoreCase;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.index.Index;
import ru.elementcraft.commons.__libraries__.h2.index.IndexType;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.index.MetaIndex;

public abstract class MetaTable extends Table
{
    public static final long ROW_COUNT_APPROXIMATION = 1000L;
    protected final int type;
    protected int indexColumn;
    protected MetaIndex metaIndex;
    
    protected MetaTable(final Schema schema, final int n, final int type) {
        super(schema, n, null, true, true);
        this.type = type;
    }
    
    protected final void setMetaTableName(final String s) {
        this.setObjectName(this.database.sysIdentifier(s));
    }
    
    final Column column(final String s) {
        return new Column(this.database.sysIdentifier(s), this.database.getSettings().caseInsensitiveIdentifiers ? TypeInfo.TYPE_VARCHAR_IGNORECASE : TypeInfo.TYPE_VARCHAR);
    }
    
    protected final Column column(final String s, final TypeInfo typeInfo) {
        return new Column(this.database.sysIdentifier(s), typeInfo);
    }
    
    @Override
    public final String getCreateSQL() {
        return null;
    }
    
    @Override
    public final Index addIndex(final SessionLocal sessionLocal, final String s, final int n, final IndexColumn[] array, final int n2, final IndexType indexType, final boolean b, final String s2) {
        throw DbException.getUnsupportedException("META");
    }
    
    protected final String identifier(String s) {
        if (this.database.getSettings().databaseToLower) {
            s = ((s == null) ? null : StringUtils.toLowerEnglish(s));
        }
        return s;
    }
    
    protected final boolean checkIndex(final SessionLocal sessionLocal, final String s, final Value value, final Value value2) {
        if (s == null || (value == null && value2 == null)) {
            return true;
        }
        Value value3;
        if (this.database.getSettings().caseInsensitiveIdentifiers) {
            value3 = ValueVarcharIgnoreCase.get(s);
        }
        else {
            value3 = ValueVarchar.get(s);
        }
        return (value == null || sessionLocal.compare(value3, value) >= 0) && (value2 == null || sessionLocal.compare(value3, value2) <= 0);
    }
    
    protected final boolean hideTable(final Table table, final SessionLocal sessionLocal) {
        return table.isHidden() && sessionLocal != this.database.getSystemSession();
    }
    
    public abstract ArrayList<Row> generateRows(final SessionLocal p0, final SearchRow p1, final SearchRow p2);
    
    @Override
    public boolean isInsertable() {
        return false;
    }
    
    @Override
    public final void removeRow(final SessionLocal sessionLocal, final Row row) {
        throw DbException.getUnsupportedException("META");
    }
    
    @Override
    public final void addRow(final SessionLocal sessionLocal, final Row row) {
        throw DbException.getUnsupportedException("META");
    }
    
    @Override
    public final void removeChildrenAndResources(final SessionLocal sessionLocal) {
        throw DbException.getUnsupportedException("META");
    }
    
    @Override
    public final void close(final SessionLocal sessionLocal) {
    }
    
    protected final void add(final SessionLocal sessionLocal, final ArrayList<Row> list, final Object... array) {
        final Value[] array2 = new Value[array.length];
        for (int i = 0; i < array.length; ++i) {
            final Object o = array[i];
            array2[i] = this.columns[i].convert(sessionLocal, (o == null) ? ValueNull.INSTANCE : ((o instanceof String) ? ValueVarchar.get((String)o) : o));
        }
        list.add(Row.get(array2, 1, list.size()));
    }
    
    @Override
    public final void checkRename() {
        throw DbException.getUnsupportedException("META");
    }
    
    @Override
    public final void checkSupportAlter() {
        throw DbException.getUnsupportedException("META");
    }
    
    @Override
    public final long truncate(final SessionLocal sessionLocal) {
        throw DbException.getUnsupportedException("META");
    }
    
    @Override
    public long getRowCount(final SessionLocal sessionLocal) {
        throw DbException.getInternalError(this.toString());
    }
    
    @Override
    public boolean canGetRowCount(final SessionLocal sessionLocal) {
        return false;
    }
    
    @Override
    public final boolean canDrop() {
        return false;
    }
    
    @Override
    public final TableType getTableType() {
        return TableType.SYSTEM_TABLE;
    }
    
    @Override
    public final Index getScanIndex(final SessionLocal sessionLocal) {
        return new MetaIndex(this, IndexColumn.wrap(this.columns), true);
    }
    
    @Override
    public final ArrayList<Index> getIndexes() {
        final ArrayList list = new ArrayList(2);
        if (this.metaIndex == null) {
            return list;
        }
        list.add(new MetaIndex(this, IndexColumn.wrap(this.columns), true));
        list.add(this.metaIndex);
        return list;
    }
    
    @Override
    public long getRowCountApproximation(final SessionLocal sessionLocal) {
        return 1000L;
    }
    
    @Override
    public final boolean isDeterministic() {
        return true;
    }
    
    @Override
    public final boolean canReference() {
        return false;
    }
}
