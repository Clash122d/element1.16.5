// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmPredicate;

public interface SqmQualifiedJoin<O, T> extends SqmJoin<O, T>
{
    SqmPredicate getJoinPredicate();
    
    void setJoinPredicate(final SqmPredicate p0);
}
