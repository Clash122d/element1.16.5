// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast;

import java.util.function.BiConsumer;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperation;

public interface RestrictedTableMutation<O extends MutationOperation> extends TableMutation<O>
{
    List<ColumnValueBinding> getKeyBindings();
    
    default int getNumberOfKeyBindings() {
        return this.getKeyBindings().size();
    }
    
    void forEachKeyBinding(final BiConsumer<Integer, ColumnValueBinding> p0);
    
    List<ColumnValueBinding> getOptimisticLockBindings();
    
    default int getNumberOfOptimisticLockBindings() {
        final List<ColumnValueBinding> bindings = this.getOptimisticLockBindings();
        return (bindings == null) ? 0 : bindings.size();
    }
    
    void forEachOptimisticLockBinding(final BiConsumer<Integer, ColumnValueBinding> p0);
    
    void forEachValueBinding(final BiConsumer<Integer, ColumnValueBinding> p0);
}
