// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mvstore.db;

import ru.elementcraft.commons.__libraries__.h2.result.ResultExternal;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.mvstore.type.DataType;
import ru.elementcraft.commons.__libraries__.h2.mvstore.type.LongDataType;
import ru.elementcraft.commons.__libraries__.h2.table.IndexColumn;
import ru.elementcraft.commons.__libraries__.h2.value.Typed;
import ru.elementcraft.commons.__libraries__.h2.store.DataHandler;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.result.RowFactory;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.mvstore.Cursor;
import ru.elementcraft.commons.__libraries__.h2.value.ValueRow;
import ru.elementcraft.commons.__libraries__.h2.mvstore.MVMap;

class MVPlainTempResult extends MVTempResult
{
    private final MVMap<Long, ValueRow> map;
    private long counter;
    private Cursor<Long, ValueRow> cursor;
    
    private MVPlainTempResult(final MVPlainTempResult mvPlainTempResult) {
        super(mvPlainTempResult);
        this.map = mvPlainTempResult.map;
    }
    
    MVPlainTempResult(final Database database, final Expression[] array, final int n, final int n2) {
        super(database, array, n, n2);
        final ValueDataType valueDataType = new ValueDataType(database, new int[n2]);
        valueDataType.setRowFactory(RowFactory.DefaultRowFactory.INSTANCE.createRowFactory(database, database.getCompareMode(), database, array, null, false));
        this.map = this.store.openMap("tmp", (MVMap.MapBuilder<MVMap<Long, ValueRow>, Object, Object>)new MVMap.Builder().keyType((DataType)LongDataType.INSTANCE).valueType(valueDataType).singleWriter());
    }
    
    @Override
    public int addRow(final Value[] array) {
        assert this.parent == null;
        this.map.append(this.counter++, ValueRow.get(array));
        return ++this.rowCount;
    }
    
    @Override
    public boolean contains(final Value[] array) {
        throw DbException.getUnsupportedException("contains()");
    }
    
    @Override
    public synchronized ResultExternal createShallowCopy() {
        if (this.parent != null) {
            return this.parent.createShallowCopy();
        }
        if (this.closed) {
            return null;
        }
        ++this.childCount;
        return new MVPlainTempResult(this);
    }
    
    @Override
    public Value[] next() {
        if (this.cursor == null) {
            this.cursor = this.map.cursor(null);
        }
        if (!this.cursor.hasNext()) {
            return null;
        }
        this.cursor.next();
        return this.cursor.getValue().getList();
    }
    
    @Override
    public int removeRow(final Value[] array) {
        throw DbException.getUnsupportedException("removeRow()");
    }
    
    @Override
    public void reset() {
        this.cursor = null;
    }
}
