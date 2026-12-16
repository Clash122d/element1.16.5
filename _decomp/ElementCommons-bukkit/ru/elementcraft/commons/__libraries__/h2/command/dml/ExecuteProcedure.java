// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.dml;

import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import ru.elementcraft.commons.__libraries__.h2.expression.Parameter;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.engine.Procedure;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.command.Prepared;

public class ExecuteProcedure extends Prepared
{
    private final ArrayList<Expression> expressions;
    private Procedure procedure;
    
    public ExecuteProcedure(final SessionLocal sessionLocal) {
        super(sessionLocal);
        this.expressions = Utils.newSmallArrayList();
    }
    
    public void setProcedure(final Procedure procedure) {
        this.procedure = procedure;
    }
    
    public void setExpression(final int index, final Expression element) {
        this.expressions.add(index, element);
    }
    
    private void setParameters() {
        final ArrayList<Parameter> parameters = this.procedure.getPrepared().getParameters();
        for (int n = 0; parameters != null && n < parameters.size() && n < this.expressions.size(); ++n) {
            ((Parameter)parameters.get(n)).setValue(this.expressions.get(n).getValue(this.session));
        }
    }
    
    @Override
    public boolean isQuery() {
        return this.procedure.getPrepared().isQuery();
    }
    
    @Override
    public long update() {
        this.setParameters();
        return this.procedure.getPrepared().update();
    }
    
    @Override
    public ResultInterface query(final long n) {
        this.setParameters();
        return this.procedure.getPrepared().query(n);
    }
    
    @Override
    public boolean isTransactional() {
        return true;
    }
    
    @Override
    public ResultInterface queryMeta() {
        return this.procedure.getPrepared().queryMeta();
    }
    
    @Override
    public int getType() {
        return 59;
    }
}
