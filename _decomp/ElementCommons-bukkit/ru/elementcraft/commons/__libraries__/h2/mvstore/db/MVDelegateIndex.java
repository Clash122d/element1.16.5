// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mvstore.db;

import ru.elementcraft.commons.__libraries__.h2.command.query.AllColumnsForPlan;
import ru.elementcraft.commons.__libraries__.h2.result.SortOrder;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.index.Cursor;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.value.VersionedValue;
import ru.elementcraft.commons.__libraries__.h2.mvstore.MVMap;
import ru.elementcraft.commons.__libraries__.h2.result.Row;
import java.util.List;
import ru.elementcraft.commons.__libraries__.h2.result.RowFactory;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.table.IndexColumn;
import ru.elementcraft.commons.__libraries__.h2.table.Column;
import ru.elementcraft.commons.__libraries__.h2.index.IndexType;
import ru.elementcraft.commons.__libraries__.h2.result.SearchRow;

public class MVDelegateIndex extends MVIndex<Long, SearchRow>
{
    private final MVPrimaryIndex mainIndex;
    
    public MVDelegateIndex(final MVTable mvTable, final int n, final String s, final MVPrimaryIndex mainIndex, final IndexType indexType) {
        super(mvTable, n, s, IndexColumn.wrap(new Column[] { mvTable.getColumn(mainIndex.getMainIndexColumn()) }), 1, indexType);
        this.mainIndex = mainIndex;
        if (n < 0) {
            throw DbException.getInternalError(s);
        }
    }
    
    @Override
    public RowFactory getRowFactory() {
        return this.mainIndex.getRowFactory();
    }
    
    @Override
    public void addRowsToBuffer(final List<Row> list, final String s) {
        throw DbException.getInternalError();
    }
    
    @Override
    public void addBufferedRows(final List<String> list) {
        throw DbException.getInternalError();
    }
    
    @Override
    public MVMap<Long, VersionedValue<SearchRow>> getMVMap() {
        return this.mainIndex.getMVMap();
    }
    
    @Override
    public void add(final SessionLocal sessionLocal, final Row row) {
    }
    
    @Override
    public Row getRow(final SessionLocal sessionLocal, final long n) {
        return this.mainIndex.getRow(sessionLocal, n);
    }
    
    @Override
    public boolean isRowIdIndex() {
        return true;
    }
    
    @Override
    public boolean canGetFirstOrLast() {
        return true;
    }
    
    @Override
    public void close(final SessionLocal sessionLocal) {
    }
    
    @Override
    public Cursor find(final SessionLocal sessionLocal, final SearchRow searchRow, final SearchRow searchRow2) {
        return this.mainIndex.find(sessionLocal, searchRow, searchRow2);
    }
    
    @Override
    public Cursor findFirstOrLast(final SessionLocal sessionLocal, final boolean b) {
        return this.mainIndex.findFirstOrLast(sessionLocal, b);
    }
    
    @Override
    public int getColumnIndex(final Column column) {
        if (column.getColumnId() == this.mainIndex.getMainIndexColumn()) {
            return 0;
        }
        return -1;
    }
    
    @Override
    public boolean isFirstColumn(final Column column) {
        return this.getColumnIndex(column) == 0;
    }
    
    @Override
    public double getCost(final SessionLocal sessionLocal, final int[] array, final TableFilter[] array2, final int n, final SortOrder sortOrder, final AllColumnsForPlan allColumnsForPlan) {
        return (double)(10L * this.getCostRangeIndex(array, this.mainIndex.getRowCountApproximation(sessionLocal), array2, n, sortOrder, true, allColumnsForPlan));
    }
    
    @Override
    public boolean needRebuild() {
        return false;
    }
    
    @Override
    public void remove(final SessionLocal sessionLocal, final Row row) {
    }
    
    @Override
    public void update(final SessionLocal sessionLocal, final Row row, final Row row2) {
    }
    
    @Override
    public void remove(final SessionLocal sessionLocal) {
        this.mainIndex.setMainIndexColumn(-1);
    }
    
    @Override
    public void truncate(final SessionLocal sessionLocal) {
    }
    
    @Override
    public long getRowCount(final SessionLocal sessionLocal) {
        return this.mainIndex.getRowCount(sessionLocal);
    }
    
    @Override
    public long getRowCountApproximation(final SessionLocal sessionLocal) {
        return this.mainIndex.getRowCountApproximation(sessionLocal);
    }
}
