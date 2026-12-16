// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;

public interface SqlTupleContainer
{
    SqlTuple getSqlTuple();
    
    default SqlTuple getSqlTuple(final SqlAstNode expression) {
        if (expression instanceof SqlTupleContainer) {
            return ((SqlTupleContainer)expression).getSqlTuple();
        }
        return null;
    }
}
