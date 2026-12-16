// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.index;

import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.result.Row;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.table.IndexColumn;
import ru.elementcraft.commons.__libraries__.h2.table.VirtualTable;

public abstract class VirtualTableIndex extends Index
{
    protected VirtualTableIndex(final VirtualTable virtualTable, final String s, final IndexColumn[] array) {
        super(virtualTable, 0, s, array, 0, IndexType.createNonUnique(true));
    }
    
    @Override
    public void close(final SessionLocal sessionLocal) {
    }
    
    @Override
    public void add(final SessionLocal sessionLocal, final Row row) {
        throw DbException.getUnsupportedException("Virtual table");
    }
    
    @Override
    public void remove(final SessionLocal sessionLocal, final Row row) {
        throw DbException.getUnsupportedException("Virtual table");
    }
    
    @Override
    public void remove(final SessionLocal sessionLocal) {
        throw DbException.getUnsupportedException("Virtual table");
    }
    
    @Override
    public void truncate(final SessionLocal sessionLocal) {
        throw DbException.getUnsupportedException("Virtual table");
    }
    
    @Override
    public boolean needRebuild() {
        return false;
    }
    
    @Override
    public void checkRename() {
        throw DbException.getUnsupportedException("Virtual table");
    }
    
    @Override
    public long getRowCount(final SessionLocal sessionLocal) {
        return this.table.getRowCount(sessionLocal);
    }
    
    @Override
    public long getRowCountApproximation(final SessionLocal sessionLocal) {
        return this.table.getRowCountApproximation(sessionLocal);
    }
}
