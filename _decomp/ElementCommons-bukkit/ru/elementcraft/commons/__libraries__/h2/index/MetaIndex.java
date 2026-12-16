// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.index;

import ru.elementcraft.commons.__libraries__.h2.table.Column;
import ru.elementcraft.commons.__libraries__.h2.command.query.AllColumnsForPlan;
import ru.elementcraft.commons.__libraries__.h2.result.SortOrder;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.result.SearchRow;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.result.Row;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.table.IndexColumn;
import ru.elementcraft.commons.__libraries__.h2.table.MetaTable;

public class MetaIndex extends Index
{
    private final MetaTable meta;
    private final boolean scan;
    
    public MetaIndex(final MetaTable meta, final IndexColumn[] array, final boolean scan) {
        super(meta, 0, null, array, 0, IndexType.createNonUnique(true));
        this.meta = meta;
        this.scan = scan;
    }
    
    @Override
    public void close(final SessionLocal sessionLocal) {
    }
    
    @Override
    public void add(final SessionLocal sessionLocal, final Row row) {
        throw DbException.getUnsupportedException("META");
    }
    
    @Override
    public void remove(final SessionLocal sessionLocal, final Row row) {
        throw DbException.getUnsupportedException("META");
    }
    
    @Override
    public Cursor find(final SessionLocal sessionLocal, final SearchRow searchRow, final SearchRow searchRow2) {
        return new MetaCursor(this.meta.generateRows(sessionLocal, searchRow, searchRow2));
    }
    
    @Override
    public double getCost(final SessionLocal sessionLocal, final int[] array, final TableFilter[] array2, final int n, final SortOrder sortOrder, final AllColumnsForPlan allColumnsForPlan) {
        if (this.scan) {
            return 10000.0;
        }
        return (double)this.getCostRangeIndex(array, 1000L, array2, n, sortOrder, false, allColumnsForPlan);
    }
    
    @Override
    public void truncate(final SessionLocal sessionLocal) {
        throw DbException.getUnsupportedException("META");
    }
    
    @Override
    public void remove(final SessionLocal sessionLocal) {
        throw DbException.getUnsupportedException("META");
    }
    
    @Override
    public int getColumnIndex(final Column column) {
        if (this.scan) {
            return -1;
        }
        return super.getColumnIndex(column);
    }
    
    @Override
    public boolean isFirstColumn(final Column column) {
        return !this.scan && super.isFirstColumn(column);
    }
    
    @Override
    public void checkRename() {
        throw DbException.getUnsupportedException("META");
    }
    
    @Override
    public boolean needRebuild() {
        return false;
    }
    
    @Override
    public String getCreateSQL() {
        return null;
    }
    
    @Override
    public long getRowCount(final SessionLocal sessionLocal) {
        return 1000L;
    }
    
    @Override
    public long getRowCountApproximation(final SessionLocal sessionLocal) {
        return 1000L;
    }
    
    @Override
    public long getDiskSpaceUsed() {
        return this.meta.getDiskSpaceUsed();
    }
    
    @Override
    public String getPlanSQL() {
        return "meta";
    }
}
