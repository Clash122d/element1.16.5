// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmAliasedNodeRef;
import java.util.ArrayList;
import java.util.function.Function;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.FetchClauseType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;

public abstract class QueryPart implements SqlAstNode
{
    private final boolean isRoot;
    private boolean hasPositionalSortItem;
    private List<SortSpecification> sortSpecifications;
    private Expression offsetClauseExpression;
    private Expression fetchClauseExpression;
    private FetchClauseType fetchClauseType;
    
    public QueryPart(final boolean isRoot) {
        this.fetchClauseType = FetchClauseType.ROWS_ONLY;
        this.isRoot = isRoot;
    }
    
    protected QueryPart(final boolean isRoot, final QueryPart original) {
        this.fetchClauseType = FetchClauseType.ROWS_ONLY;
        this.isRoot = isRoot;
        this.hasPositionalSortItem = original.hasPositionalSortItem;
        this.sortSpecifications = original.sortSpecifications;
        this.offsetClauseExpression = original.offsetClauseExpression;
        this.fetchClauseExpression = original.fetchClauseExpression;
        this.fetchClauseType = original.fetchClauseType;
    }
    
    public abstract QuerySpec getFirstQuerySpec();
    
    public abstract QuerySpec getLastQuerySpec();
    
    public abstract void visitQuerySpecs(final Consumer<QuerySpec> p0);
    
    public abstract <T> T queryQuerySpecs(final Function<QuerySpec, T> p0);
    
    public boolean isRoot() {
        return this.isRoot;
    }
    
    public boolean hasSortSpecifications() {
        return this.sortSpecifications != null && !this.sortSpecifications.isEmpty();
    }
    
    public boolean hasPositionalSortItem() {
        return this.hasPositionalSortItem;
    }
    
    public List<SortSpecification> getSortSpecifications() {
        return this.sortSpecifications;
    }
    
    public void visitSortSpecifications(final Consumer<SortSpecification> consumer) {
        if (this.sortSpecifications != null) {
            this.sortSpecifications.forEach(consumer);
        }
    }
    
    public void addSortSpecification(final SortSpecification specification) {
        if (this.sortSpecifications == null) {
            this.sortSpecifications = new ArrayList<SortSpecification>();
        }
        this.sortSpecifications.add(specification);
        if (this.isRoot && specification.getSortExpression() instanceof SqmAliasedNodeRef) {
            this.hasPositionalSortItem = true;
        }
    }
    
    public boolean hasOffsetOrFetchClause() {
        return this.offsetClauseExpression != null || this.fetchClauseExpression != null;
    }
    
    public Expression getOffsetClauseExpression() {
        return this.offsetClauseExpression;
    }
    
    public void setOffsetClauseExpression(final Expression offsetClauseExpression) {
        this.offsetClauseExpression = offsetClauseExpression;
    }
    
    public Expression getFetchClauseExpression() {
        return this.fetchClauseExpression;
    }
    
    public void setFetchClauseExpression(final Expression fetchClauseExpression, final FetchClauseType fetchClauseType) {
        if (fetchClauseExpression == null) {
            this.fetchClauseExpression = null;
            this.fetchClauseType = FetchClauseType.ROWS_ONLY;
        }
        else {
            if (fetchClauseType == null) {
                throw new IllegalArgumentException("Fetch clause may not be null");
            }
            this.fetchClauseExpression = fetchClauseExpression;
            this.fetchClauseType = fetchClauseType;
        }
    }
    
    public FetchClauseType getFetchClauseType() {
        return this.fetchClauseType;
    }
}
