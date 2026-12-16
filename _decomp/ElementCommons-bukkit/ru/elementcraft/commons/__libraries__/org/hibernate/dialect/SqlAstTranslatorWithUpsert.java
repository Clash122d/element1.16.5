// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnValueBinding;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.jdbc.DeleteOrUpsertOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.mutation.EntityTableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBinder;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.jdbc.UpsertOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.OptionalTableUpdate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.Statement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.AbstractSqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperation;

public class SqlAstTranslatorWithUpsert<T extends JdbcOperation> extends AbstractSqlAstTranslator<T>
{
    protected SqlAstTranslatorWithUpsert(final SessionFactoryImplementor sessionFactory, final Statement statement) {
        super(sessionFactory, statement);
    }
    
    public MutationOperation createMergeOperation(final OptionalTableUpdate optionalTableUpdate) {
        this.renderUpsertStatement(optionalTableUpdate);
        final UpsertOperation upsertOperation = new UpsertOperation(optionalTableUpdate.getMutatingTable().getTableMapping(), optionalTableUpdate.getMutationTarget(), this.getSql(), this.getParameterBinders());
        return new DeleteOrUpsertOperation(optionalTableUpdate.getMutationTarget(), (EntityTableMapping)optionalTableUpdate.getMutatingTable().getTableMapping(), upsertOperation, optionalTableUpdate);
    }
    
    protected void renderUpsertStatement(final OptionalTableUpdate optionalTableUpdate) {
        this.renderMergeInto(optionalTableUpdate);
        this.appendSql(" ");
        this.renderMergeUsing(optionalTableUpdate);
        this.appendSql(" ");
        this.renderMergeOn(optionalTableUpdate);
        this.appendSql(" ");
        this.renderMergeInsert(optionalTableUpdate);
        this.appendSql(" ");
        this.renderMergeUpdate(optionalTableUpdate);
    }
    
    protected void renderMergeInto(final OptionalTableUpdate optionalTableUpdate) {
        this.appendSql("merge into ");
        this.renderMergeTarget(optionalTableUpdate);
    }
    
    private void renderMergeTarget(final OptionalTableUpdate optionalTableUpdate) {
        this.appendSql(optionalTableUpdate.getMutatingTable().getTableName());
        this.renderMergeTargetAlias();
    }
    
    protected void renderMergeTargetAlias() {
        this.appendSql(" as t");
    }
    
    protected void renderMergeUsing(final OptionalTableUpdate optionalTableUpdate) {
        this.appendSql("using ");
        this.renderMergeSource(optionalTableUpdate);
    }
    
    protected boolean wrapMergeSourceExpression() {
        return true;
    }
    
    protected void renderMergeSource(final OptionalTableUpdate optionalTableUpdate) {
        if (this.wrapMergeSourceExpression()) {
            this.appendSql(" (");
        }
        final List<ColumnValueBinding> valueBindings = optionalTableUpdate.getValueBindings();
        final List<ColumnValueBinding> keyBindings = optionalTableUpdate.getKeyBindings();
        final StringBuilder columnList = new StringBuilder();
        this.appendSql(" values (");
        for (int i = 0; i < keyBindings.size(); ++i) {
            final ColumnValueBinding keyBinding = keyBindings.get(i);
            if (i > 0) {
                this.appendSql(", ");
                columnList.append(", ");
            }
            columnList.append(keyBinding.getColumnReference().getColumnExpression());
            this.renderCasted(keyBinding.getValueExpression());
        }
        for (int i = 0; i < valueBindings.size(); ++i) {
            this.appendSql(", ");
            columnList.append(", ");
            final ColumnValueBinding valueBinding = valueBindings.get(i);
            columnList.append(valueBinding.getColumnReference().getColumnExpression());
            this.renderCasted(valueBinding.getValueExpression());
        }
        this.appendSql(") ");
        if (this.wrapMergeSourceExpression()) {
            this.appendSql(") ");
        }
        this.renderMergeSourceAlias();
        this.appendSql("(");
        this.appendSql(columnList.toString());
        this.appendSql(")");
    }
    
    protected void renderMergeSourceAlias() {
        this.appendSql(" as s");
    }
    
    protected void renderMergeOn(final OptionalTableUpdate optionalTableUpdate) {
        this.appendSql("on (");
        final List<ColumnValueBinding> keyBindings = optionalTableUpdate.getKeyBindings();
        for (int i = 0; i < keyBindings.size(); ++i) {
            final ColumnValueBinding keyBinding = keyBindings.get(i);
            if (i > 0) {
                this.appendSql(" and ");
            }
            keyBinding.getColumnReference().appendReadExpression(this, "t");
            this.appendSql("=");
            keyBinding.getColumnReference().appendReadExpression(this, "s");
        }
        this.appendSql(")");
    }
    
    protected void renderMergeInsert(final OptionalTableUpdate optionalTableUpdate) {
        final List<ColumnValueBinding> valueBindings = optionalTableUpdate.getValueBindings();
        final List<ColumnValueBinding> keyBindings = optionalTableUpdate.getKeyBindings();
        final StringBuilder valuesList = new StringBuilder();
        this.appendSql("when not matched then insert (");
        for (int i = 0; i < keyBindings.size(); ++i) {
            if (i > 0) {
                this.appendSql(", ");
                valuesList.append(", ");
            }
            final ColumnValueBinding keyBinding = keyBindings.get(i);
            this.appendSql(keyBinding.getColumnReference().getColumnExpression());
            final ColumnReference columnReference = keyBinding.getColumnReference();
            final String qualifier = "s";
            final StringBuilder obj = valuesList;
            Objects.requireNonNull(obj);
            columnReference.appendReadExpression(qualifier, obj::append);
        }
        for (int i = 0; i < valueBindings.size(); ++i) {
            this.appendSql(", ");
            valuesList.append(", ");
            final ColumnValueBinding valueBinding = valueBindings.get(i);
            this.appendSql(valueBinding.getColumnReference().getColumnExpression());
            final ColumnReference columnReference2 = valueBinding.getColumnReference();
            final String qualifier2 = "s";
            final StringBuilder obj2 = valuesList;
            Objects.requireNonNull(obj2);
            columnReference2.appendReadExpression(qualifier2, obj2::append);
        }
        this.appendSql(") values (");
        this.appendSql(valuesList.toString());
        this.appendSql(")");
    }
    
    protected void renderMergeUpdate(final OptionalTableUpdate optionalTableUpdate) {
        final List<ColumnValueBinding> valueBindings = optionalTableUpdate.getValueBindings();
        final List<ColumnValueBinding> optimisticLockBindings = optionalTableUpdate.getOptimisticLockBindings();
        this.appendSql(" when matched then update set ");
        for (int i = 0; i < valueBindings.size(); ++i) {
            final ColumnValueBinding binding = valueBindings.get(i);
            if (i > 0) {
                this.appendSql(", ");
            }
            binding.getColumnReference().appendColumnForWrite(this, "t");
            this.appendSql("=");
            binding.getColumnReference().appendColumnForWrite(this, "s");
        }
        this.renderMatchedWhere(optimisticLockBindings);
    }
    
    private void renderMatchedWhere(final List<ColumnValueBinding> optimisticLockBindings) {
        if (!optimisticLockBindings.isEmpty()) {
            this.appendSql(" where ");
            for (int i = 0; i < optimisticLockBindings.size(); ++i) {
                final ColumnValueBinding binding = optimisticLockBindings.get(i);
                if (i > 0) {
                    this.appendSql(" and ");
                }
                binding.getColumnReference().appendColumnForWrite(this, "t");
                this.appendSql("=");
                binding.getValueExpression().accept(this);
            }
        }
    }
}
