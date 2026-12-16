// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert;

import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.MutationStatement;

public interface InsertStatement extends MutationStatement
{
    List<ColumnReference> getTargetColumns();
    
    default int getNumberOfTargetColumns() {
        return this.getTargetColumns().size();
    }
    
    void forEachTargetColumn(final BiConsumer<Integer, ColumnReference> p0);
}
