// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate;

public interface SqmWhereClauseContainer
{
    SqmWhereClause getWhereClause();
    
    void applyPredicate(final SqmPredicate p0);
}
