// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update;

import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import java.util.List;

public interface Assignable
{
    List<ColumnReference> getColumnReferences();
    
    default void visitColumnReferences(final Consumer<ColumnReference> columnReferenceConsumer) {
        this.getColumnReferences().forEach(columnReferenceConsumer);
    }
}
