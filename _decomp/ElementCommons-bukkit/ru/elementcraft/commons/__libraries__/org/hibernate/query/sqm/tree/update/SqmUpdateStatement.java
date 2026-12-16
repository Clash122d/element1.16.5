// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.update;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Root;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaUpdate;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.EntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFromClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SemanticException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPolymorphicRootDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaRoot;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Path;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.SingularAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.TypecheckUtil;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ImmutableEntityUpdateQueryHandlingMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.cte.SqmCteStatement;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmParameter;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.SqmCriteriaNodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmQuerySource;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCriteriaUpdate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmDeleteOrUpdateStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.AbstractSqmRestrictedDmlStatement;

public class SqmUpdateStatement<T> extends AbstractSqmRestrictedDmlStatement<T> implements SqmDeleteOrUpdateStatement<T>, JpaCriteriaUpdate<T>
{
    private static final CoreMessageLogger LOG;
    private boolean versioned;
    private SqmSetClause setClause;
    
    public SqmUpdateStatement(final NodeBuilder nodeBuilder) {
        super(SqmQuerySource.HQL, nodeBuilder);
    }
    
    @Deprecated(forRemoval = true)
    public SqmUpdateStatement(final SqmRoot<T> target, final NodeBuilder nodeBuilder) {
        super(target, SqmQuerySource.HQL, nodeBuilder);
    }
    
    @Deprecated(forRemoval = true)
    public SqmUpdateStatement(final SqmRoot<T> target, final SqmQuerySource querySource, final NodeBuilder nodeBuilder) {
        super(target, querySource, nodeBuilder);
    }
    
    public SqmUpdateStatement(final Class<T> targetEntity, final SqmCriteriaNodeBuilder nodeBuilder) {
        super(new SqmRoot(nodeBuilder.getDomainModel().entity(targetEntity), null, !nodeBuilder.isJpaQueryComplianceEnabled(), nodeBuilder), SqmQuerySource.CRITERIA, nodeBuilder);
    }
    
    public SqmUpdateStatement(final NodeBuilder builder, final SqmQuerySource querySource, final Set<SqmParameter<?>> parameters, final Map<String, SqmCteStatement<?>> cteStatements, final SqmRoot<T> target) {
        super(builder, querySource, parameters, cteStatements, target);
    }
    
    @Override
    public SqmUpdateStatement<T> copy(final SqmCopyContext context) {
        final SqmUpdateStatement<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmUpdateStatement<T> statement = context.registerCopy(this, new SqmUpdateStatement(this.nodeBuilder(), (context.getQuerySource() == null) ? this.getQuerySource() : context.getQuerySource(), this.copyParameters(context), this.copyCteStatements(context), (SqmRoot<Object>)this.getTarget().copy(context)));
        statement.setWhereClause(this.copyWhereClause(context));
        statement.versioned = this.versioned;
        if (this.setClause != null) {
            statement.setClause = this.setClause.copy(context);
        }
        return statement;
    }
    
    @Override
    public void validate(final String hql) {
        this.verifyImmutableEntityUpdate(hql);
        if (this.getSetClause() == null || this.getSetClause().getAssignments().isEmpty()) {
            throw new IllegalArgumentException("No assignments specified as part of UPDATE criteria");
        }
        this.verifyUpdateTypesMatch();
    }
    
    private void verifyImmutableEntityUpdate(final String hql) {
        final SessionFactoryImplementor factory = this.nodeBuilder().getSessionFactory();
        final EntityPersister persister = factory.getMappingMetamodel().getEntityDescriptor(this.getTarget().getEntityName());
        if (!persister.isMutable()) {
            final ImmutableEntityUpdateQueryHandlingMode mode = factory.getSessionFactoryOptions().getImmutableEntityUpdateQueryHandlingMode();
            final String querySpaces = Arrays.toString(persister.getQuerySpaces());
            switch (mode) {
                case WARNING: {
                    SqmUpdateStatement.LOG.immutableEntityUpdateQuery(hql, querySpaces);
                    break;
                }
                case EXCEPTION: {
                    throw new HibernateException("The query attempts to update an immutable entity: " + querySpaces);
                }
                default: {
                    throw new UnsupportedOperationException("The " + mode + " is not supported");
                }
            }
        }
    }
    
    private void verifyUpdateTypesMatch() {
        final SessionFactoryImplementor factory = this.nodeBuilder().getSessionFactory();
        final List<SqmAssignment<?>> assignments = this.getSetClause().getAssignments();
        for (int i = 0; i < assignments.size(); ++i) {
            final SqmAssignment<?> assignment = assignments.get(i);
            final SqmPath<?> targetPath = assignment.getTargetPath();
            final SqmExpression<?> expression = assignment.getValue();
            TypecheckUtil.assertAssignable(null, targetPath, expression, factory);
        }
    }
    
    public SqmSetClause getSetClause() {
        return this.setClause;
    }
    
    public void setSetClause(final SqmSetClause setClause) {
        this.setClause = setClause;
    }
    
    @Override
    public <Y, X extends Y> SqmUpdateStatement<T> set(final SingularAttribute<? super T, Y> attribute, final X value) {
        this.applyAssignment((SqmPath<Object>)this.getTarget().get((SingularAttribute<? super Object, Y>)attribute), (SqmExpression)this.nodeBuilder().value(value));
        return this;
    }
    
    @Override
    public <Y> SqmUpdateStatement<T> set(final SingularAttribute<? super T, Y> attribute, final Expression<? extends Y> value) {
        this.applyAssignment((SqmPath<Object>)this.getTarget().get((SingularAttribute<? super Object, Y>)attribute), (SqmExpression)value);
        return this;
    }
    
    @Override
    public <Y, X extends Y> SqmUpdateStatement<T> set(final Path<Y> attribute, final X value) {
        final SqmCriteriaNodeBuilder nodeBuilder = (SqmCriteriaNodeBuilder)this.nodeBuilder();
        final SqmPath<Y> sqmAttribute = (SqmPath)attribute;
        this.applyAssignment(sqmAttribute, (SqmExpression<? extends Y>)nodeBuilder.value((Y)value, (SqmExpression<? extends Y>)sqmAttribute));
        return this;
    }
    
    @Override
    public <Y> SqmUpdateStatement<T> set(final Path<Y> attribute, final Expression<? extends Y> value) {
        this.applyAssignment((SqmPath<Object>)(SqmPath)attribute, (SqmExpression)value);
        return this;
    }
    
    @Override
    public SqmUpdateStatement<T> set(final String attributeName, final Object value) {
        final SqmPath sqmPath = this.getTarget().get(attributeName);
        SqmExpression expression;
        if (value instanceof SqmExpression) {
            expression = (SqmExpression)value;
        }
        else {
            final SqmCriteriaNodeBuilder nodeBuilder = (SqmCriteriaNodeBuilder)this.nodeBuilder();
            expression = nodeBuilder.value(value, sqmPath);
        }
        this.applyAssignment((SqmPath<Object>)sqmPath, expression);
        return this;
    }
    
    @Override
    public boolean isVersioned() {
        return this.versioned;
    }
    
    @Override
    public SqmUpdateStatement<T> versioned() {
        this.versioned = true;
        return this;
    }
    
    @Override
    public SqmUpdateStatement<T> versioned(final boolean versioned) {
        this.versioned = versioned;
        return this;
    }
    
    @Override
    public void setTarget(final JpaRoot<T> root) {
        if (root.getModel() instanceof SqmPolymorphicRootDescriptor) {
            throw new SemanticException(String.format("Target type '%s' is not an entity", root.getModel().getHibernateEntityName()));
        }
        super.setTarget(root);
    }
    
    @Override
    public SqmUpdateStatement<T> where(final Expression<Boolean> restriction) {
        this.setWhere(restriction);
        return this;
    }
    
    @Override
    public SqmUpdateStatement<T> where(final Predicate... restrictions) {
        this.setWhere(restrictions);
        return this;
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitUpdateStatement(this);
    }
    
    public <Y> void applyAssignment(final SqmPath<Y> targetPath, final SqmExpression<? extends Y> value) {
        this.applyAssignment(new SqmAssignment<Object>((SqmPath<Object>)targetPath, value));
    }
    
    public <Y> void applyAssignment(final SqmAssignment<Y> assignment) {
        if (this.setClause == null) {
            this.setClause = new SqmSetClause();
        }
        this.setClause.addAssignment(assignment);
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        this.appendHqlCteString(sb);
        sb.append("update ");
        if (this.versioned) {
            sb.append("versioned ");
        }
        final SqmRoot<T> root = this.getTarget();
        sb.append(root.getEntityName());
        sb.append(' ').append(root.resolveAlias());
        SqmFromClause.appendJoins(root, sb);
        SqmFromClause.appendTreatJoins(root, sb);
        this.setClause.appendHqlString(sb);
        super.appendHqlString(sb);
    }
    
    static {
        LOG = CoreLogging.messageLogger(SqmUpdateStatement.class);
    }
}
