// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Predicate;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.EntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.cte.SqmCteStatement;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmParameter;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmQuerySource;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmWhereClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCriteriaBase;

public abstract class AbstractSqmRestrictedDmlStatement<T> extends AbstractSqmDmlStatement<T> implements JpaCriteriaBase
{
    private SqmWhereClause whereClause;
    
    public AbstractSqmRestrictedDmlStatement(final SqmQuerySource querySource, final NodeBuilder nodeBuilder) {
        super(querySource, nodeBuilder);
    }
    
    public AbstractSqmRestrictedDmlStatement(final SqmRoot<T> target, final SqmQuerySource querySource, final NodeBuilder nodeBuilder) {
        super(target, querySource, nodeBuilder);
    }
    
    protected AbstractSqmRestrictedDmlStatement(final NodeBuilder builder, final SqmQuerySource querySource, final Set<SqmParameter<?>> parameters, final Map<String, SqmCteStatement<?>> cteStatements, final SqmRoot<T> target) {
        super(builder, querySource, parameters, cteStatements, target);
    }
    
    protected SqmWhereClause copyWhereClause(final SqmCopyContext context) {
        if (this.getWhereClause() == null) {
            return null;
        }
        final SqmWhereClause whereClause = new SqmWhereClause(this.nodeBuilder());
        final SqmPredicate predicate = this.getWhereClause().getPredicate();
        whereClause.setPredicate((predicate == null) ? null : predicate.copy(context));
        return whereClause;
    }
    
    public SqmRoot<T> from(final Class<T> entityClass) {
        return this.from(this.nodeBuilder().getDomainModel().entity(entityClass));
    }
    
    public SqmRoot<T> from(final EntityType<T> entity) {
        final EntityDomainType<T> entityDomainType = (EntityDomainType)entity;
        final SqmRoot<T> root = this.getTarget();
        if (root.getModel() != entity) {
            throw new IllegalArgumentException(String.format("Expecting DML target entity type [%s] but got [%s]", root.getModel().getHibernateEntityName(), entityDomainType.getName()));
        }
        return root;
    }
    
    public SqmRoot<T> getRoot() {
        return this.getTarget();
    }
    
    public SqmWhereClause getWhereClause() {
        return this.whereClause;
    }
    
    public void applyPredicate(final SqmPredicate predicate) {
        if (predicate == null) {
            return;
        }
        this.initAndGetWhereClause().applyPredicate(predicate);
    }
    
    public void setWhereClause(final SqmWhereClause whereClause) {
        this.whereClause = whereClause;
    }
    
    @Override
    public JpaPredicate getRestriction() {
        return (this.whereClause == null) ? null : this.whereClause.getPredicate();
    }
    
    protected void setWhere(final Expression<Boolean> restriction) {
        this.initAndGetWhereClause().setPredicate((SqmPredicate)restriction);
    }
    
    protected SqmWhereClause initAndGetWhereClause() {
        if (this.whereClause == null) {
            this.whereClause = new SqmWhereClause(this.nodeBuilder());
        }
        return this.whereClause;
    }
    
    protected void setWhere(final Predicate... restrictions) {
        final SqmWhereClause whereClause = this.initAndGetWhereClause();
        whereClause.setPredicate(null);
        for (final Predicate restriction : restrictions) {
            whereClause.applyPredicate((SqmPredicate)restriction);
        }
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        if (this.whereClause != null && this.whereClause.getPredicate() != null) {
            sb.append(" where ");
            this.whereClause.getPredicate().appendHqlString(sb);
        }
    }
}
