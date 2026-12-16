// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.TableMutation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnValueBindingList;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.jdbc.JdbcMutationOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.RestrictedTableMutation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.MutatingTableReference;

public class TableUpdateBuilderSkipped implements TableUpdateBuilder
{
    private final MutatingTableReference tableReference;
    
    public TableUpdateBuilderSkipped(final MutatingTableReference tableReference) {
        this.tableReference = tableReference;
    }
    
    @Override
    public MutatingTableReference getMutatingTable() {
        return this.tableReference;
    }
    
    @Override
    public RestrictedTableMutation<JdbcMutationOperation> buildMutation() {
        return null;
    }
    
    @Override
    public void addKeyRestriction(final String columnName, final String columnWriteFragment, final JdbcMapping jdbcMapping) {
    }
    
    @Override
    public void addNullOptimisticLockRestriction(final SelectableMapping column) {
    }
    
    @Override
    public void addOptimisticLockRestriction(final String columnName, final String columnWriteFragment, final JdbcMapping jdbcMapping) {
    }
    
    @Override
    public void addLiteralRestriction(final String columnName, final String sqlLiteralText, final JdbcMapping jdbcMapping) {
    }
    
    @Override
    public ColumnValueBindingList getKeyRestrictionBindings() {
        return null;
    }
    
    @Override
    public ColumnValueBindingList getOptimisticLockBindings() {
        return null;
    }
    
    @Override
    public void addWhereFragment(final String fragment) {
    }
    
    @Override
    public void addValueColumn(final String columnName, final String columnWriteFragment, final JdbcMapping jdbcMapping, final boolean isLob) {
    }
    
    @Override
    public void addKeyColumn(final String columnName, final String valueExpression, final JdbcMapping jdbcMapping) {
    }
    
    @Override
    public void setWhere(final String fragment) {
    }
}
