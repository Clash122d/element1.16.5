// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;

public interface SqmAliasedExpressionContainer<T extends SqmAliasedNode<?>>
{
    T add(final SqmExpression<?> p0, final String p1);
    
    void add(final T p0);
}
