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
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.TableInsert;

public abstract class AbstractTableInsertBuilder extends AbstractTableMutationBuilder<TableInsert> implements TableInsertBuilder
{
    private final List<ColumnValueBinding> keyBindingList;
    private final List<ColumnValueBinding> valueBindingList;
    private List<ColumnValueBinding> lobValueBindingList;
    private String sqlComment;
    
    public AbstractTableInsertBuilder(final MutationTarget<?> mutationTarget, final TableMapping table, final SessionFactoryImplementor sessionFactory) {
        super(MutationType.INSERT, mutationTarget, table, sessionFactory);
        this.keyBindingList = new ArrayList<ColumnValueBinding>();
        this.valueBindingList = new ArrayList<ColumnValueBinding>();
        this.sqlComment = "insert for " + mutationTarget.getRolePath();
    }
    
    public AbstractTableInsertBuilder(final MutationTarget<?> mutationTarget, final MutatingTableReference tableReference, final SessionFactoryImplementor sessionFactory) {
        super(MutationType.INSERT, mutationTarget, tableReference, sessionFactory);
        this.keyBindingList = new ArrayList<ColumnValueBinding>();
        this.valueBindingList = new ArrayList<ColumnValueBinding>();
        this.sqlComment = "insert for " + mutationTarget.getRolePath();
    }
    
    public String getSqlComment() {
        return this.sqlComment;
    }
    
    public void setSqlComment(final String sqlComment) {
        this.sqlComment = sqlComment;
    }
    
    protected List<ColumnValueBinding> getKeyBindingList() {
        return this.keyBindingList;
    }
    
    protected List<ColumnValueBinding> getValueBindingList() {
        return this.valueBindingList;
    }
    
    protected List<ColumnValueBinding> getLobValueBindingList() {
        return this.lobValueBindingList;
    }
    
    @Override
    public void addValueColumn(final String columnName, final String columnWriteFragment, final JdbcMapping jdbcMapping, final boolean isLob) {
        final ColumnValueBinding valueBinding = this.createValueBinding(columnName, columnWriteFragment, jdbcMapping);
        if (isLob && this.getJdbcServices().getDialect().forceLobAsLastValue()) {
            if (this.lobValueBindingList == null) {
                this.lobValueBindingList = new ArrayList<ColumnValueBinding>();
            }
            this.lobValueBindingList.add(valueBinding);
        }
        else {
            this.valueBindingList.add(valueBinding);
        }
    }
    
    @Override
    public void addKeyColumn(final String columnName, final String columnWriteFragment, final JdbcMapping jdbcMapping) {
        this.addColumn(columnName, columnWriteFragment, jdbcMapping, this.keyBindingList);
    }
}
