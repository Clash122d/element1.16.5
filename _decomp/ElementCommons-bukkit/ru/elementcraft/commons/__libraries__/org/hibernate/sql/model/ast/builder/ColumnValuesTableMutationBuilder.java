// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;

public interface ColumnValuesTableMutationBuilder
{
    void addValueColumn(final String p0, final String p1, final JdbcMapping p2, final boolean p3);
    
    default void addValueColumn(final String columnName, final String columnWriteFragment, final JdbcMapping jdbcMapping) {
        this.addValueColumn(columnName, columnWriteFragment, jdbcMapping, jdbcMapping.getJdbcType().isLob());
    }
    
    default void addValueColumn(final SelectableMapping selectableMapping) {
        this.addValueColumn(selectableMapping.getSelectionExpression(), selectableMapping.getWriteExpression(), selectableMapping.getJdbcMapping(), selectableMapping.isLob());
    }
    
    void addKeyColumn(final String p0, final String p1, final JdbcMapping p2);
    
    default void addKeyColumn(final SelectableMapping selectableMapping) {
        this.addKeyColumn(selectableMapping.getSelectionExpression(), selectableMapping.getWriteExpression(), selectableMapping.getJdbcMapping());
    }
}
