// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.jdbc.JdbcUpdateMutation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.TableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.jdbc.OptionalTableUpdateOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.mutation.InsertCoordinatorStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ValuesAnalysis;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import java.util.Iterator;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.AbstractTableMutation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnValueParameter;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.Expectation;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.mutation.EntityMutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.AbstractTableUpdate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.MutatingTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnValueBinding;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.RestrictedTableMutation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.AbstractRestrictedTableMutation;

public class OptionalTableUpdate extends AbstractRestrictedTableMutation<MutationOperation> implements RestrictedTableMutation<MutationOperation>
{
    private final List<ColumnValueBinding> valueBindings;
    
    public OptionalTableUpdate(final MutatingTableReference mutatingTable, final MutationTarget<?> mutationTarget, final List<ColumnValueBinding> valueBindings, final List<ColumnValueBinding> keyRestrictionBindings, final List<ColumnValueBinding> optLockRestrictionBindings) {
        this(mutatingTable, mutationTarget, "upsert for " + mutationTarget.getRolePath(), valueBindings, keyRestrictionBindings, optLockRestrictionBindings);
    }
    
    public OptionalTableUpdate(final MutatingTableReference mutatingTable, final MutationTarget<?> mutationTarget, final String comment, final List<ColumnValueBinding> valueBindings, final List<ColumnValueBinding> keyRestrictionBindings, final List<ColumnValueBinding> optLockRestrictionBindings) {
        super(mutatingTable, mutationTarget, comment, keyRestrictionBindings, optLockRestrictionBindings, AbstractTableUpdate.collectParameters(valueBindings, keyRestrictionBindings, optLockRestrictionBindings));
        this.valueBindings = valueBindings;
    }
    
    @Override
    protected String getLoggableName() {
        return "OptionalTableUpdate";
    }
    
    @Override
    public boolean isCustomSql() {
        return false;
    }
    
    @Override
    public EntityMutationTarget getMutationTarget() {
        return (EntityMutationTarget)super.getMutationTarget();
    }
    
    @Override
    public boolean isCallable() {
        return false;
    }
    
    @Override
    public Expectation getExpectation() {
        return this.getMutatingTable().getTableMapping().getUpdateDetails().getExpectation();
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
    
    public List<ColumnValueBinding> getValueBindings() {
        return this.valueBindings;
    }
    
    @Override
    public void forEachValueBinding(final BiConsumer<Integer, ColumnValueBinding> consumer) {
        AbstractTableMutation.forEachThing(this.valueBindings, consumer);
    }
    
    @Override
    public void accept(final SqlAstWalker walker) {
        walker.visitOptionalTableUpdate(this);
    }
    
    @Override
    public MutationOperation createMutationOperation(final ValuesAnalysis valuesAnalysis, final SessionFactoryImplementor factory) {
        final TableMapping tableMapping = this.getMutatingTable().getTableMapping();
        assert !(valuesAnalysis instanceof InsertCoordinatorStandard.InsertValuesAnalysis);
        if (tableMapping.getInsertDetails().getCustomSql() != null || tableMapping.getInsertDetails().isDynamicMutation() || tableMapping.getDeleteDetails().getCustomSql() != null || tableMapping.getUpdateDetails().getCustomSql() != null || tableMapping.getUpdateDetails().isDynamicMutation()) {
            return new OptionalTableUpdateOperation(this.getMutationTarget(), this, factory);
        }
        return factory.getJdbcServices().getDialect().createOptionalTableUpdateOperation(this.getMutationTarget(), this, factory);
    }
    
    @Override
    protected MutationOperation createMutationOperation(final TableMapping tableDetails, final String updateSql, final List<JdbcParameterBinder> effectiveBinders) {
        return new JdbcUpdateMutation(tableDetails, this.getMutationTarget(), updateSql, this.isCallable(), this.getExpectation(), effectiveBinders);
    }
}
