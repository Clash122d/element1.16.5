// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Subquery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaSubQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSubQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectQuery;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi.SqmCreationHelper;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.AbstractQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCteCriteria;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.cte.SqmCteContainer;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmParameter;
import java.util.Set;
import java.util.LinkedHashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmQuerySource;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.cte.SqmCteStatement;
import java.util.Map;

public abstract class AbstractSqmDmlStatement<E> extends AbstractSqmStatement<E> implements SqmDmlStatement<E>
{
    private final Map<String, SqmCteStatement<?>> cteStatements;
    private SqmRoot<E> target;
    
    public AbstractSqmDmlStatement(final SqmQuerySource querySource, final NodeBuilder nodeBuilder) {
        super(querySource, nodeBuilder);
        this.cteStatements = new LinkedHashMap<String, SqmCteStatement<?>>();
    }
    
    public AbstractSqmDmlStatement(final SqmRoot<E> target, final SqmQuerySource querySource, final NodeBuilder nodeBuilder) {
        this(querySource, nodeBuilder);
        this.target = target;
    }
    
    public AbstractSqmDmlStatement(final NodeBuilder builder, final SqmQuerySource querySource, final Set<SqmParameter<?>> parameters, final Map<String, SqmCteStatement<?>> cteStatements, final SqmRoot<E> target) {
        super(builder, querySource, parameters);
        this.cteStatements = cteStatements;
        this.target = target;
    }
    
    protected Map<String, SqmCteStatement<?>> copyCteStatements(final SqmCopyContext context) {
        final Map<String, SqmCteStatement<?>> cteStatements = new LinkedHashMap<String, SqmCteStatement<?>>(this.cteStatements.size());
        for (final Map.Entry<String, SqmCteStatement<?>> entry : this.cteStatements.entrySet()) {
            cteStatements.put(entry.getKey(), entry.getValue().copy(context));
        }
        return cteStatements;
    }
    
    protected void putAllCtes(final SqmCteContainer cteContainer) {
        for (final SqmCteStatement<?> cteStatement : cteContainer.getCteStatements()) {
            if (this.cteStatements.putIfAbsent(cteStatement.getName(), cteStatement) != null) {
                throw new IllegalArgumentException("A CTE with the label " + cteStatement.getCteTable().getCteName() + " already exists");
            }
        }
    }
    
    public abstract void validate(final String p0);
    
    @Override
    public Collection<SqmCteStatement<?>> getCteStatements() {
        return this.cteStatements.values();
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
    public SqmRoot<E> getTarget() {
        return this.target;
    }
    
    @Override
    public void setTarget(final JpaRoot<E> root) {
        this.target = (SqmRoot)root;
    }
    
    @Override
    public <U> SqmSubQuery<U> subquery(final Class<U> type) {
        return new SqmSubQuery<U>(this, type, this.nodeBuilder());
    }
    
    protected void appendHqlCteString(final StringBuilder sb) {
        if (!this.cteStatements.isEmpty()) {
            sb.append("with ");
            for (final SqmCteStatement<?> value : this.cteStatements.values()) {
                value.appendHqlString(sb);
                sb.append(", ");
            }
            sb.setLength();
        }
    }
}
