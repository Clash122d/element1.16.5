// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReferenceJoin;
import java.util.List;
import java.util.function.Consumer;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPartContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBase;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.NamedTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.AbstractTableGroup;

public class CteTableGroup extends AbstractTableGroup
{
    private final NamedTableReference cteTableReference;
    private final Set<String> compatibleTableExpressions;
    
    public CteTableGroup(final NamedTableReference cteTableReference) {
        this(false, new NavigablePath(cteTableReference.getTableExpression()), null, null, cteTableReference, Collections.emptySet());
    }
    
    public CteTableGroup(final boolean canUseInnerJoins, final NavigablePath navigablePath, final SqlAliasBase sqlAliasBase, final ModelPartContainer modelPartContainer, final NamedTableReference cteTableReference, final Set<String> compatibleTableExpressions) {
        super(canUseInnerJoins, navigablePath, modelPartContainer, cteTableReference.getIdentificationVariable(), sqlAliasBase, null);
        this.cteTableReference = cteTableReference;
        this.compatibleTableExpressions = compatibleTableExpressions;
    }
    
    @Override
    public String getGroupAlias() {
        return this.cteTableReference.getIdentificationVariable();
    }
    
    @Override
    public TableReference getTableReference(final NavigablePath navigablePath, final String tableExpression, final boolean resolve) {
        if (this.compatibleTableExpressions.contains(tableExpression)) {
            return this.getPrimaryTableReference();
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
        nameCollector.accept(this.cteTableReference.getTableExpression());
    }
    
    @Override
    public TableReference getPrimaryTableReference() {
        return this.cteTableReference;
    }
    
    @Override
    public List<TableReferenceJoin> getTableReferenceJoins() {
        return Collections.emptyList();
    }
}
