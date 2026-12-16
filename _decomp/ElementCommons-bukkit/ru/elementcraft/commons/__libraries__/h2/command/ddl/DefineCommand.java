// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.ddl;

import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.command.Prepared;

public abstract class DefineCommand extends Prepared
{
    protected boolean transactional;
    
    DefineCommand(final SessionLocal sessionLocal) {
        super(sessionLocal);
    }
    
    @Override
    public boolean isReadOnly() {
        return false;
    }
    
    @Override
    public ResultInterface queryMeta() {
        return null;
    }
    
    public void setTransactional(final boolean transactional) {
        this.transactional = transactional;
    }
    
    @Override
    public boolean isTransactional() {
        return this.transactional;
    }
}
