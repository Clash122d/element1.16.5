// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.ddl;

import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;

public class DeallocateProcedure extends DefineCommand
{
    private String procedureName;
    
    public DeallocateProcedure(final SessionLocal sessionLocal) {
        super(sessionLocal);
    }
    
    @Override
    public long update() {
        this.session.removeProcedure(this.procedureName);
        return 0L;
    }
    
    public void setProcedureName(final String procedureName) {
        this.procedureName = procedureName;
    }
    
    @Override
    public int getType() {
        return 35;
    }
}
