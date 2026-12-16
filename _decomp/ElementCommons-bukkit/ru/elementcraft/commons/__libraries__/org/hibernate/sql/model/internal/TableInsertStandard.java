// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.AbstractTableMutation;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnValueParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnValueBinding;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.MutatingTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.AbstractTableInsert;

public class TableInsertStandard extends AbstractTableInsert
{
    private final List<ColumnReference> returningColumns;
    
    public TableInsertStandard(final MutatingTableReference mutatingTable, final MutationTarget<?> mutationTarget, final List<ColumnValueBinding> valueBindings, final List<ColumnReference> returningColumns, final List<ColumnValueParameter> parameters) {
        super(mutatingTable, mutationTarget, parameters, valueBindings);
        this.returningColumns = returningColumns;
    }
    
    @Override
    public boolean isCustomSql() {
        return false;
    }
    
    @Override
    public List<ColumnReference> getReturningColumns() {
        return this.returningColumns;
    }
    
    @Override
    public void forEachReturningColumn(final BiConsumer<Integer, ColumnReference> consumer) {
        AbstractTableMutation.forEachThing(this.returningColumns, consumer);
    }
    
    @Override
    public boolean isCallable() {
        return false;
    }
    
    @Override
    public void accept(final SqlAstWalker walker) {
        walker.visitStandardTableInsert(this);
    }
}
