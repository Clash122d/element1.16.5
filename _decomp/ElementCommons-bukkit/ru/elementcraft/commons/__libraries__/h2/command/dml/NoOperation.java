// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.dml;

import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.command.Prepared;

public class NoOperation extends Prepared
{
    public NoOperation(final SessionLocal sessionLocal) {
        super(sessionLocal);
    }
    
    @Override
    public long update() {
        return 0L;
    }
    
    @Override
    public boolean isTransactional() {
        return true;
    }
    
    @Override
    public boolean needRecompile() {
        return false;
    }
    
    @Override
    public boolean isReadOnly() {
        return true;
    }
    
    @Override
    public ResultInterface queryMeta() {
        return null;
    }
    
    @Override
    public int getType() {
        return 63;
    }
}
