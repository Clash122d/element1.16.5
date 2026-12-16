// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.RowTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.ListResultsConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.RowTransformerArrayImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.BaseExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcParameterBindingsImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.JdbcParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslatorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlExpressionResolver;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.ComparisonPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.ComparisonOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcParameterImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SqlExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.QueryLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.StandardBasicTypes;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBase;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.FromClauseAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.internal.ImmutableFetchList;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.FromClauseIndex;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBaseManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QuerySpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParametersList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQuerySelect;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;

class DatabaseSnapshotExecutor
{
    private static final Logger log;
    private final EntityMappingType entityDescriptor;
    private final JdbcOperationQuerySelect jdbcSelect;
    private final JdbcParametersList jdbcParameters;
    
    DatabaseSnapshotExecutor(final EntityMappingType entityDescriptor, final SessionFactoryImplementor sessionFactory) {
        this.entityDescriptor = entityDescriptor;
        final JdbcParametersList.Builder jdbcParametersBuilder = JdbcParametersList.newBuilder(entityDescriptor.getIdentifierMapping().getJdbcTypeCount());
        final QuerySpec rootQuerySpec = new QuerySpec(true);
        final SqlAliasBaseManager sqlAliasBaseManager = new SqlAliasBaseManager();
        final LoaderSqlAstCreationState state = new LoaderSqlAstCreationState(rootQuerySpec, sqlAliasBaseManager, new FromClauseIndex(null), LockOptions.NONE, (fetchParent, creationState) -> ImmutableFetchList.EMPTY, true, new LoadQueryInfluencers(sessionFactory), sessionFactory);
        final NavigablePath rootPath = new NavigablePath(entityDescriptor.getEntityName());
        final TableGroup rootTableGroup = entityDescriptor.createRootTableGroup(true, rootPath, null, null, () -> {
            Objects.requireNonNull(rootQuerySpec);
            return rootQuerySpec::applyPredicate;
        }, state);
        rootQuerySpec.getFromClause().addRoot(rootTableGroup);
        state.getFromClauseAccess().registerTableGroup(rootPath, rootTableGroup);
        final List<DomainResult<?>> domainResults = new ArrayList<DomainResult<?>>();
        final SqlExpressionResolver sqlExpressionResolver = state.getSqlExpressionResolver();
        final BasicType<Integer> resolved = sessionFactory.getTypeConfiguration().getBasicTypeRegistry().resolve(StandardBasicTypes.INTEGER);
        final QueryLiteral<Integer> queryLiteral = new QueryLiteral<Integer>(null, resolved);
        domainResults.add(queryLiteral.createDomainResult(null, state));
        final NavigablePath idNavigablePath = rootPath.append(entityDescriptor.getIdentifierMapping().getNavigableRole().getNavigableName());
        entityDescriptor.getIdentifierMapping().forEachSelectable((columnIndex, selection) -> {
            final TableReference tableReference = rootTableGroup.resolveTableReference(idNavigablePath, selection.getContainingTableExpression());
            final JdbcParameter jdbcParameter = new JdbcParameterImpl(selection.getJdbcMapping());
            jdbcParametersBuilder.add(jdbcParameter);
            final ColumnReference columnReference = (ColumnReference)sqlExpressionResolver.resolveSqlExpression(tableReference, selection);
            rootQuerySpec.applyPredicate(new ComparisonPredicate(columnReference, ComparisonOperator.EQUAL, jdbcParameter));
            return;
        });
        this.jdbcParameters = jdbcParametersBuilder.build();
        entityDescriptor.forEachAttributeMapping(attributeMapping -> {
            final NavigablePath navigablePath = rootPath.append(attributeMapping.getAttributeName());
            final DomainResult<Object> snapshotDomainResult = attributeMapping.createSnapshotDomainResult(navigablePath, rootTableGroup, null, state);
            if (snapshotDomainResult != null) {
                domainResults.add(snapshotDomainResult);
            }
            return;
        });
        final SelectStatement selectStatement = new SelectStatement(rootQuerySpec, domainResults);
        final JdbcServices jdbcServices = sessionFactory.getJdbcServices();
        final JdbcEnvironment jdbcEnvironment = jdbcServices.getJdbcEnvironment();
        final SqlAstTranslatorFactory sqlAstTranslatorFactory = jdbcEnvironment.getSqlAstTranslatorFactory();
        this.jdbcSelect = sqlAstTranslatorFactory.buildSelectTranslator(sessionFactory, selectStatement).translate(null, QueryOptions.NONE);
    }
    
    Object[] loadDatabaseSnapshot(final Object id, final SharedSessionContractImplementor session) {
        if (DatabaseSnapshotExecutor.log.isTraceEnabled()) {
            DatabaseSnapshotExecutor.log.tracef("Getting current persistent state for `%s#%s`", this.entityDescriptor.getEntityName(), id);
        }
        final JdbcParameterBindings jdbcParameterBindings = new JdbcParameterBindingsImpl(this.entityDescriptor.getIdentifierMapping().getJdbcTypeCount());
        final int offset = jdbcParameterBindings.registerParametersForEachJdbcValue(id, this.entityDescriptor.getIdentifierMapping(), this.jdbcParameters, session);
        assert offset == this.jdbcParameters.size();
        final List<?> list = session.getJdbcServices().getJdbcSelectExecutor().list(this.jdbcSelect, jdbcParameterBindings, new BaseExecutionContext(session), RowTransformerArrayImpl.instance(), (Class<?>)null, ListResultsConsumer.UniqueSemantic.FILTER, 1);
        final int size = list.size();
        assert size <= 1;
        if (size == 0) {
            return null;
        }
        final Object[] entitySnapshot = (Object)list.get(0);
        if (entitySnapshot.length == 1) {
            return ArrayHelper.EMPTY_OBJECT_ARRAY;
        }
        final Object[] state = new Object[entitySnapshot.length - 1];
        System.arraycopy(entitySnapshot, 1, state, 0, state.length);
        return state;
    }
    
    static {
        log = Logger.getLogger(DatabaseSnapshotExecutor.class);
    }
}
