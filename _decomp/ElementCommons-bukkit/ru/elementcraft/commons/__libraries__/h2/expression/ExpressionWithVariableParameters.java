// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression;

import ru.elementcraft.commons.__libraries__.h2.message.DbException;

public interface ExpressionWithVariableParameters
{
    void addParameter(final Expression p0);
    
    void doneWithParameters() throws DbException;
}
