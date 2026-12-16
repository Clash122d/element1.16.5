// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;

public interface SqlAstNode
{
    void accept(final SqlAstWalker p0);
}
