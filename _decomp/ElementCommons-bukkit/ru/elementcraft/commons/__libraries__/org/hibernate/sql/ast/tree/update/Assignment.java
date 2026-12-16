// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;

public class Assignment implements SqlAstNode
{
    private final Assignable assignable;
    private final Expression assignedValue;
    
    public Assignment(final Assignable assignable, final Expression assignedValue) {
        this.assignable = assignable;
        this.assignedValue = assignedValue;
    }
    
    public Assignable getAssignable() {
        return this.assignable;
    }
    
    public Expression getAssignedValue() {
        return this.assignedValue;
    }
    
    @Override
    public void accept(final SqlAstWalker sqlTreeWalker) {
        sqlTreeWalker.visitAssignment(this);
    }
}
