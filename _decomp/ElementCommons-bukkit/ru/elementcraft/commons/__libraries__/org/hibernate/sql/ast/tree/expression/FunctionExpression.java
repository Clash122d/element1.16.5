// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import java.util.List;

public interface FunctionExpression extends Expression
{
    String getFunctionName();
    
    List<? extends SqlAstNode> getArguments();
}
