// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.NullPrecedence;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SortDirection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;

public class SortSpecification implements SqlAstNode
{
    private final Expression sortExpression;
    private final SortDirection sortOrder;
    private final NullPrecedence nullPrecedence;
    private final boolean ignoreCase;
    
    public SortSpecification(final Expression sortExpression, final SortDirection sortOrder) {
        this(sortExpression, sortOrder, NullPrecedence.NONE);
    }
    
    public SortSpecification(final Expression sortExpression, final SortDirection sortOrder, final NullPrecedence nullPrecedence) {
        this(sortExpression, sortOrder, nullPrecedence, false);
    }
    
    public SortSpecification(final Expression sortExpression, final SortDirection sortOrder, final NullPrecedence nullPrecedence, final boolean ignoreCase) {
        assert sortExpression != null;
        assert sortOrder != null;
        assert nullPrecedence != null;
        this.sortExpression = sortExpression;
        this.sortOrder = sortOrder;
        this.nullPrecedence = nullPrecedence;
        this.ignoreCase = ignoreCase;
    }
    
    public Expression getSortExpression() {
        return this.sortExpression;
    }
    
    public SortDirection getSortOrder() {
        return this.sortOrder;
    }
    
    public NullPrecedence getNullPrecedence() {
        return this.nullPrecedence;
    }
    
    public boolean isIgnoreCase() {
        return this.ignoreCase;
    }
    
    @Override
    public void accept(final SqlAstWalker sqlTreeWalker) {
        sqlTreeWalker.visitSortSpecification(this);
    }
}
