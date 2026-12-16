// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.table;

import ru.elementcraft.commons.__libraries__.h2.index.DualIndex;
import ru.elementcraft.commons.__libraries__.h2.index.Index;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;

public class DualTable extends VirtualTable
{
    public static final String NAME = "DUAL";
    
    public DualTable(final Database database) {
        super(database.getMainSchema(), 0, "DUAL");
        this.setColumns(new Column[0]);
    }
    
    @Override
    public StringBuilder getSQL(final StringBuilder sb, final int n) {
        return sb.append("DUAL");
    }
    
    @Override
    public boolean canGetRowCount(final SessionLocal sessionLocal) {
        return true;
    }
    
    @Override
    public long getRowCount(final SessionLocal sessionLocal) {
        return 1L;
    }
    
    @Override
    public TableType getTableType() {
        return TableType.SYSTEM_TABLE;
    }
    
    @Override
    public Index getScanIndex(final SessionLocal sessionLocal) {
        return new DualIndex(this);
    }
    
    @Override
    public long getMaxDataModificationId() {
        return 0L;
    }
    
    @Override
    public long getRowCountApproximation(final SessionLocal sessionLocal) {
        return 1L;
    }
    
    @Override
    public boolean isDeterministic() {
        return true;
    }
}
