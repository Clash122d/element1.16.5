// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.EmptyScrollableResults;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.ScrollableResultsImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.ScrollMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.ListResultsConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.RowTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.SqmJdbcExecutionContextAdapter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQuerySelect;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcParameterBindingsImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBinder;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBindings;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.ResultsConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.DomainQueryExecutionContext;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultSetMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMappingProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.spi.ParameterOccurrence;
import java.util.List;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.spi.NativeSelectQueryPlan;

public class NativeSelectQueryPlanImpl<R> implements NativeSelectQueryPlan<R>
{
    private final String sql;
    private final Set<String> affectedTableNames;
    private final List<ParameterOccurrence> parameterList;
    private final JdbcValuesMappingProducer resultSetMapping;
    
    public NativeSelectQueryPlanImpl(final String sql, Set<String> affectedTableNames, final List<ParameterOccurrence> parameterList, final ResultSetMapping resultSetMapping, final SessionFactoryImplementor sessionFactory) {
        final ResultSetMappingProcessor processor = new ResultSetMappingProcessor(resultSetMapping, sessionFactory);
        final SQLQueryParser parser = new SQLQueryParser(sql, processor.process(), sessionFactory);
        this.sql = parser.process();
        this.parameterList = parameterList;
        this.resultSetMapping = processor.generateResultMapping(parser.queryHasAliases());
        if (affectedTableNames == null) {
            affectedTableNames = new HashSet<String>();
        }
        if (resultSetMapping != null) {
            resultSetMapping.addAffectedTableNames(affectedTableNames, sessionFactory);
        }
        this.affectedTableNames = affectedTableNames;
    }
    
    @Override
    public <T> T executeQuery(final DomainQueryExecutionContext executionContext, final ResultsConsumer<T, R> resultsConsumer) {
        final QueryParameterBindings queryParameterBindings = executionContext.getQueryParameterBindings();
        List<JdbcParameterBinder> jdbcParameterBinders;
        JdbcParameterBindings jdbcParameterBindings;
        if (this.parameterList == null || this.parameterList.isEmpty()) {
            jdbcParameterBinders = Collections.emptyList();
            jdbcParameterBindings = JdbcParameterBindings.NO_BINDINGS;
        }
        else {
            jdbcParameterBinders = new ArrayList<JdbcParameterBinder>(this.parameterList.size());
            jdbcParameterBindings = new JdbcParameterBindingsImpl(queryParameterBindings, this.parameterList, jdbcParameterBinders, executionContext.getSession().getFactory());
        }
        final JdbcOperationQuerySelect jdbcSelect = new JdbcOperationQuerySelect(this.sql, jdbcParameterBinders, this.resultSetMapping, this.affectedTableNames);
        return executionContext.getSession().getJdbcServices().getJdbcSelectExecutor().executeQuery(jdbcSelect, jdbcParameterBindings, SqmJdbcExecutionContextAdapter.usingLockingAndPaging(executionContext), null, null, -1, resultsConsumer);
    }
    
    @Override
    public List<R> performList(final DomainQueryExecutionContext executionContext) {
        final QueryOptions queryOptions = executionContext.getQueryOptions();
        if (queryOptions.getEffectiveLimit().getMaxRowsJpa() == 0) {
            return Collections.emptyList();
        }
        final QueryParameterBindings queryParameterBindings = executionContext.getQueryParameterBindings();
        List<JdbcParameterBinder> jdbcParameterBinders;
        JdbcParameterBindings jdbcParameterBindings;
        if (this.parameterList == null || this.parameterList.isEmpty()) {
            jdbcParameterBinders = Collections.emptyList();
            jdbcParameterBindings = JdbcParameterBindings.NO_BINDINGS;
        }
        else {
            jdbcParameterBinders = new ArrayList<JdbcParameterBinder>(this.parameterList.size());
            jdbcParameterBindings = new JdbcParameterBindingsImpl(queryParameterBindings, this.parameterList, jdbcParameterBinders, executionContext.getSession().getFactory());
        }
        final JdbcOperationQuerySelect jdbcSelect = new JdbcOperationQuerySelect(this.sql, jdbcParameterBinders, this.resultSetMapping, this.affectedTableNames);
        executionContext.getSession().autoFlushIfRequired(jdbcSelect.getAffectedTableNames());
        return executionContext.getSession().getJdbcServices().getJdbcSelectExecutor().list(jdbcSelect, jdbcParameterBindings, SqmJdbcExecutionContextAdapter.usingLockingAndPaging(executionContext), (RowTransformer<R>)null, (queryOptions.getUniqueSemantic() == null) ? ListResultsConsumer.UniqueSemantic.NEVER : queryOptions.getUniqueSemantic());
    }
    
    @Override
    public ScrollableResultsImplementor<R> performScroll(final ScrollMode scrollMode, final DomainQueryExecutionContext executionContext) {
        if (executionContext.getQueryOptions().getEffectiveLimit().getMaxRowsJpa() == 0) {
            return EmptyScrollableResults.INSTANCE;
        }
        final QueryParameterBindings queryParameterBindings = executionContext.getQueryParameterBindings();
        List<JdbcParameterBinder> jdbcParameterBinders;
        JdbcParameterBindings jdbcParameterBindings;
        if (this.parameterList == null || this.parameterList.isEmpty()) {
            jdbcParameterBinders = Collections.emptyList();
            jdbcParameterBindings = JdbcParameterBindings.NO_BINDINGS;
        }
        else {
            jdbcParameterBinders = new ArrayList<JdbcParameterBinder>(this.parameterList.size());
            jdbcParameterBindings = new JdbcParameterBindingsImpl(queryParameterBindings, this.parameterList, jdbcParameterBinders, executionContext.getSession().getFactory());
        }
        final JdbcOperationQuerySelect jdbcSelect = new JdbcOperationQuerySelect(this.sql, jdbcParameterBinders, this.resultSetMapping, this.affectedTableNames);
        executionContext.getSession().autoFlushIfRequired(jdbcSelect.getAffectedTableNames());
        return executionContext.getSession().getJdbcServices().getJdbcSelectExecutor().scroll(jdbcSelect, scrollMode, jdbcParameterBindings, SqmJdbcExecutionContextAdapter.usingLockingAndPaging(executionContext), (RowTransformer<R>)null, -1);
    }
}
