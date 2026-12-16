// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression;

import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.util.ParserUtil;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.value.Value;

public final class Variable extends Operation0
{
    private final String name;
    private Value lastValue;
    
    public Variable(final SessionLocal sessionLocal, final String name) {
        this.name = name;
        this.lastValue = sessionLocal.getVariable(name);
    }
    
    @Override
    public int getCost() {
        return 0;
    }
    
    @Override
    public StringBuilder getUnenclosedSQL(final StringBuilder sb, final int n) {
        return ParserUtil.quoteIdentifier(sb.append('@'), this.name, n);
    }
    
    @Override
    public TypeInfo getType() {
        return this.lastValue.getType();
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        return this.lastValue = sessionLocal.getVariable(this.name);
    }
    
    @Override
    public boolean isEverything(final ExpressionVisitor expressionVisitor) {
        switch (expressionVisitor.getType()) {
            case 2: {
                return false;
            }
            default: {
                return true;
            }
        }
    }
    
    public String getName() {
        return this.name;
    }
}
