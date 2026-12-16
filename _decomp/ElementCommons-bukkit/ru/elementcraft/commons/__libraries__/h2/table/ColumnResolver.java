// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.table;

import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionColumn;
import ru.elementcraft.commons.__libraries__.h2.command.query.Select;
import ru.elementcraft.commons.__libraries__.h2.value.Value;

public interface ColumnResolver
{
    default String getTableAlias() {
        return null;
    }
    
    Column[] getColumns();
    
    Column findColumn(final String p0);
    
    default String getColumnName(final Column column) {
        return column.getName();
    }
    
    default boolean hasDerivedColumnList() {
        return false;
    }
    
    default Column[] getSystemColumns() {
        return null;
    }
    
    default Column getRowIdColumn() {
        return null;
    }
    
    default String getSchemaName() {
        return null;
    }
    
    Value getValue(final Column p0);
    
    default TableFilter getTableFilter() {
        return null;
    }
    
    default Select getSelect() {
        return null;
    }
    
    default Expression optimize(final ExpressionColumn expressionColumn, final Column column) {
        return expressionColumn;
    }
}
