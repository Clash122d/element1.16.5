// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select;

import java.util.Collection;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmAliasedNodeRef;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

public class SqmOrderByClause implements Serializable
{
    private boolean hasPositionalSortItem;
    private List<SqmSortSpecification> sortSpecifications;
    
    public SqmOrderByClause() {
    }
    
    public SqmOrderByClause(final int estimateSize) {
        this.sortSpecifications = new ArrayList<SqmSortSpecification>(estimateSize);
    }
    
    private SqmOrderByClause(final boolean hasPositionalSortItem, final List<SqmSortSpecification> sortSpecifications) {
        this.hasPositionalSortItem = hasPositionalSortItem;
        this.sortSpecifications = sortSpecifications;
    }
    
    public SqmOrderByClause copy(final SqmCopyContext context) {
        List<SqmSortSpecification> sortSpecifications;
        if (this.sortSpecifications == null) {
            sortSpecifications = null;
        }
        else {
            sortSpecifications = new ArrayList<SqmSortSpecification>(this.sortSpecifications.size());
            for (final SqmSortSpecification sortSpecification : this.sortSpecifications) {
                sortSpecifications.add(sortSpecification.copy(context));
            }
        }
        return new SqmOrderByClause(this.hasPositionalSortItem, sortSpecifications);
    }
    
    public boolean hasPositionalSortItem() {
        return this.hasPositionalSortItem;
    }
    
    public SqmOrderByClause addSortSpecification(final SqmSortSpecification sortSpecification) {
        if (this.sortSpecifications == null) {
            this.sortSpecifications = new ArrayList<SqmSortSpecification>();
        }
        this.sortSpecifications.add(sortSpecification);
        if (sortSpecification.getExpression() instanceof SqmAliasedNodeRef) {
            this.hasPositionalSortItem = true;
        }
        return this;
    }
    
    public SqmOrderByClause addSortSpecification(final SqmExpression<?> expression) {
        this.addSortSpecification(new SqmSortSpecification(expression));
        return this;
    }
    
    public List<SqmSortSpecification> getSortSpecifications() {
        return (this.sortSpecifications == null) ? Collections.emptyList() : Collections.unmodifiableList((List<? extends SqmSortSpecification>)this.sortSpecifications);
    }
    
    public void setSortSpecifications(final List<SqmSortSpecification> sortSpecifications) {
        (this.sortSpecifications = new ArrayList<SqmSortSpecification>()).addAll(sortSpecifications);
        this.hasPositionalSortItem = false;
        for (int i = 0; i < sortSpecifications.size(); ++i) {
            final SqmSortSpecification sortSpecification = sortSpecifications.get(i);
            if (sortSpecification.getExpression() instanceof SqmAliasedNodeRef) {
                this.hasPositionalSortItem = true;
            }
        }
    }
}
