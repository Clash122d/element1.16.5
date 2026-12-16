// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder;

import java.util.Collection;
import java.util.ArrayList;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnValueBinding;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.ParameterUsage;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.TableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnValueParameterList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.MutatingTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.TableMutation;

public abstract class AbstractTableMutationBuilder<M extends TableMutation<?>> implements TableMutationBuilder<M>
{
    private final SessionFactoryImplementor sessionFactory;
    private final MutationType mutationType;
    private final MutationTarget<?> mutationTarget;
    private final MutatingTableReference mutatingTable;
    private final ColumnValueParameterList parameters;
    
    public AbstractTableMutationBuilder(final MutationType mutationType, final MutationTarget<?> mutationTarget, final TableMapping table, final SessionFactoryImplementor sessionFactory) {
        this(mutationType, mutationTarget, new MutatingTableReference(table), sessionFactory);
    }
    
    public AbstractTableMutationBuilder(final MutationType mutationType, final MutationTarget<?> mutationTarget, final MutatingTableReference mutatingTable, final SessionFactoryImplementor sessionFactory) {
        this.mutationType = mutationType;
        this.mutationTarget = mutationTarget;
        this.sessionFactory = sessionFactory;
        this.mutatingTable = mutatingTable;
        this.parameters = new ColumnValueParameterList(mutatingTable, null, 0);
    }
    
    protected MutationTarget<?> getMutationTarget() {
        return this.mutationTarget;
    }
    
    @Override
    public MutatingTableReference getMutatingTable() {
        return this.mutatingTable;
    }
    
    protected ColumnValueParameterList getParameters() {
        return this.parameters;
    }
    
    protected SessionFactoryImplementor getSessionFactory() {
        return this.sessionFactory;
    }
    
    protected JdbcServices getJdbcServices() {
        return this.sessionFactory.getJdbcServices();
    }
    
    protected void addColumn(final String columnName, final String columnWriteFragment, final JdbcMapping jdbcMapping, final List<ColumnValueBinding> list) {
        final ColumnValueBinding valueBinding = this.createValueBinding(columnName, columnWriteFragment, jdbcMapping);
        list.add(valueBinding);
    }
    
    protected void addColumn(final String columnName, final String columnWriteFragment, final JdbcMapping jdbcMapping, final ParameterUsage parameterUsage, final List<ColumnValueBinding> list) {
        final ColumnValueBinding valueBinding = this.createValueBinding(columnName, columnWriteFragment, jdbcMapping, parameterUsage);
        list.add(valueBinding);
    }
    
    protected ColumnValueBinding createValueBinding(final String columnName, final String columnWriteFragment, final JdbcMapping jdbcMapping) {
        return this.createValueBinding(columnName, columnWriteFragment, jdbcMapping, ParameterUsage.SET);
    }
    
    protected ColumnValueBinding createValueBinding(final String columnName, final String customWriteExpression, final JdbcMapping jdbcMapping, final ParameterUsage parameterUsage) {
        final MutatingTableReference mutatingTable = this.getMutatingTable();
        final ColumnValueParameterList parameters = this.parameters;
        Objects.requireNonNull(parameters);
        return ColumnValueBindingBuilder.createValueBinding(columnName, customWriteExpression, jdbcMapping, mutatingTable, parameterUsage, parameters::apply);
    }
    
    @SafeVarargs
    protected final <T> List<T> combine(final List<T> list1, final List<T>... additionalLists) {
        final ArrayList<T> combined = (list1 == null) ? new ArrayList<T>() : new ArrayList<T>((Collection<? extends T>)list1);
        if (additionalLists != null) {
            for (int i = 0; i < additionalLists.length; ++i) {
                if (additionalLists[i] != null) {
                    combined.addAll((Collection<? extends T>)additionalLists[i]);
                }
            }
        }
        return combined;
    }
    
    @Override
    public String toString() {
        return "TableMutationBuilder( " + this.mutationType + " - `" + this.mutatingTable.getTableName() + "`)";
    }
}
