// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.TableMutation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.TableDeleteStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnValueParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnValueBinding;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.TableDeleteCustomSql;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.MutatingTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.TableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.TableDelete;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.jdbc.JdbcDeleteMutation;

public class TableDeleteBuilderStandard extends AbstractRestrictedTableMutationBuilder<JdbcDeleteMutation, TableDelete> implements TableDeleteBuilder
{
    private final boolean isCustomSql;
    private String sqlComment;
    private final String whereFragment;
    
    public TableDeleteBuilderStandard(final MutationTarget<?> mutationTarget, final TableMapping table, final SessionFactoryImplementor sessionFactory) {
        this(mutationTarget, new MutatingTableReference(table), sessionFactory, null);
    }
    
    public TableDeleteBuilderStandard(final MutationTarget<?> mutationTarget, final MutatingTableReference tableReference, final SessionFactoryImplementor sessionFactory) {
        this(mutationTarget, tableReference, sessionFactory, null);
    }
    
    public TableDeleteBuilderStandard(final MutationTarget<?> mutationTarget, final MutatingTableReference tableReference, final SessionFactoryImplementor sessionFactory, final String whereFragment) {
        super(MutationType.DELETE, mutationTarget, tableReference, sessionFactory);
        this.isCustomSql = (tableReference.getTableMapping().getDeleteDetails().getCustomSql() != null);
        this.sqlComment = "delete for " + mutationTarget.getRolePath();
        this.whereFragment = whereFragment;
    }
    
    public String getSqlComment() {
        return this.sqlComment;
    }
    
    public void setSqlComment(final String sqlComment) {
        this.sqlComment = sqlComment;
    }
    
    public String getWhereFragment() {
        return this.whereFragment;
    }
    
    @Override
    public void setWhere(final String fragment) {
        if (this.isCustomSql && fragment != null) {
            throw new HibernateException("Invalid attempt to apply where-restriction on top of custom sql-delete mapping : " + this.getMutationTarget().getNavigableRole().getFullPath());
        }
    }
    
    @Override
    public void addWhereFragment(final String fragment) {
        if (this.isCustomSql && fragment != null) {
            throw new HibernateException("Invalid attempt to apply where-filter on top of custom sql-delete mapping : " + this.getMutationTarget().getNavigableRole().getFullPath());
        }
    }
    
    @Override
    public TableDelete buildMutation() {
        if (this.isCustomSql) {
            return new TableDeleteCustomSql(this.getMutatingTable(), this.getMutationTarget(), this.sqlComment, this.getKeyRestrictionBindings(), this.getOptimisticLockBindings(), this.getParameters());
        }
        return new TableDeleteStandard(this.getMutatingTable(), this.getMutationTarget(), this.sqlComment, this.getKeyRestrictionBindings(), this.getOptimisticLockBindings(), this.getParameters(), this.whereFragment);
    }
}
