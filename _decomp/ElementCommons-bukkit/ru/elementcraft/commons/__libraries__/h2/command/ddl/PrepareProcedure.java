// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.ddl;

import ru.elementcraft.commons.__libraries__.h2.expression.Parameter;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.engine.Procedure;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.command.Prepared;

public class PrepareProcedure extends DefineCommand
{
    private String procedureName;
    private Prepared prepared;
    
    public PrepareProcedure(final SessionLocal sessionLocal) {
        super(sessionLocal);
    }
    
    public void checkParameters() {
    }
    
    @Override
    public long update() {
        final Procedure procedure = new Procedure(this.procedureName, this.prepared);
        this.prepared.setParameterList(this.parameters);
        this.prepared.setPrepareAlways(this.prepareAlways);
        this.prepared.prepare();
        this.session.addProcedure(procedure);
        return 0L;
    }
    
    public void setProcedureName(final String procedureName) {
        this.procedureName = procedureName;
    }
    
    public void setPrepared(final Prepared prepared) {
        this.prepared = prepared;
    }
    
    @Override
    public ArrayList<Parameter> getParameters() {
        return new ArrayList<Parameter>(0);
    }
    
    @Override
    public int getType() {
        return 51;
    }
}
