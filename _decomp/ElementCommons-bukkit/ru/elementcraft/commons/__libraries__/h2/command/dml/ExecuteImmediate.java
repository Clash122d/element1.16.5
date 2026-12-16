// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.dml;

import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.command.Prepared;

public class ExecuteImmediate extends Prepared
{
    private Expression statement;
    
    public ExecuteImmediate(final SessionLocal sessionLocal, final Expression expression) {
        super(sessionLocal);
        this.statement = expression.optimize(sessionLocal);
    }
    
    @Override
    public long update() {
        final String string = this.statement.getValue(this.session).getString();
        if (string == null) {
            throw DbException.getInvalidValueException("SQL command", null);
        }
        final Prepared prepare = this.session.prepare(string);
        if (prepare.isQuery()) {
            throw DbException.get(42001, string, "<not a query>");
        }
        return prepare.update();
    }
    
    @Override
    public boolean isTransactional() {
        return true;
    }
    
    @Override
    public int getType() {
        return 91;
    }
    
    @Override
    public ResultInterface queryMeta() {
        return null;
    }
}
