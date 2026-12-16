// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.TableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.Expectation;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.jdbc.JdbcDeleteMutation;

public abstract class AbstractTableDelete extends AbstractRestrictedTableMutation<JdbcDeleteMutation> implements TableDelete
{
    public AbstractTableDelete(final MutatingTableReference mutatingTable, final MutationTarget<?> mutationTarget, final List<ColumnValueBinding> keyRestrictionBindings, final List<ColumnValueBinding> optLockRestrictionBindings, final List<ColumnValueParameter> parameters) {
        this(mutatingTable, mutationTarget, "delete for " + mutationTarget.getRolePath(), keyRestrictionBindings, optLockRestrictionBindings, parameters);
    }
    
    public AbstractTableDelete(final MutatingTableReference mutatingTable, final MutationTarget<?> mutationTarget, final String sqlComment, final List<ColumnValueBinding> keyRestrictionBindings, final List<ColumnValueBinding> optLockRestrictionBindings, final List<ColumnValueParameter> parameters) {
        super(mutatingTable, mutationTarget, sqlComment, keyRestrictionBindings, optLockRestrictionBindings, parameters);
    }
    
    @Override
    protected String getLoggableName() {
        return "TableDelete";
    }
    
    @Override
    public Expectation getExpectation() {
        return this.getMutatingTable().getTableMapping().getDeleteDetails().getExpectation();
    }
    
    @Override
    protected JdbcDeleteMutation createMutationOperation(final TableMapping tableDetails, final String sql, final List<JdbcParameterBinder> effectiveBinders) {
        return new JdbcDeleteMutation(tableDetails, this.getMutationTarget(), sql, this.isCallable(), this.getExpectation(), effectiveBinders);
    }
}
