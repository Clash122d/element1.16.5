// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaOrder;
import java.util.Collections;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.FetchClauseType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaQueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmVisitableNode;

public abstract class SqmQueryPart<T> implements SqmVisitableNode, JpaQueryPart<T>
{
    private final NodeBuilder nodeBuilder;
    private SqmOrderByClause orderByClause;
    private SqmExpression<? extends Number> offsetExpression;
    private SqmExpression<? extends Number> fetchExpression;
    private FetchClauseType fetchClauseType;
    
    public SqmQueryPart(final NodeBuilder nodeBuilder) {
        this.fetchClauseType = FetchClauseType.ROWS_ONLY;
        this.nodeBuilder = nodeBuilder;
    }
    
    public SqmQueryPart(final SqmQueryPart<T> original, final SqmCopyContext context) {
        this.fetchClauseType = FetchClauseType.ROWS_ONLY;
        this.nodeBuilder = original.nodeBuilder;
        if (original.orderByClause != null) {
            this.orderByClause = original.orderByClause.copy(context);
        }
        if (original.offsetExpression != null) {
            this.offsetExpression = original.offsetExpression.copy(context);
        }
        if (original.fetchExpression != null) {
            this.fetchExpression = original.fetchExpression.copy(context);
        }
        this.fetchClauseType = original.fetchClauseType;
    }
    
    protected void copyTo(final SqmQueryPart<T> target, final SqmCopyContext context) {
        if (this.orderByClause != null) {
            target.orderByClause = this.orderByClause.copy(context);
        }
        if (this.offsetExpression != null) {
            target.offsetExpression = this.offsetExpression.copy(context);
        }
        if (this.fetchExpression != null) {
            target.fetchExpression = this.fetchExpression.copy(context);
        }
        target.fetchClauseType = this.fetchClauseType;
    }
    
    @Override
    public abstract SqmQueryPart<T> copy(final SqmCopyContext p0);
    
    public abstract SqmQuerySpec<T> getFirstQuerySpec();
    
    public abstract SqmQuerySpec<T> getLastQuerySpec();
    
    public abstract boolean isSimpleQueryPart();
    
    @Override
    public NodeBuilder nodeBuilder() {
        return this.nodeBuilder;
    }
    
    public SqmOrderByClause getOrderByClause() {
        return this.orderByClause;
    }
    
    public void setOrderByClause(final SqmOrderByClause orderByClause) {
        this.orderByClause = orderByClause;
    }
    
    public SqmExpression<? extends Number> getFetchExpression() {
        return this.fetchExpression;
    }
    
    public SqmExpression<? extends Number> getOffsetExpression() {
        return this.offsetExpression;
    }
    
    public void setOffsetExpression(final SqmExpression<? extends Number> offsetExpression) {
        if (offsetExpression != null) {
            offsetExpression.applyInferableType(this.nodeBuilder.getIntegerType());
        }
        this.offsetExpression = offsetExpression;
    }
    
    public void setFetchExpression(final SqmExpression<? extends Number> fetchExpression) {
        this.setFetchExpression(fetchExpression, FetchClauseType.ROWS_ONLY);
    }
    
    public void setFetchExpression(final SqmExpression<? extends Number> fetchExpression, final FetchClauseType fetchClauseType) {
        if (fetchExpression == null) {
            this.fetchExpression = null;
            this.fetchClauseType = null;
        }
        else {
            if (fetchClauseType == null) {
                throw new IllegalArgumentException("Fetch clause may not be null");
            }
            fetchExpression.applyInferableType(this.nodeBuilder.getIntegerType());
            this.fetchExpression = fetchExpression;
            this.fetchClauseType = fetchClauseType;
        }
    }
    
    @Override
    public FetchClauseType getFetchClauseType() {
        return this.fetchClauseType;
    }
    
    @Override
    public List<SqmSortSpecification> getSortSpecifications() {
        return (this.getOrderByClause() == null) ? Collections.emptyList() : this.getOrderByClause().getSortSpecifications();
    }
    
    @Override
    public SqmQueryPart<T> setSortSpecifications(final List<? extends JpaOrder> sortSpecifications) {
        if (this.getOrderByClause() == null) {
            this.setOrderByClause(new SqmOrderByClause());
        }
        this.getOrderByClause().setSortSpecifications((List<SqmSortSpecification>)sortSpecifications);
        return this;
    }
    
    @Override
    public JpaExpression<? extends Number> getOffset() {
        return this.getOffsetExpression();
    }
    
    @Override
    public SqmQueryPart<T> setOffset(final JpaExpression<? extends Number> offset) {
        this.setOffsetExpression((SqmExpression)offset);
        return this;
    }
    
    @Override
    public JpaExpression<? extends Number> getFetch() {
        return this.getFetchExpression();
    }
    
    @Override
    public SqmQueryPart<T> setFetch(final JpaExpression<? extends Number> fetch) {
        this.setFetchExpression((SqmExpression)fetch);
        return this;
    }
    
    @Override
    public JpaQueryPart<T> setFetch(final JpaExpression<? extends Number> fetch, final FetchClauseType fetchClauseType) {
        this.setFetchExpression((SqmExpression)fetch, fetchClauseType);
        return this;
    }
    
    public abstract void validateQueryStructureAndFetchOwners();
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        if (this.orderByClause == null || this.orderByClause.getSortSpecifications().isEmpty()) {
            return;
        }
        sb.append(" order by ");
        final List<SqmSortSpecification> sortSpecifications = this.orderByClause.getSortSpecifications();
        sortSpecifications.get(0).appendHqlString(sb);
        for (int i = 1; i < sortSpecifications.size(); ++i) {
            sb.append(", ");
            sortSpecifications.get(i).appendHqlString(sb);
        }
        if (this.offsetExpression != null) {
            sb.append(" offset ");
            this.offsetExpression.appendHqlString(sb);
            sb.append(" rows ");
        }
        if (this.fetchExpression != null) {
            sb.append(" fetch first ");
            this.fetchExpression.appendHqlString(sb);
            switch (this.fetchClauseType) {
                case ROWS_ONLY: {
                    sb.append(" rows only");
                    break;
                }
                case ROWS_WITH_TIES: {
                    sb.append(" rows with ties");
                    break;
                }
                case PERCENT_ONLY: {
                    sb.append(" percent rows only");
                    break;
                }
                case PERCENT_WITH_TIES: {
                    sb.append(" percent rows with ties");
                    break;
                }
            }
        }
    }
}
