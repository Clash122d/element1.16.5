// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.TableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslatorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.internal.MutationQueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.jdbc.JdbcMutationOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ValuesAnalysis;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperation;

public abstract class AbstractTableMutation<O extends MutationOperation> implements TableMutation<O>
{
    private final MutatingTableReference mutatingTable;
    private final MutationTarget<?> mutationTarget;
    private final String sqlComment;
    private final List<ColumnValueParameter> parameters;
    
    public AbstractTableMutation(final MutatingTableReference mutatingTable, final MutationTarget<?> mutationTarget, final String sqlComment, final List<ColumnValueParameter> parameters) {
        this.mutatingTable = mutatingTable;
        this.mutationTarget = mutationTarget;
        this.sqlComment = sqlComment;
        this.parameters = parameters;
    }
    
    @Override
    public String toString() {
        final String type = this.isCustomSql() ? "custom-sql" : "generated";
        return this.getLoggableName() + "(" + this.getMutationTarget().getRolePath() + " : " + type;
    }
    
    public boolean isCustomSql() {
        return this instanceof CustomSqlMutation;
    }
    
    protected abstract String getLoggableName();
    
    @Override
    public MutatingTableReference getMutatingTable() {
        return this.mutatingTable;
    }
    
    public MutationTarget<?> getMutationTarget() {
        return this.mutationTarget;
    }
    
    @Override
    public String getMutationComment() {
        return this.sqlComment;
    }
    
    @Override
    public List<ColumnValueParameter> getParameters() {
        return this.parameters;
    }
    
    @Override
    public void forEachParameter(final Consumer<ColumnValueParameter> consumer) {
        if (this.parameters == null) {
            return;
        }
        for (int i = 0; i < this.parameters.size(); ++i) {
            consumer.accept(this.parameters.get(i));
        }
    }
    
    protected static <T> void forEachThing(final List<T> list, final BiConsumer<Integer, T> action) {
        if (list == null) {
            return;
        }
        for (int i = 0; i < list.size(); ++i) {
            action.accept(i, list.get(i));
        }
    }
    
    @Override
    public O createMutationOperation(final ValuesAnalysis valuesAnalysis, final SessionFactoryImplementor factory) {
        final SqlAstTranslatorFactory sqlAstTranslatorFactory = factory.getJdbcServices().getJdbcEnvironment().getSqlAstTranslatorFactory();
        final SqlAstTranslator<JdbcMutationOperation> translator = sqlAstTranslatorFactory.buildModelMutationTranslator((TableMutation<JdbcMutationOperation>)this, factory);
        return (O)translator.translate(null, MutationQueryOptions.INSTANCE);
    }
    
    @Override
    public final O createMutationOperation(final String sql, final List<JdbcParameterBinder> parameterBinders) {
        return this.createMutationOperation(this.getMutatingTable().getTableMapping(), sql, parameterBinders);
    }
    
    protected abstract O createMutationOperation(final TableMapping p0, final String p1, final List<JdbcParameterBinder> p2);
}
