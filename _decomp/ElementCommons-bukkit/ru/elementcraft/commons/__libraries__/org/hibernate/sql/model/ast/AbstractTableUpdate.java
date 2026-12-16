// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.jdbc.JdbcUpdateMutation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.TableMapping;
import java.util.Iterator;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.Expectation;
import java.util.function.BiConsumer;
import java.util.Collection;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperation;

public abstract class AbstractTableUpdate<O extends MutationOperation> extends AbstractRestrictedTableMutation<O> implements TableUpdate<O>
{
    private final List<ColumnValueBinding> valueBindings;
    
    public AbstractTableUpdate(final MutatingTableReference mutatingTable, final MutationTarget<?> mutationTarget, final String sqlComment, final List<ColumnValueBinding> valueBindings, final List<ColumnValueBinding> keyRestrictionBindings, final List<ColumnValueBinding> optLockRestrictionBindings) {
        super(mutatingTable, mutationTarget, sqlComment, keyRestrictionBindings, optLockRestrictionBindings, collectParameters(valueBindings, keyRestrictionBindings, optLockRestrictionBindings));
        this.valueBindings = valueBindings;
    }
    
    public <T> AbstractTableUpdate(final MutatingTableReference tableReference, final MutationTarget<?> mutationTarget, final String sqlComment, final List<ColumnValueBinding> valueBindings, final List<ColumnValueBinding> keyRestrictionBindings, final List<ColumnValueBinding> optLockRestrictionBindings, final List<ColumnValueParameter> parameters) {
        super(tableReference, mutationTarget, sqlComment, keyRestrictionBindings, optLockRestrictionBindings, parameters);
        this.valueBindings = valueBindings;
    }
    
    public static List<ColumnValueParameter> collectParameters(final List<ColumnValueBinding> valueBindings, final List<ColumnValueBinding> keyRestrictionBindings, final List<ColumnValueBinding> optLockRestrictionBindings) {
        final List<ColumnValueParameter> params = new ArrayList<ColumnValueParameter>();
        final BiConsumer<Integer, ColumnValueBinding> intermediateConsumer = (index, binding) -> {
            final ColumnWriteFragment valueExpression = binding.getValueExpression();
            if (valueExpression != null) {
                params.addAll(valueExpression.getParameters());
            }
            return;
        };
        AbstractTableMutation.forEachThing(valueBindings, intermediateConsumer);
        AbstractTableMutation.forEachThing(keyRestrictionBindings, intermediateConsumer);
        AbstractTableMutation.forEachThing(optLockRestrictionBindings, intermediateConsumer);
        return params;
    }
    
    @Override
    protected String getLoggableName() {
        return "TableUpdate";
    }
    
    @Override
    public Expectation getExpectation() {
        return this.getMutatingTable().getTableMapping().getUpdateDetails().getExpectation();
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
    public void forEachParameter(final Consumer<ColumnValueParameter> consumer) {
        final BiConsumer<Integer, ColumnValueBinding> intermediateConsumer = (index, binding) -> {
            binding.getValueExpression().getParameters().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final ColumnValueParameter parameter = iterator.next();
                consumer.accept(parameter);
            }
            return;
        };
        AbstractTableMutation.forEachThing(this.getValueBindings(), intermediateConsumer);
        AbstractTableMutation.forEachThing(this.getKeyBindings(), intermediateConsumer);
        AbstractTableMutation.forEachThing(this.getOptimisticLockBindings(), intermediateConsumer);
    }
    
    @Override
    protected O createMutationOperation(final TableMapping tableDetails, final String sql, final List<JdbcParameterBinder> effectiveBinders) {
        return (O)new JdbcUpdateMutation(tableDetails, this.getMutationTarget(), sql, this.isCallable(), this.getExpectation(), effectiveBinders);
    }
}
