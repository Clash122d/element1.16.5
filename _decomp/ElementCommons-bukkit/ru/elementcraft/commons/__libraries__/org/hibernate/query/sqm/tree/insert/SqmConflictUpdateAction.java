// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.update.SqmAssignment;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.TypecheckUtil;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Path;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.SingularAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmWhereClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.update.SqmSetClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaConflictUpdateAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;

public class SqmConflictUpdateAction<T> implements SqmNode, JpaConflictUpdateAction<T>
{
    private final SqmInsertStatement<T> insertStatement;
    private final SqmSetClause setClause;
    private SqmWhereClause whereClause;
    
    public SqmConflictUpdateAction(final SqmInsertStatement<T> insertStatement) {
        this.insertStatement = insertStatement;
        this.setClause = new SqmSetClause();
    }
    
    private SqmConflictUpdateAction(final SqmInsertStatement<T> insertStatement, final SqmSetClause setClause, final SqmWhereClause whereClause) {
        this.insertStatement = insertStatement;
        this.setClause = setClause;
        this.whereClause = whereClause;
    }
    
    @Override
    public <Y, X extends Y> SqmConflictUpdateAction<T> set(final SingularAttribute<? super T, Y> attribute, final X value) {
        this.applyAssignment((SqmPath<Object>)this.getTarget().get((SingularAttribute<? super Object, Y>)attribute), (SqmExpression)this.nodeBuilder().value(value));
        return this;
    }
    
    @Override
    public <Y> SqmConflictUpdateAction<T> set(final SingularAttribute<? super T, Y> attribute, final Expression<? extends Y> value) {
        this.applyAssignment((SqmPath<Object>)this.getTarget().get((SingularAttribute<? super Object, Y>)attribute), (SqmExpression)value);
        return this;
    }
    
    @Override
    public <Y, X extends Y> SqmConflictUpdateAction<T> set(final Path<Y> attribute, final X value) {
        this.applyAssignment((SqmPath<Object>)(SqmPath)attribute, (SqmExpression)this.nodeBuilder().value(value));
        return this;
    }
    
    @Override
    public <Y> SqmConflictUpdateAction<T> set(final Path<Y> attribute, final Expression<? extends Y> value) {
        this.applyAssignment((SqmPath<Object>)(SqmPath)attribute, (SqmExpression)value);
        return this;
    }
    
    @Override
    public SqmConflictUpdateAction<T> set(final String attributeName, final Object value) {
        final SqmPath sqmPath = this.getTarget().get(attributeName);
        SqmExpression expression;
        if (value instanceof SqmExpression) {
            expression = (SqmExpression)value;
        }
        else {
            expression = (SqmExpression)this.nodeBuilder().value(value);
        }
        TypecheckUtil.assertAssignable(null, sqmPath, expression, this.nodeBuilder().getSessionFactory());
        this.applyAssignment((SqmPath<Object>)sqmPath, expression);
        return this;
    }
    
    public void addAssignment(final SqmAssignment<?> assignment) {
        this.setClause.addAssignment(assignment);
    }
    
    private <Y> void applyAssignment(final SqmPath<Y> targetPath, final SqmExpression<? extends Y> value) {
        this.setClause.addAssignment(new SqmAssignment<Object>(targetPath, value));
    }
    
    @Override
    public SqmConflictUpdateAction<T> where(final Expression<Boolean> restriction) {
        this.initAndGetWhereClause().setPredicate((SqmPredicate)restriction);
        return this;
    }
    
    @Override
    public SqmConflictUpdateAction<T> where(final Predicate... restrictions) {
        final SqmWhereClause whereClause = this.initAndGetWhereClause();
        whereClause.setPredicate(null);
        for (final Predicate restriction : restrictions) {
            whereClause.applyPredicate((SqmPredicate)restriction);
        }
        return this;
    }
    
    @Override
    public SqmPredicate getRestriction() {
        return (this.whereClause == null) ? null : this.whereClause.getPredicate();
    }
    
    protected SqmWhereClause initAndGetWhereClause() {
        if (this.whereClause == null) {
            this.whereClause = new SqmWhereClause(this.nodeBuilder());
        }
        return this.whereClause;
    }
    
    @Override
    public NodeBuilder nodeBuilder() {
        return this.insertStatement.nodeBuilder();
    }
    
    @Override
    public SqmConflictUpdateAction<T> copy(final SqmCopyContext context) {
        final SqmConflictUpdateAction<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        return context.registerCopy(this, new SqmConflictUpdateAction((SqmInsertStatement<Object>)this.insertStatement.copy(context), this.setClause.copy(context), (this.whereClause == null) ? null : this.whereClause.copy(context)));
    }
    
    public SqmSetClause getSetClause() {
        return this.setClause;
    }
    
    public SqmWhereClause getWhereClause() {
        return this.whereClause;
    }
    
    private SqmRoot<T> getTarget() {
        return this.insertStatement.getTarget();
    }
    
    public void appendHqlString(final StringBuilder sb) {
        sb.append(" do update");
        this.setClause.appendHqlString(sb);
        if (this.whereClause != null && this.whereClause.getPredicate() != null) {
            sb.append(" where ");
            this.whereClause.getPredicate().appendHqlString(sb);
        }
    }
}
