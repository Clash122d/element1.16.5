// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectablePath;
import java.util.Iterator;

public class AggregateColumn extends Column
{
    private final Component component;
    
    public AggregateColumn(final Column column, final Component component) {
        this.setLength(column.getLength());
        this.setPrecision(column.getPrecision());
        this.setScale(column.getScale());
        this.setArrayLength(column.getArrayLength());
        this.setValue(column.getValue());
        this.setTypeIndex(column.getTypeIndex());
        this.setName(column.getQuotedName());
        this.setNullable(column.isNullable());
        this.setUnique(column.isUnique());
        this.setUniqueKeyName(column.getUniqueKeyName());
        this.setSqlType(column.getSqlType());
        this.setSqlTypeCode(column.getSqlTypeCode());
        this.uniqueInteger = column.uniqueInteger;
        for (final CheckConstraint constraint : column.getCheckConstraints()) {
            this.addCheckConstraint(constraint);
        }
        this.setComment(column.getComment());
        this.setCollation(column.getCollation());
        this.setDefaultValue(column.getDefaultValue());
        this.setGeneratedAs(column.getGeneratedAs());
        this.setAssignmentExpression(column.getAssignmentExpression());
        this.setCustomRead(column.getCustomRead());
        this.setCustomWrite(column.getCustomWrite());
        this.component = component;
    }
    
    public Component getComponent() {
        return this.component;
    }
    
    public SelectablePath getSelectablePath() {
        return getSelectablePath(this.component);
    }
    
    private static SelectablePath getSelectablePath(final Component component) {
        final AggregateColumn aggregateColumn = component.getAggregateColumn();
        final AggregateColumn parentAggregateColumn = component.getParentAggregateColumn();
        final String simpleAggregateName = aggregateColumn.getQuotedName();
        if (parentAggregateColumn == null) {
            return new SelectablePath(simpleAggregateName);
        }
        return getSelectablePath(parentAggregateColumn.getComponent()).append(simpleAggregateName);
    }
    
    public String getAggregateReadExpressionTemplate(final Dialect dialect) {
        return getAggregateReadExpressionTemplate(dialect, this.component);
    }
    
    private static String getAggregateReadExpressionTemplate(final Dialect dialect, final Component component) {
        final AggregateColumn aggregateColumn = component.getAggregateColumn();
        final AggregateColumn parentAggregateColumn = component.getParentAggregateColumn();
        final String simpleAggregateName = aggregateColumn.getQuotedName(dialect);
        String aggregateSelectableExpression;
        if (parentAggregateColumn == null || isArray(aggregateColumn)) {
            aggregateSelectableExpression = getRootAggregateSelectableExpression(aggregateColumn, simpleAggregateName);
        }
        else {
            aggregateSelectableExpression = dialect.getAggregateSupport().aggregateComponentCustomReadExpression("", "", getAggregateReadExpressionTemplate(dialect, parentAggregateColumn.getComponent()), simpleAggregateName, parentAggregateColumn, aggregateColumn);
        }
        return aggregateSelectableExpression;
    }
    
    private static String getRootAggregateSelectableExpression(final AggregateColumn aggregateColumn, final String simpleAggregateName) {
        if (isArray(aggregateColumn)) {
            return "$PlaceHolder$";
        }
        return "$PlaceHolder$." + simpleAggregateName;
    }
    
    private static boolean isArray(final AggregateColumn aggregateColumn) {
        switch (aggregateColumn.getTypeCode()) {
            case 3016:
            case 3017:
            case 3018:
            case 3019: {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    public String getAggregateAssignmentExpressionTemplate(final Dialect dialect) {
        return getAggregateAssignmentExpressionTemplate(dialect, this.component);
    }
    
    private static String getAggregateAssignmentExpressionTemplate(final Dialect dialect, final Component component) {
        final AggregateColumn aggregateColumn = component.getAggregateColumn();
        final AggregateColumn parentAggregateColumn = component.getParentAggregateColumn();
        final String simpleAggregateName = aggregateColumn.getQuotedName(dialect);
        String aggregateSelectableExpression;
        if (parentAggregateColumn == null) {
            aggregateSelectableExpression = "$PlaceHolder$." + simpleAggregateName;
        }
        else {
            aggregateSelectableExpression = dialect.getAggregateSupport().aggregateComponentAssignmentExpression(getAggregateAssignmentExpressionTemplate(dialect, parentAggregateColumn.getComponent()), simpleAggregateName, parentAggregateColumn, aggregateColumn);
        }
        return aggregateSelectableExpression;
    }
    
    @Override
    public AggregateColumn clone() {
        return new AggregateColumn(this, this.component);
    }
}
