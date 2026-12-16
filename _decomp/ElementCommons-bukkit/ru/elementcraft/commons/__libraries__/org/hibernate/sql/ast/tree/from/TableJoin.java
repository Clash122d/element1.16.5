// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;

public interface TableJoin extends SqlAstNode
{
    SqlAstJoinType getJoinType();
    
    Predicate getPredicate();
    
    SqlAstNode getJoinedNode();
    
    boolean isInitialized();
}
