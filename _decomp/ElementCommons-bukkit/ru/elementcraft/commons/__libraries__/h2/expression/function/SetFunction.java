// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.function;

import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionVisitor;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.expression.Variable;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

public final class SetFunction extends Function2
{
    public SetFunction(final Expression expression, final Expression expression2) {
        super(expression, expression2);
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        final Variable variable = (Variable)this.left;
        final Value value = this.right.getValue(sessionLocal);
        sessionLocal.setVariable(variable.getName(), value);
        return value;
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        this.left = this.left.optimize(sessionLocal);
        this.right = this.right.optimize(sessionLocal);
        this.type = this.right.getType();
        if (!(this.left instanceof Variable)) {
            throw DbException.get(90137, this.left.getTraceSQL());
        }
        return this;
    }
    
    @Override
    public String getName() {
        return "SET";
    }
    
    @Override
    public boolean isEverything(final ExpressionVisitor expressionVisitor) {
        if (!super.isEverything(expressionVisitor)) {
            return false;
        }
        switch (expressionVisitor.getType()) {
            case 2:
            case 5:
            case 8: {
                return false;
            }
            default: {
                return true;
            }
        }
    }
}
