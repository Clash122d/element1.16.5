// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.table;

import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.schema.Domain;

public interface ColumnTemplate
{
    Domain getDomain();
    
    void setDomain(final Domain p0);
    
    void setDefaultExpression(final SessionLocal p0, final Expression p1);
    
    Expression getDefaultExpression();
    
    Expression getEffectiveDefaultExpression();
    
    String getDefaultSQL();
    
    void setOnUpdateExpression(final SessionLocal p0, final Expression p1);
    
    Expression getOnUpdateExpression();
    
    Expression getEffectiveOnUpdateExpression();
    
    String getOnUpdateSQL();
    
    void prepareExpressions(final SessionLocal p0);
}
