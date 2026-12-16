// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import java.util.function.BiConsumer;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnValueParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnValueBinding;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.MutatingTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.CustomSqlMutation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.jdbc.JdbcMutationOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.AbstractTableUpdate;

public class TableUpdateCustomSql extends AbstractTableUpdate<JdbcMutationOperation> implements CustomSqlMutation<JdbcMutationOperation>
{
    public TableUpdateCustomSql(final MutatingTableReference mutatingTable, final MutationTarget<?> mutationTarget, final String sqlComment, final List<ColumnValueBinding> valueBindings, final List<ColumnValueBinding> keyRestrictionBindings, final List<ColumnValueBinding> optLockRestrictionBindings) {
        super(mutatingTable, mutationTarget, sqlComment, valueBindings, keyRestrictionBindings, optLockRestrictionBindings);
    }
    
    public TableUpdateCustomSql(final MutatingTableReference mutatingTable, final MutationTarget<?> mutationTarget, final String sqlComment, final List<ColumnValueBinding> valueBindings, final List<ColumnValueBinding> keyRestrictionBindings, final List<ColumnValueBinding> optLockRestrictionBindings, final List<ColumnValueParameter> parameters) {
        super(mutatingTable, mutationTarget, sqlComment, valueBindings, keyRestrictionBindings, optLockRestrictionBindings, parameters);
    }
    
    @Override
    public boolean isCustomSql() {
        return true;
    }
    
    @Override
    public String getCustomSql() {
        return this.getMutatingTable().getTableMapping().getUpdateDetails().getCustomSql();
    }
    
    @Override
    public boolean isCallable() {
        return this.getMutatingTable().getTableMapping().getUpdateDetails().isCallable();
    }
    
    @Override
    public List<ColumnReference> getReturningColumns() {
        return Collections.emptyList();
    }
    
    @Override
    public void forEachReturningColumn(final BiConsumer<Integer, ColumnReference> consumer) {
    }
    
    @Override
    public void accept(final SqlAstWalker walker) {
        walker.visitCustomTableUpdate(this);
    }
}
