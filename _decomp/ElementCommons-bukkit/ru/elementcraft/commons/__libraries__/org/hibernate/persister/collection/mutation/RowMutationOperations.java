// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.mutation;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.ParameterUsage;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.TableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.MutatingTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.NullnessHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.jdbc.JdbcMutationOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.JdbcValueBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;

public class RowMutationOperations
{
    public static final ModelPart.JdbcValueBiConsumer<JdbcValueBindings, Object> DEFAULT_RESTRICTOR;
    public static final ModelPart.JdbcValueBiConsumer<JdbcValueBindings, Object> DEFAULT_VALUE_SETTER;
    private final CollectionMutationTarget target;
    private final OperationProducer insertRowOperationProducer;
    private final Values insertRowValues;
    private final OperationProducer updateRowOperationProducer;
    private final Values updateRowValues;
    private final Restrictions updateRowRestrictions;
    private final OperationProducer deleteRowOperationProducer;
    private final Restrictions deleteRowRestrictions;
    private JdbcMutationOperation insertRowOperation;
    private JdbcMutationOperation updateRowOperation;
    private JdbcMutationOperation deleteRowOperation;
    
    public RowMutationOperations(final CollectionMutationTarget target, final OperationProducer insertRowOperationProducer, final Values insertRowValues, final OperationProducer updateRowOperationProducer, final Values updateRowValues, final Restrictions updateRowRestrictions, final OperationProducer deleteRowOperationProducer, final Restrictions deleteRowRestrictions) {
        this.target = target;
        assert NullnessHelper.areSameNullness(insertRowOperationProducer, insertRowValues);
        assert NullnessHelper.areSameNullness(updateRowOperationProducer, updateRowValues, updateRowRestrictions);
        assert NullnessHelper.areSameNullness(deleteRowOperationProducer, deleteRowRestrictions);
        this.insertRowOperationProducer = insertRowOperationProducer;
        this.insertRowValues = insertRowValues;
        this.updateRowOperationProducer = updateRowOperationProducer;
        this.updateRowValues = updateRowValues;
        this.updateRowRestrictions = updateRowRestrictions;
        this.deleteRowOperationProducer = deleteRowOperationProducer;
        this.deleteRowRestrictions = deleteRowRestrictions;
    }
    
    @Override
    public String toString() {
        return "RowMutationOperations(" + this.target.getRolePath();
    }
    
    public boolean hasInsertRow() {
        return this.insertRowOperationProducer != null;
    }
    
    public Values getInsertRowValues() {
        return this.insertRowValues;
    }
    
    public JdbcMutationOperation getInsertRowOperation() {
        if (!this.hasInsertRow()) {
            return null;
        }
        JdbcMutationOperation local = this.insertRowOperation;
        if (local == null) {
            final MutatingTableReference tableReference = new MutatingTableReference(this.target.getCollectionTableMapping());
            local = (this.insertRowOperation = this.insertRowOperationProducer.createOperation(tableReference));
        }
        return local;
    }
    
    public JdbcMutationOperation getInsertRowOperation(final TableMapping tableMapping) {
        if (!this.hasInsertRow()) {
            return null;
        }
        final MutatingTableReference tableReference = new MutatingTableReference(tableMapping);
        return this.insertRowOperationProducer.createOperation(tableReference);
    }
    
    public boolean hasUpdateRow() {
        return this.updateRowOperationProducer != null;
    }
    
    public JdbcMutationOperation getUpdateRowOperation() {
        if (!this.hasUpdateRow()) {
            return null;
        }
        JdbcMutationOperation local = this.updateRowOperation;
        if (local == null) {
            final MutatingTableReference tableReference = new MutatingTableReference(this.target.getCollectionTableMapping());
            local = (this.updateRowOperation = this.updateRowOperationProducer.createOperation(tableReference));
        }
        return local;
    }
    
    public Values getUpdateRowValues() {
        return this.updateRowValues;
    }
    
    public Restrictions getUpdateRowRestrictions() {
        return this.updateRowRestrictions;
    }
    
    public boolean hasDeleteRow() {
        return this.deleteRowOperationProducer != null;
    }
    
    public Restrictions getDeleteRowRestrictions() {
        return this.deleteRowRestrictions;
    }
    
    public JdbcMutationOperation getDeleteRowOperation() {
        if (!this.hasDeleteRow()) {
            return null;
        }
        JdbcMutationOperation local = this.deleteRowOperation;
        if (local == null) {
            final MutatingTableReference tableReference = new MutatingTableReference(this.target.getCollectionTableMapping());
            local = (this.deleteRowOperation = this.deleteRowOperationProducer.createOperation(tableReference));
        }
        return local;
    }
    
    public JdbcMutationOperation getDeleteRowOperation(final TableMapping tableMapping) {
        if (!this.hasInsertRow()) {
            return null;
        }
        final MutatingTableReference tableReference = new MutatingTableReference(tableMapping);
        return this.deleteRowOperationProducer.createOperation(tableReference);
    }
    
    static {
        DEFAULT_RESTRICTOR = ((valueIndex, jdbcValueBindings, o, value, jdbcValueMapping) -> jdbcValueBindings.bindValue(value, jdbcValueMapping, ParameterUsage.RESTRICT));
        DEFAULT_VALUE_SETTER = ((valueIndex, jdbcValueBindings, o, value, jdbcValueMapping) -> jdbcValueBindings.bindValue(value, jdbcValueMapping, ParameterUsage.SET));
    }
    
    @FunctionalInterface
    public interface Values
    {
        void applyValues(final PersistentCollection<?> p0, final Object p1, final Object p2, final int p3, final SharedSessionContractImplementor p4, final JdbcValueBindings p5);
    }
    
    @FunctionalInterface
    public interface Restrictions
    {
        void applyRestrictions(final PersistentCollection<?> p0, final Object p1, final Object p2, final int p3, final SharedSessionContractImplementor p4, final JdbcValueBindings p5);
    }
}
