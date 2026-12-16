// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPartContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import java.util.function.BiFunction;
import java.util.function.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBase;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;

public class CollectionTableGroup extends StandardTableGroup implements PluralTableGroup
{
    private TableGroup indexTableGroup;
    private TableGroup elementTableGroup;
    
    public CollectionTableGroup(final boolean canUseInnerJoins, final NavigablePath navigablePath, final PluralAttributeMapping tableGroupProducer, final boolean fetched, final String sourceAlias, final TableReference primaryTableReference, final boolean realTableGroup, final SqlAliasBase sqlAliasBase, final Predicate<String> tableReferenceJoinNameChecker, final BiFunction<String, TableGroup, TableReferenceJoin> tableReferenceJoinCreator, final SessionFactoryImplementor sessionFactory) {
        super(canUseInnerJoins, navigablePath, tableGroupProducer, fetched, sourceAlias, primaryTableReference, realTableGroup, sqlAliasBase, tableReferenceJoinNameChecker, tableReferenceJoinCreator, sessionFactory);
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
        this.registerIndexTableGroup(indexTableGroupJoin, true);
    }
    
    public void registerIndexTableGroup(final TableGroupJoin indexTableGroupJoin, final boolean nested) {
        assert this.indexTableGroup == null;
        this.indexTableGroup = indexTableGroupJoin.getJoinedGroup();
        if (nested) {
            this.addNestedTableGroupJoin(indexTableGroupJoin);
        }
        else {
            this.addTableGroupJoin(indexTableGroupJoin);
        }
    }
    
    public void registerElementTableGroup(final TableGroupJoin elementTableGroupJoin) {
        this.registerElementTableGroup(elementTableGroupJoin, true);
    }
    
    public void registerElementTableGroup(final TableGroupJoin elementTableGroupJoin, final boolean nested) {
        assert this.elementTableGroup == null;
        this.elementTableGroup = elementTableGroupJoin.getJoinedGroup();
        if (nested) {
            this.addNestedTableGroupJoin(elementTableGroupJoin);
        }
        else {
            this.addTableGroupJoin(elementTableGroupJoin);
        }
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
