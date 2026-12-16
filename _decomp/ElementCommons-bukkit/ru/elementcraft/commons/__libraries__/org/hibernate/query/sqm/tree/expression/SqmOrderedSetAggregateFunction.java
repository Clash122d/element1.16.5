// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmOrderByClause;

public interface SqmOrderedSetAggregateFunction<T> extends SqmAggregateFunction<T>
{
    SqmOrderByClause getWithinGroup();
}
