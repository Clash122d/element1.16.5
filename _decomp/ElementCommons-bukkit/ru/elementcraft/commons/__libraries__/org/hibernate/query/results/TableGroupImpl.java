// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.results;

import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReferenceJoin;
import java.util.List;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBase;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPartContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.AbstractTableGroup;

public class TableGroupImpl extends AbstractTableGroup
{
    private final TableReference primaryTableReference;
    
    public TableGroupImpl(final NavigablePath navigablePath, final String alias, final TableReference primaryTableReference, final ModelPartContainer container) {
        super(false, navigablePath, container, alias, null, null);
        this.primaryTableReference = primaryTableReference;
    }
    
    @Override
    public String getGroupAlias() {
        return this.getSourceAlias();
    }
    
    @Override
    public void applyAffectedTableNames(final Consumer<String> nameCollector) {
    }
    
    @Override
    public TableReference getPrimaryTableReference() {
        return this.primaryTableReference;
    }
    
    @Override
    public List<TableReferenceJoin> getTableReferenceJoins() {
        return Collections.emptyList();
    }
    
    @Override
    public TableReference getTableReference(final NavigablePath navigablePath, final String tableExpression, final boolean resolve) {
        if (this.primaryTableReference.getTableReference(navigablePath, tableExpression, resolve) != null) {
            return this.primaryTableReference;
        }
        return super.getTableReference(navigablePath, tableExpression, resolve);
    }
}
