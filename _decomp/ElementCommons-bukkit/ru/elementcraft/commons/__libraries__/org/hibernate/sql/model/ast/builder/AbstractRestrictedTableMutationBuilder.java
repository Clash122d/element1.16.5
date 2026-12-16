// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.MutatingTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.ParameterUsage;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.TableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnValueBindingList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.RestrictedTableMutation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperation;

public abstract class AbstractRestrictedTableMutationBuilder<O extends MutationOperation, M extends RestrictedTableMutation<O>> extends AbstractTableMutationBuilder<M> implements RestrictedTableMutationBuilder<O, M>
{
    private final ColumnValueBindingList keyRestrictionBindings;
    private final ColumnValueBindingList optimisticLockBindings;
    
    public AbstractRestrictedTableMutationBuilder(final MutationType mutationType, final MutationTarget<?> mutationTarget, final TableMapping table, final SessionFactoryImplementor sessionFactory) {
        super(mutationType, mutationTarget, table, sessionFactory);
        this.keyRestrictionBindings = new ColumnValueBindingList(this.getMutatingTable(), this.getParameters(), ParameterUsage.RESTRICT);
        this.optimisticLockBindings = new ColumnValueBindingList(this.getMutatingTable(), this.getParameters(), ParameterUsage.RESTRICT);
    }
    
    public AbstractRestrictedTableMutationBuilder(final MutationType mutationType, final MutationTarget<?> mutationTarget, final MutatingTableReference tableReference, final SessionFactoryImplementor sessionFactory) {
        super(mutationType, mutationTarget, tableReference, sessionFactory);
        this.keyRestrictionBindings = new ColumnValueBindingList(this.getMutatingTable(), this.getParameters(), ParameterUsage.RESTRICT);
        this.optimisticLockBindings = new ColumnValueBindingList(this.getMutatingTable(), this.getParameters(), ParameterUsage.RESTRICT);
    }
    
    @Override
    public ColumnValueBindingList getKeyRestrictionBindings() {
        return this.keyRestrictionBindings;
    }
    
    @Override
    public ColumnValueBindingList getOptimisticLockBindings() {
        return this.optimisticLockBindings;
    }
    
    @Override
    public void addKeyRestriction(final String columnName, final String columnWriteFragment, final JdbcMapping jdbcMapping) {
        this.keyRestrictionBindings.addRestriction(columnName, columnWriteFragment, jdbcMapping);
    }
    
    @Override
    public void addNullOptimisticLockRestriction(final SelectableMapping column) {
        this.optimisticLockBindings.addNullRestriction(column);
    }
    
    @Override
    public void addOptimisticLockRestriction(final String columnName, final String columnWriteFragment, final JdbcMapping jdbcMapping) {
        this.optimisticLockBindings.addRestriction(columnName, columnWriteFragment, jdbcMapping);
    }
    
    @Override
    public void addLiteralRestriction(final String columnName, final String sqlLiteralText, final JdbcMapping jdbcMapping) {
        this.keyRestrictionBindings.addRestriction(columnName, sqlLiteralText, jdbcMapping);
    }
    
    @Override
    public void setWhere(final String fragment) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void addWhereFragment(final String fragment) {
        throw new UnsupportedOperationException();
    }
}
