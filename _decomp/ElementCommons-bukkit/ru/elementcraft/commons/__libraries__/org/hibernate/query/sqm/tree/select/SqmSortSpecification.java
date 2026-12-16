// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Order;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.NullPrecedence;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SortDirection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaOrder;

public class SqmSortSpecification implements JpaOrder
{
    private final SqmExpression sortExpression;
    private final SortDirection sortOrder;
    private final boolean ignoreCase;
    private NullPrecedence nullPrecedence;
    
    public SqmSortSpecification(final SqmExpression sortExpression, final SortDirection sortOrder, final NullPrecedence nullPrecedence) {
        this(sortExpression, sortOrder, nullPrecedence, false);
    }
    
    public SqmSortSpecification(final SqmExpression sortExpression, final SortDirection sortOrder, final NullPrecedence nullPrecedence, final boolean ignoreCase) {
        assert sortExpression != null;
        assert sortOrder != null;
        assert nullPrecedence != null;
        this.sortExpression = sortExpression;
        this.sortOrder = sortOrder;
        this.nullPrecedence = nullPrecedence;
        this.ignoreCase = ignoreCase;
    }
    
    public SqmSortSpecification(final SqmExpression sortExpression) {
        this(sortExpression, SortDirection.ASCENDING, NullPrecedence.NONE);
    }
    
    public SqmSortSpecification(final SqmExpression sortExpression, final SortDirection sortOrder) {
        this(sortExpression, sortOrder, NullPrecedence.NONE);
    }
    
    public SqmSortSpecification copy(final SqmCopyContext context) {
        return new SqmSortSpecification(this.sortExpression.copy(context), this.sortOrder, this.nullPrecedence, this.ignoreCase);
    }
    
    public SqmExpression<?> getSortExpression() {
        return this.sortExpression;
    }
    
    @Override
    public SortDirection getSortDirection() {
        return this.sortOrder;
    }
    
    public boolean isIgnoreCase() {
        return this.ignoreCase;
    }
    
    @Override
    public JpaOrder nullPrecedence(final NullPrecedence nullPrecedence) {
        this.nullPrecedence = nullPrecedence;
        return this;
    }
    
    @Override
    public NullPrecedence getNullPrecedence() {
        return this.nullPrecedence;
    }
    
    @Override
    public JpaOrder reverse() {
        final SortDirection newSortOrder = (this.sortOrder == null) ? SortDirection.DESCENDING : this.sortOrder.reverse();
        return new SqmSortSpecification(this.sortExpression, newSortOrder, this.nullPrecedence, this.ignoreCase);
    }
    
    @Override
    public JpaExpression<?> getExpression() {
        return this.getSortExpression();
    }
    
    @Override
    public boolean isAscending() {
        return this.sortOrder == SortDirection.ASCENDING;
    }
    
    public void appendHqlString(final StringBuilder sb) {
        this.sortExpression.appendHqlString(sb);
        if (this.sortOrder == SortDirection.DESCENDING) {
            sb.append(" desc");
            if (this.nullPrecedence != null) {
                if (this.nullPrecedence == NullPrecedence.FIRST) {
                    sb.append(" nulls first");
                }
                else {
                    sb.append(" nulls last");
                }
            }
        }
        else if (this.nullPrecedence != null) {
            sb.append(" asc");
            if (this.nullPrecedence == NullPrecedence.FIRST) {
                sb.append(" nulls first");
            }
            else {
                sb.append(" nulls last");
            }
        }
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SqmSortSpecification)) {
            return false;
        }
        final SqmSortSpecification that = (SqmSortSpecification)o;
        return Objects.equals(this.sortExpression, that.sortExpression) && this.sortOrder == that.sortOrder && this.nullPrecedence == that.nullPrecedence;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.sortExpression, this.sortOrder, this.nullPrecedence);
    }
}
