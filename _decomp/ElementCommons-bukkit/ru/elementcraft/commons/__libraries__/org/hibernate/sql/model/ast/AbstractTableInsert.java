// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.TableMapping;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.Expectation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.jdbc.JdbcInsertMutation;

public abstract class AbstractTableInsert extends AbstractTableMutation<JdbcInsertMutation> implements TableInsert
{
    private final List<ColumnValueBinding> valueBindings;
    
    public AbstractTableInsert(final MutatingTableReference mutatingTable, final MutationTarget<?> mutationTarget, final List<ColumnValueParameter> parameters, final List<ColumnValueBinding> valueBindings) {
        this(mutatingTable, mutationTarget, "insert for " + mutationTarget.getRolePath(), parameters, valueBindings);
    }
    
    public AbstractTableInsert(final MutatingTableReference mutatingTable, final MutationTarget<?> mutationTarget, final String comment, final List<ColumnValueParameter> parameters, final List<ColumnValueBinding> valueBindings) {
        super(mutatingTable, mutationTarget, comment, parameters);
        this.valueBindings = valueBindings;
    }
    
    @Override
    protected String getLoggableName() {
        return "TableInsert";
    }
    
    @Override
    public Expectation getExpectation() {
        return this.getMutatingTable().getTableMapping().getInsertDetails().getExpectation();
    }
    
    @Override
    public List<ColumnValueBinding> getValueBindings() {
        return this.valueBindings;
    }
    
    @Override
    public void forEachValueBinding(final BiConsumer<Integer, ColumnValueBinding> consumer) {
        AbstractTableMutation.forEachThing(this.valueBindings, consumer);
    }
    
    @Override
    protected JdbcInsertMutation createMutationOperation(final TableMapping tableDetails, final String sql, final List<JdbcParameterBinder> effectiveBinders) {
        return new JdbcInsertMutation(tableDetails, this.getMutationTarget(), sql, this.isCallable(), this.getExpectation(), effectiveBinders);
    }
}
