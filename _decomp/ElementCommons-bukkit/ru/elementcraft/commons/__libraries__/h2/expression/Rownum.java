// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression;

import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBigint;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.command.Prepared;

public final class Rownum extends Operation0
{
    private final Prepared prepared;
    private boolean singleRow;
    
    public Rownum(final Prepared prepared) {
        if (prepared == null) {
            throw DbException.getInternalError();
        }
        this.prepared = prepared;
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        return ValueBigint.get(this.prepared.getCurrentRowNumber());
    }
    
    @Override
    public TypeInfo getType() {
        return TypeInfo.TYPE_BIGINT;
    }
    
    @Override
    public StringBuilder getUnenclosedSQL(final StringBuilder sb, final int n) {
        return sb.append("ROWNUM()");
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        return this.singleRow ? ValueExpression.get(ValueBigint.get(1L)) : this;
    }
    
    @Override
    public boolean isEverything(final ExpressionVisitor expressionVisitor) {
        switch (expressionVisitor.getType()) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 8: {
                return false;
            }
            case 11: {
                if (expressionVisitor.getQueryLevel() > 0) {
                    this.singleRow = true;
                    break;
                }
                break;
            }
        }
        return true;
    }
    
    @Override
    public int getCost() {
        return 0;
    }
}
