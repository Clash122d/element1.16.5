// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.dml;

import ru.elementcraft.commons.__libraries__.h2.table.DataChangeDeltaTable;
import ru.elementcraft.commons.__libraries__.h2.result.ResultTarget;
import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.command.Prepared;

public abstract class DataChangeStatement extends Prepared
{
    private boolean isPrepared;
    
    protected DataChangeStatement(final SessionLocal sessionLocal) {
        super(sessionLocal);
    }
    
    @Override
    public final void prepare() {
        if (this.isPrepared) {
            return;
        }
        this.doPrepare();
        this.isPrepared = true;
    }
    
    abstract void doPrepare();
    
    public abstract String getStatementName();
    
    public abstract Table getTable();
    
    @Override
    public final boolean isTransactional() {
        return true;
    }
    
    @Override
    public final ResultInterface queryMeta() {
        return null;
    }
    
    @Override
    public boolean isCacheable() {
        return true;
    }
    
    @Override
    public final long update() {
        return this.update(null, null);
    }
    
    public abstract long update(final ResultTarget p0, final DataChangeDeltaTable.ResultOption p1);
}
