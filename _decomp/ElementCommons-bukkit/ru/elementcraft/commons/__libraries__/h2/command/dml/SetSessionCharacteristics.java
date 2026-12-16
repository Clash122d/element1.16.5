// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.dml;

import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.engine.IsolationLevel;
import ru.elementcraft.commons.__libraries__.h2.command.Prepared;

public class SetSessionCharacteristics extends Prepared
{
    private final IsolationLevel isolationLevel;
    
    public SetSessionCharacteristics(final SessionLocal sessionLocal, final IsolationLevel isolationLevel) {
        super(sessionLocal);
        this.isolationLevel = isolationLevel;
    }
    
    @Override
    public boolean isTransactional() {
        return false;
    }
    
    @Override
    public long update() {
        this.session.setIsolationLevel(this.isolationLevel);
        return 0L;
    }
    
    @Override
    public boolean needRecompile() {
        return false;
    }
    
    @Override
    public ResultInterface queryMeta() {
        return null;
    }
    
    @Override
    public int getType() {
        return 67;
    }
}
