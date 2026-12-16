// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.MutatingTableReference;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.TableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnValueBinding;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.RestrictedTableMutation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperation;

public abstract class AbstractTableUpdateBuilder<O extends MutationOperation> extends AbstractRestrictedTableMutationBuilder<O, RestrictedTableMutation<O>> implements TableUpdateBuilder<O>
{
    private final List<ColumnValueBinding> keyBindings;
    private final List<ColumnValueBinding> valueBindings;
    private List<ColumnValueBinding> lobValueBindings;
    private String sqlComment;
    
    public AbstractTableUpdateBuilder(final MutationTarget<?> mutationTarget, final TableMapping tableMapping, final SessionFactoryImplementor sessionFactory) {
        super(MutationType.UPDATE, mutationTarget, tableMapping, sessionFactory);
        this.keyBindings = new ArrayList<ColumnValueBinding>();
        this.valueBindings = new ArrayList<ColumnValueBinding>();
        this.sqlComment = "update for " + mutationTarget.getRolePath();
    }
    
    public AbstractTableUpdateBuilder(final MutationTarget<?> mutationTarget, final MutatingTableReference tableReference, final SessionFactoryImplementor sessionFactory) {
        super(MutationType.UPDATE, mutationTarget, tableReference, sessionFactory);
        this.keyBindings = new ArrayList<ColumnValueBinding>();
        this.valueBindings = new ArrayList<ColumnValueBinding>();
    }
    
    public String getSqlComment() {
        return this.sqlComment;
    }
    
    public void setSqlComment(final String sqlComment) {
        this.sqlComment = sqlComment;
    }
    
    protected List<ColumnValueBinding> getKeyBindings() {
        return this.keyBindings;
    }
    
    protected List<ColumnValueBinding> getValueBindings() {
        return this.valueBindings;
    }
    
    protected List<ColumnValueBinding> getLobValueBindings() {
        return this.lobValueBindings;
    }
    
    @Override
    public void addValueColumn(final String columnName, final String columnWriteFragment, final JdbcMapping jdbcMapping, final boolean isLob) {
        final ColumnValueBinding valueBinding = this.createValueBinding(columnName, columnWriteFragment, jdbcMapping);
        if (isLob && this.getJdbcServices().getDialect().forceLobAsLastValue()) {
            if (this.lobValueBindings == null) {
                this.lobValueBindings = new ArrayList<ColumnValueBinding>();
            }
            this.lobValueBindings.add(valueBinding);
        }
        else {
            this.valueBindings.add(valueBinding);
        }
    }
    
    @Override
    public void addKeyColumn(final String columnName, final String columnWriteFragment, final JdbcMapping jdbcMapping) {
        this.addColumn(columnName, columnWriteFragment, jdbcMapping, this.keyBindings);
    }
}
