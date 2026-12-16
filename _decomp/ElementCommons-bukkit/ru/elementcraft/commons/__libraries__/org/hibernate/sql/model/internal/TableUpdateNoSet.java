// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal;

import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnValueParameter;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnValueBinding;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.Expectations;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.Expectation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.jdbc.JdbcMutationOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.TableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import java.util.List;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.MutatingTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.TableUpdate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.AbstractRestrictedTableMutation;

public class TableUpdateNoSet extends AbstractRestrictedTableMutation<MutationOperation> implements TableUpdate<MutationOperation>
{
    public TableUpdateNoSet(final MutatingTableReference mutatingTable, final MutationTarget<?> mutationTarget) {
        super(mutatingTable, mutationTarget, "no-op", Collections.emptyList(), Collections.emptyList(), Collections.emptyList());
    }
    
    @Override
    protected String getLoggableName() {
        return "TableUpdateNoSet";
    }
    
    @Override
    public boolean isCustomSql() {
        return false;
    }
    
    @Override
    public void accept(final SqlAstWalker walker) {
    }
    
    @Override
    protected JdbcMutationOperation createMutationOperation(final TableMapping tableDetails, final String sql, final List<JdbcParameterBinder> effectiveBinders) {
        return null;
    }
    
    @Override
    public Expectation getExpectation() {
        return Expectations.NONE;
    }
    
    @Override
    public boolean isCallable() {
        return false;
    }
    
    @Override
    public List<ColumnValueBinding> getValueBindings() {
        return Collections.emptyList();
    }
    
    @Override
    public void forEachParameter(final Consumer<ColumnValueParameter> consumer) {
    }
    
    @Override
    public List<ColumnReference> getReturningColumns() {
        return Collections.emptyList();
    }
    
    @Override
    public void forEachReturningColumn(final BiConsumer<Integer, ColumnReference> consumer) {
    }
}
