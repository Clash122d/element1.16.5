// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCriteriaInsert;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaConflictClause;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Path;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.cte.SqmCteContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectStatement;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Tuple;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.cte.SqmCteStatement;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmParameter;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmQuerySpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmQuerySource;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmQueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCriteriaInsertSelect;

@Incubating
public class SqmInsertSelectStatement<T> extends AbstractSqmInsertStatement<T> implements JpaCriteriaInsertSelect<T>
{
    private SqmQueryPart<?> selectQueryPart;
    
    public SqmInsertSelectStatement(final SqmRoot<T> targetRoot, final NodeBuilder nodeBuilder) {
        super(targetRoot, SqmQuerySource.HQL, nodeBuilder);
        this.selectQueryPart = new SqmQuerySpec<Object>(nodeBuilder);
    }
    
    public SqmInsertSelectStatement(final Class<T> targetEntity, final NodeBuilder nodeBuilder) {
        super(new SqmRoot(nodeBuilder.getDomainModel().entity(targetEntity), null, false, nodeBuilder), SqmQuerySource.CRITERIA, nodeBuilder);
        this.selectQueryPart = new SqmQuerySpec<Object>(nodeBuilder);
    }
    
    private SqmInsertSelectStatement(final NodeBuilder builder, final SqmQuerySource querySource, final Set<SqmParameter<?>> parameters, final Map<String, SqmCteStatement<?>> cteStatements, final SqmRoot<T> target, final List<SqmPath<?>> insertionTargetPaths, final SqmConflictClause<T> conflictClause, final SqmQueryPart<?> selectQueryPart) {
        super(builder, querySource, parameters, cteStatements, target, insertionTargetPaths, conflictClause);
        this.selectQueryPart = selectQueryPart;
    }
    
    @Override
    public SqmInsertSelectStatement<T> copy(final SqmCopyContext context) {
        final SqmInsertSelectStatement<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        return context.registerCopy(this, new SqmInsertSelectStatement(this.nodeBuilder(), (context.getQuerySource() == null) ? this.getQuerySource() : context.getQuerySource(), this.copyParameters(context), this.copyCteStatements(context), (SqmRoot<Object>)this.getTarget().copy(context), this.copyInsertionTargetPaths(context), (SqmConflictClause<Object>)((this.getConflictClause() == null) ? null : this.getConflictClause().copy(context)), this.selectQueryPart.copy(context)));
    }
    
    @Override
    public void validate(final String hql) {
        final List<SqmPath<?>> insertionTargetPaths = this.getInsertionTargetPaths();
        final List<SqmSelectableNode<?>> selections = this.getSelectQueryPart().getFirstQuerySpec().getSelectClause().getSelectionItems();
        this.verifyInsertTypesMatch(insertionTargetPaths, selections);
        this.getSelectQueryPart().validateQueryStructureAndFetchOwners();
    }
    
    @Override
    public SqmInsertSelectStatement<T> select(final CriteriaQuery<Tuple> criteriaQuery) {
        final SqmSelectStatement<Tuple> selectStatement = (SqmSelectStatement)criteriaQuery;
        this.putAllCtes(selectStatement);
        this.setSelectQueryPart(selectStatement.getQueryPart());
        return this;
    }
    
    public SqmQueryPart<?> getSelectQueryPart() {
        return this.selectQueryPart;
    }
    
    public void setSelectQueryPart(final SqmQueryPart<?> selectQueryPart) {
        this.selectQueryPart = selectQueryPart;
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitInsertSelectStatement(this);
    }
    
    @Override
    public JpaPredicate getRestriction() {
        return null;
    }
    
    @Override
    public SqmInsertSelectStatement<T> setInsertionTargetPaths(final Path<?>... insertionTargetPaths) {
        super.setInsertionTargetPaths(insertionTargetPaths);
        return this;
    }
    
    @Override
    public SqmInsertSelectStatement<T> setInsertionTargetPaths(final List<? extends Path<?>> insertionTargetPaths) {
        super.setInsertionTargetPaths(insertionTargetPaths);
        return this;
    }
    
    @Override
    public SqmInsertSelectStatement<T> onConflict(final JpaConflictClause<T> conflictClause) {
        super.onConflict(conflictClause);
        return this;
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        super.appendHqlString(sb);
        sb.append(' ');
        this.selectQueryPart.appendHqlString(sb);
        final SqmConflictClause conflictClause = this.getConflictClause();
        if (conflictClause != null) {
            conflictClause.appendHqlString(sb);
        }
    }
}
