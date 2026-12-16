// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria;

import java.util.List;

public interface Predicate extends Expression<Boolean>
{
    BooleanOperator getOperator();
    
    boolean isNegated();
    
    List<Expression<Boolean>> getExpressions();
    
    Predicate not();
    
    public enum BooleanOperator
    {
        AND, 
        OR;
    }
}
