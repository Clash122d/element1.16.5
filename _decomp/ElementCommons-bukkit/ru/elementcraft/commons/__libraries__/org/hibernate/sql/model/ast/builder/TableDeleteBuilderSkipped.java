// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.TableMutation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.TableDelete;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnValueBindingList;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.TableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.MutatingTableReference;

public class TableDeleteBuilderSkipped implements TableDeleteBuilder
{
    private final MutatingTableReference tableReference;
    
    public TableDeleteBuilderSkipped(final TableMapping tableMapping) {
        this.tableReference = new MutatingTableReference(tableMapping);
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
    public void setWhere(final String fragment) {
    }
    
    @Override
    public void addWhereFragment(final String fragment) {
    }
    
    @Override
    public MutatingTableReference getMutatingTable() {
        return this.tableReference;
    }
    
    @Override
    public TableDelete buildMutation() {
        return null;
    }
}
