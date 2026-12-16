// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.aggregate;

import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.AuxiliaryDatabaseObject;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Namespace;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.AggregateColumn;

public class AggregateSupportImpl implements AggregateSupport
{
    public static final AggregateSupport INSTANCE;
    
    @Override
    public String aggregateComponentCustomReadExpression(final String template, final String placeholder, final String aggregateParentReadExpression, final String columnExpression, final AggregateColumn aggregateColumn, final Column column) {
        throw new UnsupportedOperationException("Dialect does not support aggregateComponentCustomReadExpression: " + this.getClass().getName());
    }
    
    @Override
    public String aggregateComponentAssignmentExpression(final String aggregateParentAssignmentExpression, final String columnExpression, final AggregateColumn aggregateColumn, final Column column) {
        throw new UnsupportedOperationException("Dialect does not support aggregateComponentAssignmentExpression: " + this.getClass().getName());
    }
    
    @Override
    public String aggregateCustomWriteExpression(final AggregateColumn aggregateColumn, final List<Column> aggregatedColumns) {
        return null;
    }
    
    @Override
    public boolean requiresAggregateCustomWriteExpressionRenderer(final int aggregateSqlTypeCode) {
        throw new UnsupportedOperationException("Dialect does not support requiresAggregateCustomWriteExpressionRenderer: " + this.getClass().getName());
    }
    
    @Override
    public boolean preferSelectAggregateMapping(final int aggregateSqlTypeCode) {
        return true;
    }
    
    @Override
    public boolean preferBindAggregateMapping(final int aggregateSqlTypeCode) {
        return true;
    }
    
    @Override
    public WriteExpressionRenderer aggregateCustomWriteExpressionRenderer(final SelectableMapping aggregateColumn, final SelectableMapping[] columnsToUpdate, final TypeConfiguration typeConfiguration) {
        throw new UnsupportedOperationException("Dialect does not support aggregateCustomWriteExpressionRenderer: " + this.getClass().getName());
    }
    
    @Override
    public List<AuxiliaryDatabaseObject> aggregateAuxiliaryDatabaseObjects(final Namespace namespace, final String aggregatePath, final AggregateColumn aggregateColumn, final List<Column> aggregatedColumns) {
        return Collections.emptyList();
    }
    
    @Override
    public int aggregateComponentSqlTypeCode(final int aggregateColumnSqlTypeCode, final int columnSqlTypeCode) {
        return columnSqlTypeCode;
    }
    
    @Override
    public boolean supportsComponentCheckConstraints() {
        return true;
    }
    
    static {
        INSTANCE = new AggregateSupportImpl();
    }
}
