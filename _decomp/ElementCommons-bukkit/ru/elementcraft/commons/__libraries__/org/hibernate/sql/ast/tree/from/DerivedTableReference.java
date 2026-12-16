// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import java.util.List;

public abstract class DerivedTableReference extends AbstractTableReference
{
    private final List<String> columnNames;
    private final boolean lateral;
    
    public DerivedTableReference(final String identificationVariable, final List<String> columnNames, final boolean lateral, final SessionFactoryImplementor sessionFactory) {
        super(identificationVariable, false);
        this.columnNames = columnNames;
        this.lateral = lateral;
    }
    
    @Override
    public String getTableId() {
        return null;
    }
    
    public List<String> getColumnNames() {
        return this.columnNames;
    }
    
    public boolean isLateral() {
        return this.lateral;
    }
    
    @Override
    public TableReference resolveTableReference(final NavigablePath navigablePath, final String tableExpression) {
        throw new UnknownTableReferenceException(tableExpression, "TableReferences cannot be resolved relative to DerivedTableReferences - `" + tableExpression + "` : " + navigablePath);
    }
    
    @Override
    public TableReference resolveTableReference(final NavigablePath navigablePath, final ValuedModelPart modelPart, final String tableExpression) {
        throw new UnknownTableReferenceException(tableExpression, "TableReferences cannot be resolved relative to DerivedTableReferences - `" + tableExpression + "` : " + navigablePath);
    }
    
    @Override
    public TableReference getTableReference(final NavigablePath navigablePath, final String tableExpression, final boolean resolve) {
        return null;
    }
}
