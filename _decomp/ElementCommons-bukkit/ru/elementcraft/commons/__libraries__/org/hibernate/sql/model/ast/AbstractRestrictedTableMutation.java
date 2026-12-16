// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast;

import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperation;

public abstract class AbstractRestrictedTableMutation<O extends MutationOperation> extends AbstractTableMutation<O> implements RestrictedTableMutation<O>
{
    private final List<ColumnValueBinding> keyRestrictionBindings;
    private final List<ColumnValueBinding> optLockRestrictionBindings;
    
    public AbstractRestrictedTableMutation(final MutatingTableReference mutatingTable, final MutationTarget<?> mutationTarget, final String comment, final List<ColumnValueBinding> keyRestrictionBindings, final List<ColumnValueBinding> optLockRestrictionBindings, final List<ColumnValueParameter> parameters) {
        super(mutatingTable, mutationTarget, comment, parameters);
        this.keyRestrictionBindings = keyRestrictionBindings;
        this.optLockRestrictionBindings = optLockRestrictionBindings;
    }
    
    @Override
    public List<ColumnValueBinding> getKeyBindings() {
        return this.keyRestrictionBindings;
    }
    
    @Override
    public void forEachKeyBinding(final BiConsumer<Integer, ColumnValueBinding> consumer) {
        AbstractTableMutation.forEachThing(this.keyRestrictionBindings, consumer);
    }
    
    @Override
    public List<ColumnValueBinding> getOptimisticLockBindings() {
        return this.optLockRestrictionBindings;
    }
    
    @Override
    public void forEachOptimisticLockBinding(final BiConsumer<Integer, ColumnValueBinding> consumer) {
        AbstractTableMutation.forEachThing(this.optLockRestrictionBindings, consumer);
    }
    
    @Override
    public void forEachValueBinding(final BiConsumer<Integer, ColumnValueBinding> consumer) {
    }
}
