// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnValueParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnValueBinding;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.MutatingTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.jdbc.JdbcDeleteMutation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.CustomSqlMutation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.AbstractTableDelete;

public class TableDeleteCustomSql extends AbstractTableDelete implements CustomSqlMutation<JdbcDeleteMutation>
{
    public TableDeleteCustomSql(final MutatingTableReference mutatingTable, final MutationTarget<?> mutationTarget, final String sqlComment, final List<ColumnValueBinding> keyRestrictionBindings, final List<ColumnValueBinding> optLockRestrictionBindings, final List<ColumnValueParameter> parameters) {
        super(mutatingTable, mutationTarget, sqlComment, keyRestrictionBindings, optLockRestrictionBindings, parameters);
    }
    
    @Override
    public boolean isCustomSql() {
        return true;
    }
    
    @Override
    public String getCustomSql() {
        return this.getMutatingTable().getTableMapping().getDeleteDetails().getCustomSql();
    }
    
    @Override
    public boolean isCallable() {
        return this.getMutatingTable().getTableMapping().getDeleteDetails().isCallable();
    }
    
    @Override
    public void accept(final SqlAstWalker walker) {
        walker.visitCustomTableDelete(this);
    }
}
