// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPartContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QuerySpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBase;

public class CorrelatedPluralTableGroup extends CorrelatedTableGroup implements PluralTableGroup
{
    private TableGroup indexTableGroup;
    private TableGroup elementTableGroup;
    
    public CorrelatedPluralTableGroup(final TableGroup correlatedTableGroup, final SqlAliasBase sqlAliasBase, final QuerySpec querySpec, final Consumer<Predicate> joinPredicateConsumer, final SessionFactoryImplementor sessionFactory) {
        super(correlatedTableGroup, sqlAliasBase, querySpec, joinPredicateConsumer, sessionFactory);
    }
    
    @Override
    public PluralAttributeMapping getModelPart() {
        return (PluralAttributeMapping)super.getModelPart();
    }
    
    @Override
    public TableGroup getElementTableGroup() {
        return this.elementTableGroup;
    }
    
    @Override
    public TableGroup getIndexTableGroup() {
        return this.indexTableGroup;
    }
    
    public void registerIndexTableGroup(final TableGroupJoin indexTableGroupJoin) {
        assert this.indexTableGroup == null;
        this.indexTableGroup = indexTableGroupJoin.getJoinedGroup();
    }
    
    public void registerElementTableGroup(final TableGroupJoin elementTableGroupJoin) {
        assert this.elementTableGroup == null;
        this.elementTableGroup = elementTableGroupJoin.getJoinedGroup();
    }
    
    @Override
    public TableReference getTableReference(final NavigablePath navigablePath, final ValuedModelPart modelPart, final String tableExpression, final boolean resolve) {
        final TableReference tableReference = super.getTableReference(navigablePath, modelPart, tableExpression, resolve);
        if (tableReference != null) {
            return tableReference;
        }
        if (this.indexTableGroup != null && (navigablePath == null || this.indexTableGroup.getNavigablePath().isParent(navigablePath))) {
            final TableReference indexTableReference = this.indexTableGroup.getTableReference(navigablePath, modelPart, tableExpression, resolve);
            if (indexTableReference != null) {
                return indexTableReference;
            }
        }
        if (this.elementTableGroup != null && (navigablePath == null || this.elementTableGroup.getNavigablePath().isParent(navigablePath))) {
            final TableReference elementTableReference = this.elementTableGroup.getTableReference(navigablePath, modelPart, tableExpression, resolve);
            return elementTableReference;
        }
        return null;
    }
    
    @Override
    public TableReference getTableReference(final NavigablePath navigablePath, final String tableExpression, final boolean resolve) {
        final TableReference tableReference = super.getTableReference(navigablePath, tableExpression, resolve);
        if (tableReference != null) {
            return tableReference;
        }
        if (this.indexTableGroup != null && (navigablePath == null || this.indexTableGroup.getNavigablePath().isParent(navigablePath))) {
            final TableReference indexTableReference = this.indexTableGroup.getTableReference(navigablePath, tableExpression, resolve);
            if (indexTableReference != null) {
                return indexTableReference;
            }
        }
        if (this.elementTableGroup != null && (navigablePath == null || this.elementTableGroup.getNavigablePath().isParent(navigablePath))) {
            final TableReference elementTableReference = this.elementTableGroup.getTableReference(navigablePath, tableExpression, resolve);
            return elementTableReference;
        }
        return null;
    }
}
