// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCriteriaInsert;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaConflictClause;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaValues;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Path;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import java.util.Iterator;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.cte.SqmCteStatement;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmParameter;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmQuerySource;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmRoot;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCriteriaInsertValues;

public class SqmInsertValuesStatement<T> extends AbstractSqmInsertStatement<T> implements JpaCriteriaInsertValues<T>
{
    private List<SqmValues> valuesList;
    
    public SqmInsertValuesStatement(final SqmRoot<T> targetRoot, final NodeBuilder nodeBuilder) {
        super(targetRoot, SqmQuerySource.HQL, nodeBuilder);
    }
    
    public SqmInsertValuesStatement(final Class<T> targetEntity, final NodeBuilder nodeBuilder) {
        super(new SqmRoot(nodeBuilder.getDomainModel().entity(targetEntity), null, false, nodeBuilder), SqmQuerySource.CRITERIA, nodeBuilder);
    }
    
    private SqmInsertValuesStatement(final NodeBuilder builder, final SqmQuerySource querySource, final Set<SqmParameter<?>> parameters, final Map<String, SqmCteStatement<?>> cteStatements, final SqmRoot<T> target, final List<SqmPath<?>> insertionTargetPaths, final SqmConflictClause<T> conflictClause, final List<SqmValues> valuesList) {
        super(builder, querySource, parameters, cteStatements, target, insertionTargetPaths, conflictClause);
        this.valuesList = valuesList;
    }
    
    @Override
    public SqmInsertValuesStatement<T> copy(final SqmCopyContext context) {
        final SqmInsertValuesStatement<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        List<SqmValues> valuesList;
        if (this.valuesList == null) {
            valuesList = null;
        }
        else {
            valuesList = new ArrayList<SqmValues>(this.valuesList.size());
            for (final SqmValues sqmValues : this.valuesList) {
                valuesList.add(sqmValues.copy(context));
            }
        }
        return context.registerCopy(this, new SqmInsertValuesStatement(this.nodeBuilder(), (context.getQuerySource() == null) ? this.getQuerySource() : context.getQuerySource(), this.copyParameters(context), this.copyCteStatements(context), (SqmRoot<Object>)this.getTarget().copy(context), this.copyInsertionTargetPaths(context), (SqmConflictClause<Object>)((this.getConflictClause() == null) ? null : this.getConflictClause().copy(context)), valuesList));
    }
    
    public SqmInsertValuesStatement<T> copyWithoutValues(final SqmCopyContext context) {
        return context.registerCopy(this, new SqmInsertValuesStatement(this.nodeBuilder(), (context.getQuerySource() == null) ? this.getQuerySource() : context.getQuerySource(), this.copyParameters(context), this.copyCteStatements(context), (SqmRoot<Object>)this.getTarget().copy(context), this.copyInsertionTargetPaths(context), (SqmConflictClause<Object>)((this.getConflictClause() == null) ? null : this.getConflictClause().copy(context)), null));
    }
    
    @Override
    public void validate(final String hql) {
        final List<SqmPath<?>> insertionTargetPaths = this.getInsertionTargetPaths();
        for (final SqmValues sqmValues : this.getValuesList()) {
            this.verifyInsertTypesMatch(insertionTargetPaths, sqmValues.getExpressions());
        }
    }
    
    public List<SqmValues> getValuesList() {
        return (this.valuesList == null) ? Collections.emptyList() : Collections.unmodifiableList((List<? extends SqmValues>)this.valuesList);
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitInsertValuesStatement(this);
    }
    
    @Override
    public JpaPredicate getRestriction() {
        return null;
    }
    
    @Override
    public SqmInsertValuesStatement<T> setInsertionTargetPaths(final Path<?>... insertionTargetPaths) {
        super.setInsertionTargetPaths(insertionTargetPaths);
        return this;
    }
    
    @Override
    public SqmInsertValuesStatement<T> setInsertionTargetPaths(final List<? extends Path<?>> insertionTargetPaths) {
        super.setInsertionTargetPaths(insertionTargetPaths);
        return this;
    }
    
    @Override
    public SqmInsertValuesStatement<T> values(final JpaValues... values) {
        return this.values(Arrays.asList((JpaValues[])values));
    }
    
    @Override
    public SqmInsertValuesStatement<T> values(final List<? extends JpaValues> values) {
        this.valuesList = (List<SqmValues>)values;
        return this;
    }
    
    @Override
    public SqmInsertValuesStatement<T> onConflict(final JpaConflictClause<T> conflictClause) {
        super.onConflict(conflictClause);
        return this;
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        assert this.valuesList != null;
        super.appendHqlString(sb);
        sb.append(" values (");
        appendValues(this.valuesList.get(0), sb);
        for (int i = 1; i < this.valuesList.size(); ++i) {
            sb.append(", ");
            appendValues(this.valuesList.get(i), sb);
        }
        sb.append(')');
        final SqmConflictClause conflictClause = this.getConflictClause();
        if (conflictClause != null) {
            conflictClause.appendHqlString(sb);
        }
    }
    
    private static void appendValues(final SqmValues sqmValues, final StringBuilder sb) {
        final List<SqmExpression<?>> expressions = sqmValues.getExpressions();
        sb.append('(');
        expressions.get(0).appendHqlString(sb);
        for (int i = 1; i < expressions.size(); ++i) {
            sb.append(", ");
            expressions.get(i).appendHqlString(sb);
        }
        sb.append(')');
    }
}
