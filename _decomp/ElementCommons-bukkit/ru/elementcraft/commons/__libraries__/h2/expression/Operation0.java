// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression;

import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.table.ColumnResolver;

public abstract class Operation0 extends Expression
{
    protected Operation0() {
    }
    
    @Override
    public void mapColumns(final ColumnResolver columnResolver, final int n, final int n2) {
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        return this;
    }
    
    @Override
    public void setEvaluatable(final TableFilter tableFilter, final boolean b) {
    }
    
    @Override
    public void updateAggregate(final SessionLocal sessionLocal, final int n) {
    }
}
