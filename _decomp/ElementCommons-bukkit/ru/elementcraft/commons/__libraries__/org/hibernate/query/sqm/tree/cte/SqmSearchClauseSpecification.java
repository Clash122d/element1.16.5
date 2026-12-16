// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.cte;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCteCriteriaAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.NullPrecedence;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SortDirection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaSearchOrder;

public class SqmSearchClauseSpecification implements JpaSearchOrder
{
    private final SqmCteTableColumn cteColumn;
    private final SortDirection sortOrder;
    private NullPrecedence nullPrecedence;
    
    public SqmSearchClauseSpecification(final SqmCteTableColumn cteColumn, final SortDirection sortOrder, final NullPrecedence nullPrecedence) {
        if (cteColumn == null) {
            throw new IllegalArgumentException("Null cte column");
        }
        this.cteColumn = cteColumn;
        this.sortOrder = sortOrder;
        this.nullPrecedence = nullPrecedence;
    }
    
    public SqmSearchClauseSpecification copy(final SqmCopyContext context) {
        return new SqmSearchClauseSpecification(this.cteColumn, this.sortOrder, this.nullPrecedence);
    }
    
    public SqmCteTableColumn getCteColumn() {
        return this.cteColumn;
    }
    
    @Override
    public JpaSearchOrder nullPrecedence(final NullPrecedence precedence) {
        this.nullPrecedence = precedence;
        return this;
    }
    
    @Override
    public boolean isAscending() {
        return this.sortOrder == SortDirection.ASCENDING;
    }
    
    @Override
    public JpaSearchOrder reverse() {
        final SortDirection newSortOrder = (this.sortOrder == null) ? SortDirection.DESCENDING : this.sortOrder.reverse();
        return new SqmSearchClauseSpecification(this.cteColumn, newSortOrder, this.nullPrecedence);
    }
    
    @Override
    public JpaCteCriteriaAttribute getAttribute() {
        return this.cteColumn;
    }
    
    @Override
    public SortDirection getSortOrder() {
        return this.sortOrder;
    }
    
    @Override
    public NullPrecedence getNullPrecedence() {
        return this.nullPrecedence;
    }
}
