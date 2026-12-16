// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstJoinType;

@FunctionalInterface
public interface TableReferenceJoinPredicateProducer
{
    Predicate producePredicate(final TableReference p0, final TableReference p1, final SqlAstJoinType p2);
}
