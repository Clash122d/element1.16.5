// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.AbstractTableMutation;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnValueParameter;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnValueBinding;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.MutatingTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.Expectation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.jdbc.JdbcMutationOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.AbstractTableUpdate;

public class TableUpdateStandard extends AbstractTableUpdate<JdbcMutationOperation>
{
    private final String whereFragment;
    private final Expectation expectation;
    private final List<ColumnReference> returningColumns;
    
    public TableUpdateStandard(final MutatingTableReference mutatingTable, final MutationTarget<?> mutationTarget, final String sqlComment, final List<ColumnValueBinding> valueBindings, final List<ColumnValueBinding> keyRestrictionBindings, final List<ColumnValueBinding> optLockRestrictionBindings) {
        this(mutatingTable, mutationTarget, sqlComment, valueBindings, keyRestrictionBindings, optLockRestrictionBindings, null, null, Collections.emptyList());
    }
    
    public TableUpdateStandard(final MutatingTableReference mutatingTable, final MutationTarget<?> mutationTarget, final String sqlComment, final List<ColumnValueBinding> valueBindings, final List<ColumnValueBinding> keyRestrictionBindings, final List<ColumnValueBinding> optLockRestrictionBindings, final String whereFragment, final Expectation expectation, final List<ColumnReference> returningColumns) {
        super(mutatingTable, mutationTarget, sqlComment, valueBindings, keyRestrictionBindings, optLockRestrictionBindings);
        this.whereFragment = whereFragment;
        this.expectation = expectation;
        this.returningColumns = returningColumns;
    }
    
    public TableUpdateStandard(final MutatingTableReference tableReference, final MutationTarget<?> mutationTarget, final String sqlComment, final List<ColumnValueBinding> valueBindings, final List<ColumnValueBinding> keyRestrictionBindings, final List<ColumnValueBinding> optLockRestrictionBindings, final List<ColumnValueParameter> parameters) {
        this(tableReference, mutationTarget, sqlComment, valueBindings, keyRestrictionBindings, optLockRestrictionBindings, parameters, null, null);
    }
    
    public TableUpdateStandard(final MutatingTableReference tableReference, final MutationTarget<?> mutationTarget, final String sqlComment, final List<ColumnValueBinding> valueBindings, final List<ColumnValueBinding> keyRestrictionBindings, final List<ColumnValueBinding> optLockRestrictionBindings, final List<ColumnValueParameter> parameters, final String whereFragment, final Expectation expectation) {
        super(tableReference, mutationTarget, sqlComment, valueBindings, keyRestrictionBindings, optLockRestrictionBindings, parameters);
        this.whereFragment = whereFragment;
        this.expectation = expectation;
        this.returningColumns = Collections.emptyList();
    }
    
    @Override
    public boolean isCustomSql() {
        return false;
    }
    
    @Override
    public boolean isCallable() {
        return false;
    }
    
    public String getWhereFragment() {
        return this.whereFragment;
    }
    
    @Override
    public void accept(final SqlAstWalker walker) {
        walker.visitStandardTableUpdate(this);
    }
    
    @Override
    public Expectation getExpectation() {
        if (this.expectation != null) {
            return this.expectation;
        }
        return super.getExpectation();
    }
    
    @Override
    public List<ColumnReference> getReturningColumns() {
        return this.returningColumns;
    }
    
    @Override
    public void forEachReturningColumn(final BiConsumer<Integer, ColumnReference> consumer) {
        AbstractTableMutation.forEachThing(this.returningColumns, consumer);
    }
}
