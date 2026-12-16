// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaQueryStructure;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaQueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaDerivedRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaSelectCriteria;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Tuple;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Selection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaExpression;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Predicate;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.EntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmCteRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmDerivedRoot;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Subquery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmRoot;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Root;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.cte.SqmCteContainer;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi.SqmCreationHelper;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.AbstractQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCteCriteria;
import java.util.Collection;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import java.util.LinkedHashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.cte.SqmCteStatement;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.AbstractSqmNode;

public abstract class AbstractSqmSelectQuery<T> extends AbstractSqmNode implements SqmSelectQuery<T>
{
    private final Map<String, SqmCteStatement<?>> cteStatements;
    private SqmQueryPart<T> sqmQueryPart;
    private final Class<T> resultType;
    
    public AbstractSqmSelectQuery(final Class<T> resultType, final NodeBuilder builder) {
        this((SqmQueryPart)new SqmQuerySpec(builder), resultType, builder);
    }
    
    public AbstractSqmSelectQuery(final SqmQueryPart<T> queryPart, final Class<T> resultType, final NodeBuilder builder) {
        super(builder);
        this.cteStatements = new LinkedHashMap<String, SqmCteStatement<?>>();
        this.resultType = resultType;
        this.sqmQueryPart = queryPart;
    }
    
    protected AbstractSqmSelectQuery(final NodeBuilder builder, final Map<String, SqmCteStatement<?>> cteStatements, final Class<T> resultType) {
        super(builder);
        this.cteStatements = cteStatements;
        this.resultType = resultType;
    }
    
    public AbstractSqmSelectQuery(final SqmQueryPart<T> queryPart, final Map<String, SqmCteStatement<?>> cteStatements, final Class<T> resultType, final NodeBuilder builder) {
        super(builder);
        this.cteStatements = cteStatements;
        this.resultType = resultType;
        this.sqmQueryPart = queryPart;
    }
    
    protected Map<String, SqmCteStatement<?>> copyCteStatements(final SqmCopyContext context) {
        final Map<String, SqmCteStatement<?>> copies = new LinkedHashMap<String, SqmCteStatement<?>>(this.cteStatements.size());
        for (final Map.Entry<String, SqmCteStatement<?>> entry : this.cteStatements.entrySet()) {
            copies.put(entry.getKey(), entry.getValue().copy(context));
        }
        return copies;
    }
    
    @Override
    public Collection<SqmCteStatement<?>> getCteStatements() {
        return this.cteStatements.values();
    }
    
    Map<String, SqmCteStatement<?>> getCteStatementMap() {
        return new LinkedHashMap<String, SqmCteStatement<?>>(this.cteStatements);
    }
    
    @Override
    public SqmCteStatement<?> getCteStatement(final String cteLabel) {
        return this.cteStatements.get(cteLabel);
    }
    
    @Override
    public Collection<? extends JpaCteCriteria<?>> getCteCriterias() {
        return this.cteStatements.values();
    }
    
    @Override
    public <X> JpaCteCriteria<X> getCteCriteria(final String cteName) {
        return (JpaCteCriteria)this.cteStatements.get(cteName);
    }
    
    @Override
    public <X> JpaCteCriteria<X> with(final AbstractQuery<X> criteria) {
        return this.withInternal(SqmCreationHelper.acquireUniqueAlias(), criteria);
    }
    
    @Override
    public <X> JpaCteCriteria<X> withRecursiveUnionAll(final AbstractQuery<X> baseCriteria, final Function<JpaCteCriteria<X>, AbstractQuery<X>> recursiveCriteriaProducer) {
        return this.withInternal(SqmCreationHelper.acquireUniqueAlias(), baseCriteria, false, recursiveCriteriaProducer);
    }
    
    @Override
    public <X> JpaCteCriteria<X> withRecursiveUnionDistinct(final AbstractQuery<X> baseCriteria, final Function<JpaCteCriteria<X>, AbstractQuery<X>> recursiveCriteriaProducer) {
        return this.withInternal(SqmCreationHelper.acquireUniqueAlias(), baseCriteria, true, recursiveCriteriaProducer);
    }
    
    @Override
    public <X> JpaCteCriteria<X> with(final String name, final AbstractQuery<X> criteria) {
        return (JpaCteCriteria<X>)this.withInternal(this.validateCteName(name), (AbstractQuery<Object>)criteria);
    }
    
    @Override
    public <X> JpaCteCriteria<X> withRecursiveUnionAll(final String name, final AbstractQuery<X> baseCriteria, final Function<JpaCteCriteria<X>, AbstractQuery<X>> recursiveCriteriaProducer) {
        return this.withInternal(this.validateCteName(name), baseCriteria, false, recursiveCriteriaProducer);
    }
    
    @Override
    public <X> JpaCteCriteria<X> withRecursiveUnionDistinct(final String name, final AbstractQuery<X> baseCriteria, final Function<JpaCteCriteria<X>, AbstractQuery<X>> recursiveCriteriaProducer) {
        return this.withInternal(this.validateCteName(name), baseCriteria, true, recursiveCriteriaProducer);
    }
    
    private String validateCteName(final String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Illegal empty CTE name");
        }
        if (!Character.isAlphabetic(name.charAt(0))) {
            throw new IllegalArgumentException(String.format("Illegal CTE name [%s]. Names must start with an alphabetic character!", name));
        }
        return name;
    }
    
    private <X> JpaCteCriteria<X> withInternal(final String name, final AbstractQuery<X> criteria) {
        final SqmCteStatement<X> cteStatement = new SqmCteStatement<X>(name, (SqmSelectQuery)criteria, this, this.nodeBuilder());
        if (this.cteStatements.putIfAbsent(name, cteStatement) != null) {
            throw new IllegalArgumentException("A CTE with the label " + cteStatement.getCteTable().getCteName() + " already exists");
        }
        return cteStatement;
    }
    
    private <X> JpaCteCriteria<X> withInternal(final String name, final AbstractQuery<X> baseCriteria, final boolean unionDistinct, final Function<JpaCteCriteria<X>, AbstractQuery<X>> recursiveCriteriaProducer) {
        final SqmCteStatement<X> cteStatement = new SqmCteStatement<X>(name, (SqmSelectQuery)baseCriteria, unionDistinct, recursiveCriteriaProducer, this, this.nodeBuilder());
        if (this.cteStatements.putIfAbsent(name, cteStatement) != null) {
            throw new IllegalArgumentException("A CTE with the label " + cteStatement.getCteTable().getCteName() + " already exists");
        }
        return cteStatement;
    }
    
    @Override
    public Class<T> getResultType() {
        return this.resultType;
    }
    
    @Deprecated(forRemoval = true)
    protected void setResultType(final Class<T> resultType) {
    }
    
    @Override
    public SqmQuerySpec<T> getQuerySpec() {
        return this.sqmQueryPart.getFirstQuerySpec();
    }
    
    @Override
    public SqmQueryPart<T> getQueryPart() {
        return this.sqmQueryPart;
    }
    
    public void setQueryPart(final SqmQueryPart<T> sqmQueryPart) {
        this.sqmQueryPart = sqmQueryPart;
    }
    
    @Override
    public Set<Root<?>> getRoots() {
        return (Set<Root<?>>)this.getQuerySpec().getRoots();
    }
    
    public List<Root<?>> getRootList() {
        return (List<Root<?>>)this.getQuerySpec().getRootList();
    }
    
    @Override
    public <X> SqmRoot<X> from(final Class<X> entityClass) {
        return this.addRoot(new SqmRoot<X>(this.nodeBuilder().getDomainModel().entity(entityClass), null, true, this.nodeBuilder()));
    }
    
    @Override
    public <X> SqmDerivedRoot<X> from(final Subquery<X> subquery) {
        this.validateComplianceFromSubQuery();
        final SqmDerivedRoot<X> root = new SqmDerivedRoot<X>((SqmSubQuery)subquery, null);
        this.addRoot(root);
        return root;
    }
    
    @Override
    public <X> JpaRoot<X> from(final JpaCteCriteria<X> cte) {
        final SqmCteRoot<X> root = new SqmCteRoot<X>((SqmCteStatement)cte, null);
        this.addRoot(root);
        return root;
    }
    
    private <X> SqmRoot<X> addRoot(final SqmRoot<X> root) {
        this.getQuerySpec().addRoot(root);
        return root;
    }
    
    @Override
    public <X> SqmRoot<X> from(final EntityType<X> entityType) {
        return this.addRoot(new SqmRoot<X>((EntityDomainType)entityType, null, true, this.nodeBuilder()));
    }
    
    private void validateComplianceFromSubQuery() {
        if (this.nodeBuilder().isJpaQueryComplianceEnabled()) {
            throw new IllegalStateException("The JPA specification does not support subqueries in the from clause. Please disable the JPA query compliance if you want to use this feature.");
        }
    }
    
    @Override
    public boolean isDistinct() {
        return this.getQuerySpec().isDistinct();
    }
    
    @Override
    public SqmSelectQuery<T> distinct(final boolean distinct) {
        this.getQuerySpec().setDistinct(distinct);
        return this;
    }
    
    @Override
    public JpaSelection<T> getSelection() {
        return this.getQuerySpec().getSelection();
    }
    
    @Override
    public SqmPredicate getRestriction() {
        return this.getQuerySpec().getRestriction();
    }
    
    @Override
    public SqmSelectQuery<T> where(final Expression<Boolean> restriction) {
        this.getQuerySpec().setRestriction(restriction);
        return this;
    }
    
    @Override
    public SqmSelectQuery<T> where(final Predicate... restrictions) {
        this.getQuerySpec().setRestriction(restrictions);
        return this;
    }
    
    @Override
    public List<Expression<?>> getGroupList() {
        return (List<Expression<?>>)this.getQuerySpec().getGroupingExpressions();
    }
    
    @Override
    public SqmSelectQuery<T> groupBy(final Expression<?>... expressions) {
        return this.groupBy(Arrays.asList(expressions));
    }
    
    @Override
    public SqmSelectQuery<T> groupBy(final List<Expression<?>> grouping) {
        this.getQuerySpec().setGroupingExpressions((List<? extends JpaExpression<?>>)grouping);
        return this;
    }
    
    @Override
    public SqmPredicate getGroupRestriction() {
        return this.getQuerySpec().getGroupRestriction();
    }
    
    @Override
    public SqmSelectQuery<T> having(final Expression<Boolean> booleanExpression) {
        this.getQuerySpec().setGroupRestriction(this.nodeBuilder().wrap(booleanExpression));
        return this;
    }
    
    @Override
    public SqmSelectQuery<T> having(final Predicate... predicates) {
        this.getQuerySpec().setGroupRestriction(this.nodeBuilder().wrap((Expression<Boolean>[])predicates));
        return this;
    }
    
    public void appendHqlString(final StringBuilder sb) {
        if (!this.cteStatements.isEmpty()) {
            sb.append("with ");
            for (final SqmCteStatement<?> value : this.cteStatements.values()) {
                value.appendHqlString(sb);
                sb.append(", ");
            }
            sb.setLength();
        }
        this.sqmQueryPart.appendHqlString(sb);
    }
    
    protected Selection<? extends T> getResultSelection(final Selection<?>[] selections) {
        final Class<T> resultType = this.getResultType();
        Selection<? extends T> resultSelection = null;
        if (resultType == null || resultType == Object.class) {
            switch (selections.length) {
                case 0: {
                    throw new IllegalArgumentException("empty selections passed to criteria query typed as Object");
                }
                case 1: {
                    resultSelection = (Selection<? extends T>)selections[0];
                    break;
                }
                default: {
                    resultSelection = (Selection<? extends T>)this.nodeBuilder().array(selections);
                    break;
                }
            }
        }
        else if (Tuple.class.isAssignableFrom(resultType)) {
            resultSelection = (Selection<? extends T>)this.nodeBuilder().tuple(selections);
        }
        else if (resultType.isArray()) {
            resultSelection = (Selection<? extends T>)this.nodeBuilder().array(resultType, selections);
        }
        else {
            resultSelection = (Selection<? extends T>)this.nodeBuilder().construct(resultType, selections);
        }
        return resultSelection;
    }
}
