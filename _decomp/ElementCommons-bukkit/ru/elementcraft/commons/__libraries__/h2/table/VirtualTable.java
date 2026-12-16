// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.table;

import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.result.Row;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.index.Index;
import ru.elementcraft.commons.__libraries__.h2.index.IndexType;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;

public abstract class VirtualTable extends Table
{
    protected VirtualTable(final Schema schema, final int n, final String s) {
        super(schema, n, s, false, true);
    }
    
    @Override
    public void close(final SessionLocal sessionLocal) {
    }
    
    @Override
    public Index addIndex(final SessionLocal sessionLocal, final String s, final int n, final IndexColumn[] array, final int n2, final IndexType indexType, final boolean b, final String s2) {
        throw DbException.getUnsupportedException("Virtual table");
    }
    
    @Override
    public boolean isInsertable() {
        return false;
    }
    
    @Override
    public void removeRow(final SessionLocal sessionLocal, final Row row) {
        throw DbException.getUnsupportedException("Virtual table");
    }
    
    @Override
    public long truncate(final SessionLocal sessionLocal) {
        throw DbException.getUnsupportedException("Virtual table");
    }
    
    @Override
    public void addRow(final SessionLocal sessionLocal, final Row row) {
        throw DbException.getUnsupportedException("Virtual table");
    }
    
    @Override
    public void checkSupportAlter() {
        throw DbException.getUnsupportedException("Virtual table");
    }
    
    @Override
    public TableType getTableType() {
        return null;
    }
    
    @Override
    public ArrayList<Index> getIndexes() {
        return null;
    }
    
    @Override
    public boolean canReference() {
        return false;
    }
    
    @Override
    public boolean canDrop() {
        throw DbException.getInternalError(this.toString());
    }
    
    @Override
    public String getCreateSQL() {
        return null;
    }
    
    @Override
    public void checkRename() {
        throw DbException.getUnsupportedException("Virtual table");
    }
}
