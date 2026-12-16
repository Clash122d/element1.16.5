// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.dml;

import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import java.util.ArrayList;

public abstract class CommandWithValues extends DataChangeStatement
{
    protected final ArrayList<Expression[]> valuesExpressionList;
    
    protected CommandWithValues(final SessionLocal sessionLocal) {
        super(sessionLocal);
        this.valuesExpressionList = Utils.newSmallArrayList();
    }
    
    public void addRow(final Expression[] e) {
        this.valuesExpressionList.add(e);
    }
}
