// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from;

import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBase;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPartContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;

public class EmbeddableFunctionTableGroup extends AbstractTableGroup
{
    private final EmbeddableFunctionTableReference tableReference;
    
    public EmbeddableFunctionTableGroup(final NavigablePath navigablePath, final EmbeddableMappingType embeddableMappingType, final Expression expression) {
        super(false, navigablePath, embeddableMappingType, null, null, null);
        this.tableReference = new EmbeddableFunctionTableReference(navigablePath, embeddableMappingType, expression);
    }
    
    @Override
    public String getGroupAlias() {
        return null;
    }
    
    @Override
    public void applyAffectedTableNames(final Consumer<String> nameCollector) {
        this.tableReference.applyAffectedTableNames(nameCollector);
    }
    
    @Override
    public TableReference getPrimaryTableReference() {
        return this.tableReference;
    }
    
    @Override
    public List<TableReferenceJoin> getTableReferenceJoins() {
        return Collections.emptyList();
    }
}
