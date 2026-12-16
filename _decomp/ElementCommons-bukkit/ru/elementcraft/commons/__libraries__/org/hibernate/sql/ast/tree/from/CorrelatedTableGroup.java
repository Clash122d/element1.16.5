// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from;

import java.util.Collections;
import java.util.List;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPartContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBase;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QuerySpec;

public class CorrelatedTableGroup extends AbstractTableGroup
{
    private final TableGroup correlatedTableGroup;
    private final QuerySpec querySpec;
    private final Consumer<Predicate> joinPredicateConsumer;
    
    public CorrelatedTableGroup(final TableGroup correlatedTableGroup, final SqlAliasBase sqlAliasBase, final QuerySpec querySpec, final Consumer<Predicate> joinPredicateConsumer, final SessionFactoryImplementor sessionFactory) {
        super(true, correlatedTableGroup.getNavigablePath(), (ModelPartContainer)correlatedTableGroup.getExpressionType(), null, sqlAliasBase, sessionFactory);
        this.correlatedTableGroup = correlatedTableGroup;
        this.querySpec = querySpec;
        this.joinPredicateConsumer = joinPredicateConsumer;
    }
    
    public TableGroup getCorrelatedTableGroup() {
        return this.correlatedTableGroup;
    }
    
    @Override
    public void addTableGroupJoin(final TableGroupJoin join) {
        assert !this.getTableGroupJoins().contains(join);
        assert join.getJoinType() == SqlAstJoinType.INNER;
        this.querySpec.getFromClause().addRoot(join.getJoinedGroup());
        this.registerPredicate(join);
        super.addTableGroupJoin(join);
    }
    
    @Override
    public void prependTableGroupJoin(final NavigablePath navigablePath, final TableGroupJoin join) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void addNestedTableGroupJoin(final TableGroupJoin join) {
        assert !this.getTableGroupJoins().contains(join);
        assert join.getJoinType() == SqlAstJoinType.INNER;
        this.querySpec.getFromClause().addRoot(join.getJoinedGroup());
        this.registerPredicate(join);
        super.addNestedTableGroupJoin(join);
    }
    
    private void registerPredicate(final TableGroupJoin join) {
        if (join.getPredicate() != null) {
            this.joinPredicateConsumer.accept(join.getPredicate());
        }
        else if (join.getJoinedGroup() instanceof LazyTableGroup) {
            ((LazyTableGroup)join.getJoinedGroup()).setTableGroupInitializerCallback(tableGroup -> this.joinPredicateConsumer.accept(join.getPredicate()));
        }
    }
    
    @Override
    public TableReference getTableReference(final NavigablePath navigablePath, final ValuedModelPart modelPart, final String tableExpression, final boolean resolve) {
        final TableReference tableReference = this.correlatedTableGroup.getTableReference(navigablePath, modelPart, tableExpression, resolve);
        if (tableReference != null) {
            return tableReference;
        }
        for (final TableGroupJoin tableGroupJoin : this.getNestedTableGroupJoins()) {
            final TableReference groupTableReference = tableGroupJoin.getJoinedGroup().getPrimaryTableReference().getTableReference(navigablePath, modelPart, tableExpression, resolve);
            if (groupTableReference != null) {
                return groupTableReference;
            }
        }
        for (final TableGroupJoin tableGroupJoin : this.getTableGroupJoins()) {
            final TableReference groupTableReference = tableGroupJoin.getJoinedGroup().getPrimaryTableReference().getTableReference(navigablePath, modelPart, tableExpression, resolve);
            if (groupTableReference != null) {
                return groupTableReference;
            }
        }
        return null;
    }
    
    @Override
    public TableReference getTableReference(final NavigablePath navigablePath, final String tableExpression, final boolean resolve) {
        final TableReference tableReference = this.correlatedTableGroup.getTableReference(navigablePath, tableExpression, resolve);
        if (tableReference != null) {
            return tableReference;
        }
        for (final TableGroupJoin tableGroupJoin : this.getNestedTableGroupJoins()) {
            final TableReference groupTableReference = tableGroupJoin.getJoinedGroup().getPrimaryTableReference().getTableReference(navigablePath, tableExpression, resolve);
            if (groupTableReference != null) {
                return groupTableReference;
            }
        }
        for (final TableGroupJoin tableGroupJoin : this.getTableGroupJoins()) {
            final TableReference groupTableReference = tableGroupJoin.getJoinedGroup().getPrimaryTableReference().getTableReference(navigablePath, tableExpression, resolve);
            if (groupTableReference != null) {
                return groupTableReference;
            }
        }
        return null;
    }
    
    @Override
    public void applyAffectedTableNames(final Consumer<String> nameCollector) {
        this.getPrimaryTableReference().applyAffectedTableNames(nameCollector);
    }
    
    @Override
    public TableReference getPrimaryTableReference() {
        return this.correlatedTableGroup.getPrimaryTableReference();
    }
    
    @Override
    public List<TableReferenceJoin> getTableReferenceJoins() {
        return Collections.emptyList();
    }
    
    public Consumer<Predicate> getJoinPredicateConsumer() {
        return this.joinPredicateConsumer;
    }
    
    @Override
    public TableGroup findCompatibleJoinedGroup(final TableGroupJoinProducer joinProducer, final SqlAstJoinType requestedJoinType) {
        final TableGroup compatibleJoinedGroup = super.findCompatibleJoinedGroup(joinProducer, requestedJoinType);
        return (compatibleJoinedGroup == null) ? this.correlatedTableGroup.findCompatibleJoinedGroup(joinProducer, requestedJoinType) : compatibleJoinedGroup;
    }
}
