// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.delete;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Root;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaDelete;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.EntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFromClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Predicate;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.cte.SqmCteStatement;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmParameter;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmQuerySource;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCriteriaDelete;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmDeleteOrUpdateStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.AbstractSqmRestrictedDmlStatement;

public class SqmDeleteStatement<T> extends AbstractSqmRestrictedDmlStatement<T> implements SqmDeleteOrUpdateStatement<T>, JpaCriteriaDelete<T>
{
    public SqmDeleteStatement(final NodeBuilder nodeBuilder) {
        super(SqmQuerySource.HQL, nodeBuilder);
    }
    
    @Deprecated(forRemoval = true)
    public SqmDeleteStatement(final SqmRoot<T> target, final SqmQuerySource querySource, final NodeBuilder nodeBuilder) {
        super(target, querySource, nodeBuilder);
    }
    
    @Deprecated(forRemoval = true)
    public SqmDeleteStatement(final Class<T> targetEntity, final SqmQuerySource querySource, final NodeBuilder nodeBuilder) {
        super(new SqmRoot(nodeBuilder.getDomainModel().entity(targetEntity), null, false, nodeBuilder), querySource, nodeBuilder);
    }
    
    public SqmDeleteStatement(final Class<T> targetEntity, final NodeBuilder nodeBuilder) {
        super(new SqmRoot(nodeBuilder.getDomainModel().entity(targetEntity), null, !nodeBuilder.isJpaQueryComplianceEnabled(), nodeBuilder), SqmQuerySource.CRITERIA, nodeBuilder);
    }
    
    public SqmDeleteStatement(final NodeBuilder builder, final SqmQuerySource querySource, final Set<SqmParameter<?>> parameters, final Map<String, SqmCteStatement<?>> cteStatements, final SqmRoot<T> target) {
        super(builder, querySource, parameters, cteStatements, target);
    }
    
    @Override
    public SqmDeleteStatement<T> copy(final SqmCopyContext context) {
        final SqmDeleteStatement<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmDeleteStatement<T> statement = context.registerCopy(this, new SqmDeleteStatement(this.nodeBuilder(), (context.getQuerySource() == null) ? this.getQuerySource() : context.getQuerySource(), this.copyParameters(context), this.copyCteStatements(context), (SqmRoot<Object>)this.getTarget().copy(context)));
        statement.setWhereClause(this.copyWhereClause(context));
        return statement;
    }
    
    @Override
    public void validate(final String hql) {
    }
    
    @Override
    public SqmDeleteStatement<T> where(final Expression<Boolean> restriction) {
        this.setWhere(restriction);
        return this;
    }
    
    @Override
    public SqmDeleteStatement<T> where(final Predicate... restrictions) {
        this.setWhere(restrictions);
        return this;
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitDeleteStatement(this);
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        this.appendHqlCteString(sb);
        sb.append("delete from ");
        final SqmRoot<T> root = this.getTarget();
        sb.append(root.getEntityName());
        sb.append(' ').append(root.resolveAlias());
        SqmFromClause.appendJoins(root, sb);
        SqmFromClause.appendTreatJoins(root, sb);
        super.appendHqlString(sb);
    }
}
