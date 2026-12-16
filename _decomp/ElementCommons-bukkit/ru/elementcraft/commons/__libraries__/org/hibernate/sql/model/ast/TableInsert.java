// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import java.util.function.BiConsumer;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.jdbc.JdbcInsertMutation;

public interface TableInsert extends TableMutation<JdbcInsertMutation>
{
    List<ColumnValueBinding> getValueBindings();
    
    default int getNumberOfValueBindings() {
        return this.getValueBindings().size();
    }
    
    void forEachValueBinding(final BiConsumer<Integer, ColumnValueBinding> p0);
    
    List<ColumnReference> getReturningColumns();
    
    default int getNumberOfReturningColumns() {
        final List<ColumnReference> returningColumns = this.getReturningColumns();
        return CollectionHelper.size(returningColumns);
    }
    
    void forEachReturningColumn(final BiConsumer<Integer, ColumnReference> p0);
}
