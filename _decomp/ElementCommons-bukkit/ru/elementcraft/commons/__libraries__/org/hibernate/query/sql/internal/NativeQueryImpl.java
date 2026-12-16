// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.ParameterMetadataImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SynchronizeableQuery;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TypedQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.MutationQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.CommonQueryContract;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SelectionQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.Order;
import ru.elementcraft.commons.__libraries__.org.hibernate.transform.ResultTransformer;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Parameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.QueryParameter;
import java.util.Date;
import java.time.Instant;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import java.util.Calendar;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.BindableType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.PersistenceException;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityManagerFactory;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ParameterMetadata;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CacheStoreMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CacheRetrieveMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.CacheMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.FlushModeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import java.io.Serializable;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.PathException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.dynamic.DynamicFetchBuilderLegacy;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.dynamic.DynamicResultBuilderEntityStandard;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.SingularAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.dynamic.DynamicResultBuilderInstantiation;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AttributeConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.BasicDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.NativeQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicTypeReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.spi.NonSelectInterpretationsKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.NonSelectQueryPlan;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.ScrollableResultsImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.ScrollMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMappingProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.spi.SelectInterpretationsKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.MathHelper;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterBinding;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterImplementor;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.dynamic.DynamicResultBuilderBasicStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultSetMappingImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.spi.NativeSelectQueryDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.spi.NativeSelectQueryPlan;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.SelectQueryPlan;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.KeyedResultList;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.KeyedPage;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.ResultsConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.SingleResultConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.DelegatingDomainQueryExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ResultListTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.Query;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.RootGraph;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.RootGraphImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.GraphSemantic;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.LockModeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.dynamic.DynamicResultBuilderEntityCalculated;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.implicit.ImplicitModelPartResultBuilderEntity;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.implicit.ImplicitResultClassBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.CallbackImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.MutableQueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.NamedQueryMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryInterpretationCache;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryEngine;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.spi.ParameterRecognizer;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.query.spi.NativeQueryInterpreter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.UnknownBasicJavaType;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.spi.NativeQueryConstructorTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ReflectHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.spi.NativeQueryListTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.spi.NativeQueryMapTransformer;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.spi.NativeQueryTupleTransformer;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Tuple;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.TupleTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.AbstractSharedSessionContract;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.spi.ParameterInterpretation;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.SqmUtil;
import java.util.Objects;
import java.util.HashSet;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.NamedResultSetMappingMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.Builders;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.spi.NamedNativeQueryMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.Callback;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.QueryOptionsImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultSetMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.spi.ParameterOccurrence;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.ParameterMetadataImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.ResultSetMappingResolutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.DomainQueryExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.spi.NativeQueryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.AbstractQuery;

public class NativeQueryImpl<R> extends AbstractQuery<R> implements NativeQueryImplementor<R>, DomainQueryExecutionContext, ResultSetMappingResolutionContext
{
    private final String sqlString;
    private final String originalSqlString;
    private final ParameterMetadataImplementor parameterMetadata;
    private final List<ParameterOccurrence> parameterOccurrences;
    private final QueryParameterBindings parameterBindings;
    private final Class<R> resultType;
    private final ResultSetMapping resultSetMapping;
    private final boolean resultMappingSuppliedToCtor;
    private final QueryOptionsImpl queryOptions;
    private Boolean startsWithSelect;
    private Set<String> querySpaces;
    private Callback callback;
    static final /* synthetic */ boolean $assertionsDisabled;
    
    public NativeQueryImpl(final NamedNativeQueryMemento memento, final SharedSessionContractImplementor session) {
        this(memento, () -> {
            if (memento.getResultMappingName() != null) {
                return buildResultSetMapping(memento.getResultMappingName(), false, session);
            }
            else if (memento.getResultMappingClass() != null) {
                return buildResultSetMapping(memento.getResultMappingClass().getName(), false, session);
            }
            else {
                return buildResultSetMapping(memento.getSqlString(), false, session);
            }
        }, (resultSetMapping, querySpaceConsumer, context) -> {
            if (memento.getResultMappingName() != null) {
                final NamedResultSetMappingMemento resultSetMappingMemento = session.getFactory().getQueryEngine().getNamedObjectRepository().getResultSetMappingMemento(memento.getResultMappingName());
                if (resultSetMappingMemento != null) {
                    resultSetMappingMemento.resolve(resultSetMapping, querySpaceConsumer, context);
                    return true;
                }
            }
            if (memento.getResultMappingClass() != null) {
                resultSetMapping.addResultBuilder(Builders.resultClassBuilder(memento.getResultMappingClass(), context));
                return true;
            }
            else {
                return false;
            }
        }, null, session);
    }
    
    public NativeQueryImpl(final NamedNativeQueryMemento memento, final Class<R> resultJavaType, final SharedSessionContractImplementor session) {
        this(memento, () -> {
            final String mappingIdentifier = (resultJavaType != null) ? resultJavaType.getName() : null;
            return buildResultSetMapping(mappingIdentifier, false, session);
        }, (resultSetMapping, querySpaceConsumer, context) -> {
            if (memento.getResultMappingName() != null) {
                final NamedResultSetMappingMemento resultSetMappingMemento = session.getFactory().getQueryEngine().getNamedObjectRepository().getResultSetMappingMemento(memento.getResultMappingName());
                if (resultSetMappingMemento != null) {
                    resultSetMappingMemento.resolve(resultSetMapping, querySpaceConsumer, context);
                    return true;
                }
            }
            if (memento.getResultType() != null) {
                resultSetMapping.addResultBuilder(Builders.resultClassBuilder(memento.getResultType(), context));
                return true;
            }
            else {
                return false;
            }
        }, resultJavaType, session);
    }
    
    public NativeQueryImpl(final NamedNativeQueryMemento memento, final String resultSetMappingName, final SharedSessionContractImplementor session) {
        this(memento, () -> buildResultSetMapping(resultSetMappingName, false, session), (resultSetMapping, querySpaceConsumer, context) -> {
            final NamedResultSetMappingMemento mappingMemento = session.getFactory().getQueryEngine().getNamedObjectRepository().getResultSetMappingMemento(resultSetMappingName);
            if (!NativeQueryImpl.$assertionsDisabled && mappingMemento == null) {
                throw new AssertionError();
            }
            else {
                mappingMemento.resolve(resultSetMapping, querySpaceConsumer, context);
                return true;
            }
        }, null, session);
    }
    
    public NativeQueryImpl(final NamedNativeQueryMemento memento, final Supplier<ResultSetMapping> resultSetMappingCreator, final ResultSetMappingHandler resultSetMappingHandler, final SharedSessionContractImplementor session) {
        this(memento, resultSetMappingCreator, resultSetMappingHandler, null, session);
    }
    
    public NativeQueryImpl(final NamedNativeQueryMemento memento, final Supplier<ResultSetMapping> resultSetMappingCreator, final ResultSetMappingHandler resultSetMappingHandler, final Class<R> resultType, final SharedSessionContractImplementor session) {
        super(session);
        this.queryOptions = new QueryOptionsImpl();
        this.originalSqlString = memento.getOriginalSqlString();
        final ParameterInterpretation parameterInterpretation = this.resolveParameterInterpretation(this.originalSqlString, session);
        this.sqlString = parameterInterpretation.getAdjustedSqlString();
        this.parameterMetadata = parameterInterpretation.toParameterMetadata(session);
        this.parameterOccurrences = parameterInterpretation.getOrderedParameterOccurrences();
        this.parameterBindings = this.parameterMetadata.createBindings(session.getFactory());
        this.resultType = resultType;
        this.querySpaces = new HashSet<String>();
        this.resultSetMapping = resultSetMappingCreator.get();
        final ResultSetMapping resultSetMapping = this.resultSetMapping;
        final Set<String> querySpaces = this.querySpaces;
        Objects.requireNonNull(querySpaces);
        final boolean appliedAnyResults = resultSetMappingHandler.resolveResultSetMapping(resultSetMapping, (Consumer<String>)querySpaces::add, this);
        this.resultMappingSuppliedToCtor = appliedAnyResults;
        if (resultType != null) {
            if (!SqmUtil.isResultTypeAlwaysAllowed(resultType)) {
                switch (this.resultSetMapping.getNumberOfResultBuilders()) {
                    case 0: {
                        throw new IllegalArgumentException("Named query exists, but did not specify a resultClass");
                    }
                    case 1: {
                        final Class<?> actualResultJavaType = this.resultSetMapping.getResultBuilders().get(0).getJavaType();
                        if (actualResultJavaType != null && !resultType.isAssignableFrom(actualResultJavaType)) {
                            throw this.buildIncompatibleException(resultType, actualResultJavaType);
                        }
                        break;
                    }
                    default: {
                        throw new IllegalArgumentException("Cannot create TypedQuery for query with more than one return");
                    }
                }
            }
            else {
                this.setTupleTransformerForResultType(resultType);
            }
        }
        this.applyOptions(memento);
    }
    
    public NativeQueryImpl(final String sqlString, final NamedResultSetMappingMemento resultSetMappingMemento, final AbstractSharedSessionContract session) {
        super(session);
        this.queryOptions = new QueryOptionsImpl();
        final ParameterInterpretation parameterInterpretation = this.resolveParameterInterpretation(sqlString, session);
        this.originalSqlString = sqlString;
        this.sqlString = parameterInterpretation.getAdjustedSqlString();
        this.parameterMetadata = parameterInterpretation.toParameterMetadata(session);
        this.parameterOccurrences = parameterInterpretation.getOrderedParameterOccurrences();
        this.parameterBindings = this.parameterMetadata.createBindings(session.getFactory());
        this.resultType = null;
        this.querySpaces = new HashSet<String>();
        resultSetMappingMemento.resolve(this.resultSetMapping = buildResultSetMapping(resultSetMappingMemento.getName(), false, session), this::addSynchronizedQuerySpace, this);
        this.resultMappingSuppliedToCtor = true;
    }
    
    public NativeQueryImpl(final String sqlString, final SharedSessionContractImplementor session) {
        this(sqlString, null, session);
    }
    
    public NativeQueryImpl(final String sqlString, final Class<R> resultType, final SharedSessionContractImplementor session) {
        super(session);
        this.queryOptions = new QueryOptionsImpl();
        this.querySpaces = new HashSet<String>();
        final ParameterInterpretation parameterInterpretation = this.resolveParameterInterpretation(sqlString, session);
        this.originalSqlString = sqlString;
        this.sqlString = parameterInterpretation.getAdjustedSqlString();
        this.parameterMetadata = parameterInterpretation.toParameterMetadata(session);
        this.parameterOccurrences = parameterInterpretation.getOrderedParameterOccurrences();
        this.parameterBindings = this.parameterMetadata.createBindings(session.getFactory());
        this.resultType = resultType;
        if (resultType != null) {
            this.setTupleTransformerForResultType(resultType);
        }
        this.resultSetMapping = ResultSetMapping.resolveResultSetMapping(sqlString, true, session.getFactory());
        this.resultMappingSuppliedToCtor = false;
    }
    
    protected <T> void setTupleTransformerForResultType(final Class<T> resultClass) {
        final TupleTransformer<?> tupleTransformer = this.determineTupleTransformerForResultType(resultClass);
        if (tupleTransformer != null) {
            this.setTupleTransformer(tupleTransformer);
        }
    }
    
    protected TupleTransformer<?> determineTupleTransformerForResultType(final Class<?> resultClass) {
        if (Tuple.class.equals(resultClass)) {
            return NativeQueryTupleTransformer.INSTANCE;
        }
        if (Map.class.equals(resultClass)) {
            return NativeQueryMapTransformer.INSTANCE;
        }
        if (List.class.equals(resultClass)) {
            return NativeQueryListTransformer.INSTANCE;
        }
        if (resultClass != Object.class && resultClass != Object[].class && ReflectHelper.isClass(resultClass) && !this.hasJavaTypeDescriptor(resultClass)) {
            return new NativeQueryConstructorTransformer<Object>(resultClass);
        }
        return null;
    }
    
    private <T> boolean hasJavaTypeDescriptor(final Class<T> resultClass) {
        final JavaType<Object> descriptor = this.getSessionFactory().getTypeConfiguration().getJavaTypeRegistry().findDescriptor(resultClass);
        return descriptor != null && descriptor.getClass() != UnknownBasicJavaType.class;
    }
    
    private static ResultSetMapping buildResultSetMapping(final String registeredName, final boolean isDynamic, final SharedSessionContractImplementor session) {
        return ResultSetMapping.resolveResultSetMapping(registeredName, isDynamic, session.getFactory());
    }
    
    public List<ParameterOccurrence> getParameterOccurrences() {
        return this.parameterOccurrences;
    }
    
    private ParameterInterpretation resolveParameterInterpretation(final String sqlString, final SharedSessionContractImplementor session) {
        final SessionFactoryImplementor sessionFactory = session.getFactory();
        final QueryEngine queryEngine = sessionFactory.getQueryEngine();
        final QueryInterpretationCache interpretationCache = queryEngine.getInterpretationCache();
        return interpretationCache.resolveNativeQueryParameters(sqlString, s -> {
            final ParameterRecognizerImpl parameterRecognizer = new ParameterRecognizerImpl();
            session.getFactory().getServiceRegistry().requireService(NativeQueryInterpreter.class).recognizeParameters(sqlString, parameterRecognizer);
            return new ParameterInterpretationImpl(parameterRecognizer);
        });
    }
    
    protected void applyOptions(final NamedNativeQueryMemento memento) {
        super.applyOptions(memento);
        if (memento.getMaxResults() != null) {
            this.setMaxResults(memento.getMaxResults());
        }
        if (memento.getFirstResult() != null) {
            this.setFirstResult(memento.getFirstResult());
        }
        final Set<String> copy = CollectionHelper.makeCopy(memento.getQuerySpaces());
        if (copy != null) {
            this.querySpaces = copy;
        }
    }
    
    private IllegalArgumentException buildIncompatibleException(final Class<?> resultClass, final Class<?> actualResultClass) {
        final String resultClassName = resultClass.getName();
        final String actualResultClassName = actualResultClass.getName();
        if (resultClassName.equals(actualResultClassName)) {
            return new IllegalArgumentException("Type specified for TypedQuery [" + resultClassName + "] is incompatible with the query return type of the same name. Both classes have the same name but are different as they have been loaded respectively by Classloaders " + resultClass.getClassLoader().toString() + ", " + actualResultClass.getClassLoader().toString() + ". This suggests a classloader bug in the Runtime executing Hibernate ORM, or in the integration code.");
        }
        return new IllegalArgumentException("Type specified for TypedQuery [" + resultClassName + "] is incompatible with query return type [" + actualResultClass);
    }
    
    @Override
    public String getQueryString() {
        return this.sqlString;
    }
    
    @Override
    public ParameterMetadataImplementor getParameterMetadata() {
        return this.parameterMetadata;
    }
    
    @Override
    public MutableQueryOptions getQueryOptions() {
        return this.queryOptions;
    }
    
    @Override
    public Callback getCallback() {
        if (this.callback == null) {
            this.callback = new CallbackImpl();
        }
        return this.callback;
    }
    
    @Override
    public boolean hasCallbackActions() {
        return this.callback != null && this.callback.hasAfterLoadActions();
    }
    
    @Override
    public QueryParameterBindings getQueryParameterBindings() {
        return this.parameterBindings;
    }
    
    @Override
    public QueryParameterBindings getParameterBindings() {
        return this.getQueryParameterBindings();
    }
    
    @Override
    public Class<R> getResultType() {
        return this.resultType;
    }
    
    @Override
    public NamedNativeQueryMemento toMemento(final String name) {
        return new NamedNativeQueryMementoImpl(name, (this.resultType != null) ? this.resultType : this.extractResultClass(this.resultSetMapping), this.sqlString, this.originalSqlString, this.resultSetMapping.getMappingIdentifier(), this.extractResultClass(this.resultSetMapping), this.querySpaces, this.isCacheable(), this.getCacheRegion(), this.getCacheMode(), this.getHibernateFlushMode(), this.isReadOnly(), this.getTimeout(), this.getFetchSize(), this.getComment(), this.getQueryOptions().getLimit().getFirstRow(), this.getQueryOptions().getLimit().getMaxRows(), this.getHints());
    }
    
    private Class<R> extractResultClass(final ResultSetMapping resultSetMapping) {
        final List<ResultBuilder> resultBuilders = resultSetMapping.getResultBuilders();
        if (resultBuilders.size() == 1) {
            final ResultBuilder resultBuilder = resultBuilders.get(0);
            if (resultBuilder instanceof ImplicitResultClassBuilder || resultBuilder instanceof ImplicitModelPartResultBuilderEntity || resultBuilder instanceof DynamicResultBuilderEntityCalculated) {
                return (Class<R>)resultBuilder.getJavaType();
            }
        }
        return null;
    }
    
    @Override
    public LockModeType getLockMode() {
        throw new IllegalStateException("Illegal attempt to get lock mode on a native-query");
    }
    
    @Override
    public NativeQueryImplementor<R> setLockOptions(final LockOptions lockOptions) {
        super.setLockOptions(lockOptions);
        return this;
    }
    
    @Override
    public NativeQueryImplementor<R> setHibernateLockMode(final LockMode lockMode) {
        super.setHibernateLockMode(lockMode);
        return this;
    }
    
    @Override
    public NativeQueryImplementor<R> setLockMode(final String alias, final LockMode lockMode) {
        throw new IllegalStateException("Illegal attempt to set lock mode for a native query");
    }
    
    @Override
    public NativeQueryImplementor<R> setLockMode(final LockModeType lockModeType) {
        throw new IllegalStateException("Illegal attempt to set lock mode for a native query");
    }
    
    @Override
    protected void applyGraph(final String graphString, final GraphSemantic graphSemantic) {
        throw new HibernateException("A native SQL query cannot use EntityGraphs");
    }
    
    @Override
    protected void applyGraph(final RootGraphImplementor<?> entityGraph, final GraphSemantic graphSemantic) {
        throw new HibernateException("A native SQL query cannot use EntityGraphs");
    }
    
    @Override
    public Query<R> applyGraph(final RootGraph graph, final GraphSemantic semantic) {
        throw new HibernateException("A native SQL query cannot use EntityGraphs");
    }
    
    @Override
    protected void applyEntityGraphHint(final String hintName, final Object value) {
        super.applyEntityGraphHint(hintName, value);
    }
    
    @Override
    public <T> NativeQueryImplementor<T> setTupleTransformer(final TupleTransformer<T> transformer) {
        return (NativeQueryImplementor)super.setTupleTransformer(transformer);
    }
    
    @Override
    public NativeQueryImplementor<R> setResultListTransformer(final ResultListTransformer<R> transformer) {
        return (NativeQueryImplementor)super.setResultListTransformer(transformer);
    }
    
    @Override
    public Boolean isSelectQuery() {
        if (this.resultMappingSuppliedToCtor || this.resultSetMapping.getNumberOfResultBuilders() > 0 || this.isReadOnly()) {
            return true;
        }
        if (this.startsWithSelect()) {
            return true;
        }
        return null;
    }
    
    private boolean startsWithSelect() {
        if (this.startsWithSelect == null) {
            this.startsWithSelect = this.sqlString.toLowerCase(Locale.ROOT).startsWith("select ");
        }
        return this.startsWithSelect;
    }
    
    @Override
    protected void prepareForExecution() {
        if (this.getSynchronizedQuerySpaces() != null && !this.getSynchronizedQuerySpaces().isEmpty()) {
            return;
        }
        if (this.shouldFlush()) {
            this.getSession().flush();
        }
        this.callback = null;
    }
    
    private boolean shouldFlush() {
        if (this.getSession().isTransactionInProgress()) {
            FlushMode effectiveFlushMode = this.getHibernateFlushMode();
            if (effectiveFlushMode == null) {
                effectiveFlushMode = this.getSession().getHibernateFlushMode();
            }
            if (effectiveFlushMode == FlushMode.ALWAYS) {
                return true;
            }
            if (effectiveFlushMode == FlushMode.AUTO) {
                return this.getSession().getFactory().getSessionFactoryOptions().isJpaBootstrap();
            }
        }
        return false;
    }
    
    @Override
    protected List<R> doList() {
        return this.resolveSelectQueryPlan().performList(this);
    }
    
    @Override
    public long getResultCount() {
        final DelegatingDomainQueryExecutionContext context = new DelegatingDomainQueryExecutionContext(this) {
            @Override
            public QueryOptions getQueryOptions() {
                return QueryOptions.NONE;
            }
        };
        return this.createCountQueryPlan().executeQuery(context, (ResultsConsumer<Long, Long>)SingleResultConsumer.instance());
    }
    
    @Override
    public KeyedResultList<R> getKeyedResultList(final KeyedPage<R> page) {
        throw new UnsupportedOperationException("native queries do not support key-based pagination");
    }
    
    protected SelectQueryPlan<R> resolveSelectQueryPlan() {
        ResultSetMapping mapping;
        if (this.resultType != null && this.resultSetMapping.isDynamic() && this.resultSetMapping.getNumberOfResultBuilders() == 0) {
            mapping = ResultSetMapping.resolveResultSetMapping(this.originalSqlString, true, this.getSessionFactory());
            if (this.getSessionFactory().getMappingMetamodel().isEntityClass(this.resultType)) {
                mapping.addResultBuilder(Builders.entityCalculated(StringHelper.unqualify(this.resultType.getName()), this.resultType.getName(), LockMode.READ, this.getSessionFactory()));
            }
            else if (!SqmUtil.isResultTypeAlwaysAllowed(this.resultType) && (!ReflectHelper.isClass(this.resultType) || this.hasJavaTypeDescriptor(this.resultType))) {
                mapping.addResultBuilder(Builders.resultClassBuilder(this.resultType, this.getSessionFactory()));
            }
        }
        else {
            mapping = this.resultSetMapping;
        }
        return this.isCacheableQuery() ? this.getSession().getFactory().getQueryEngine().getInterpretationCache().resolveSelectQueryPlan((QueryInterpretationCache.Key)this.selectInterpretationsKey(mapping), () -> this.createQueryPlan(mapping)) : this.createQueryPlan(mapping);
    }
    
    private NativeSelectQueryPlan<R> createQueryPlan(final ResultSetMapping resultSetMapping) {
        final NativeSelectQueryDefinition<R> queryDefinition = new NativeSelectQueryDefinition<R>() {
            final String sqlString = NativeQueryImpl.this.expandParameterLists();
            
            @Override
            public String getSqlString() {
                return this.sqlString;
            }
            
            @Override
            public boolean isCallable() {
                return false;
            }
            
            @Override
            public List<ParameterOccurrence> getQueryParameterOccurrences() {
                return NativeQueryImpl.this.parameterOccurrences;
            }
            
            @Override
            public ResultSetMapping getResultSetMapping() {
                return resultSetMapping;
            }
            
            @Override
            public Set<String> getAffectedTableNames() {
                return NativeQueryImpl.this.querySpaces;
            }
        };
        return this.getSessionFactory().getQueryEngine().getNativeQueryInterpreter().createQueryPlan(queryDefinition, this.getSessionFactory());
    }
    
    protected NativeSelectQueryPlan<Long> createCountQueryPlan() {
        final BasicType<Long> longType = this.getSessionFactory().getTypeConfiguration().getBasicTypeForJavaType(Long.class);
        final String sqlString = this.expandParameterLists();
        final NativeSelectQueryDefinition<Long> queryDefinition = new NativeSelectQueryDefinition<Long>() {
            @Override
            public String getSqlString() {
                return "select count(*) from (" + sqlString + ") a_";
            }
            
            @Override
            public boolean isCallable() {
                return false;
            }
            
            @Override
            public List<ParameterOccurrence> getQueryParameterOccurrences() {
                return NativeQueryImpl.this.parameterOccurrences;
            }
            
            @Override
            public ResultSetMapping getResultSetMapping() {
                final ResultSetMappingImpl mapping = new ResultSetMappingImpl("", true);
                mapping.addResultBuilder(new DynamicResultBuilderBasicStandard(1, longType));
                return mapping;
            }
            
            @Override
            public Set<String> getAffectedTableNames() {
                return NativeQueryImpl.this.querySpaces;
            }
        };
        return this.getSessionFactory().getQueryEngine().getNativeQueryInterpreter().createQueryPlan(queryDefinition, this.getSessionFactory());
    }
    
    protected String expandParameterLists() {
        if (this.parameterOccurrences == null || this.parameterOccurrences.isEmpty()) {
            return this.sqlString;
        }
        final SessionFactoryImplementor sessionFactory = this.getSessionFactory();
        final Dialect dialect = sessionFactory.getJdbcServices().getDialect();
        final boolean paddingEnabled = sessionFactory.getSessionFactoryOptions().inClauseParameterPaddingEnabled();
        final int inExprLimit = dialect.getInExpressionCountLimit();
        StringBuilder sb = null;
        int offset = 0;
        for (final ParameterOccurrence occurrence : this.parameterOccurrences) {
            final QueryParameterImplementor<?> queryParameter = occurrence.getParameter();
            final QueryParameterBinding<?> binding = this.parameterBindings.getBinding(queryParameter);
            if (!binding.isMultiValued()) {
                continue;
            }
            final Collection<?> bindValues = binding.getBindValues();
            final int bindValueCount = bindValues.size();
            final int bindValueMaxCount = determineBindValueMaxCount(paddingEnabled, inExprLimit, bindValueCount);
            if (inExprLimit > 0 && bindValueCount > inExprLimit) {
                NativeQueryImpl.log.tooManyInExpressions(dialect.getClass().getName(), inExprLimit, (queryParameter.getName() == null) ? queryParameter.getPosition().toString() : queryParameter.getName(), bindValueCount);
            }
            final int sourcePosition = occurrence.getSourcePosition();
            if (sourcePosition < 0) {
                continue;
            }
            boolean isEnclosedInParens = true;
            for (int i = sourcePosition - 1; i >= 0; --i) {
                final char ch = this.sqlString.charAt(i);
                if (!Character.isWhitespace(ch)) {
                    isEnclosedInParens = (ch == '(');
                    break;
                }
            }
            if (isEnclosedInParens) {
                for (int i = sourcePosition + 1; i < this.sqlString.length(); ++i) {
                    final char ch = this.sqlString.charAt(i);
                    if (!Character.isWhitespace(ch)) {
                        isEnclosedInParens = (ch == ')');
                        break;
                    }
                }
            }
            if (bindValueCount == 1 && isEnclosedInParens) {
                continue;
            }
            if (sb == null) {
                sb = new StringBuilder(this.sqlString.length() + 20);
                sb.append(this.sqlString);
            }
            String expansionListAsString;
            if (bindValueMaxCount == 0) {
                if (isEnclosedInParens) {
                    expansionListAsString = "null";
                }
                else {
                    expansionListAsString = "(null)";
                }
            }
            else {
                char[] chars;
                if (isEnclosedInParens) {
                    chars = new char[(bindValueMaxCount << 1) - 1];
                    chars[0] = '?';
                    for (int j = 1; j < bindValueMaxCount; ++j) {
                        final int index = j << 1;
                        chars[index - 1] = ',';
                        chars[index] = '?';
                    }
                }
                else {
                    chars = new char[(bindValueMaxCount << 1) + 1];
                    chars[0] = '(';
                    chars[1] = '?';
                    for (int j = 1; j < bindValueMaxCount; ++j) {
                        final int index = j << 1;
                        chars[index] = ',';
                        chars[index + 1] = '?';
                    }
                    chars[chars.length - 1] = ')';
                }
                expansionListAsString = new String(chars);
            }
            final int start = sourcePosition + offset;
            final int end = start + 1;
            sb.replace(start, end, expansionListAsString);
            offset += expansionListAsString.length() - 1;
        }
        return (sb == null) ? this.sqlString : sb.toString();
    }
    
    public static int determineBindValueMaxCount(final boolean paddingEnabled, final int inExprLimit, final int bindValueCount) {
        int bindValueMaxCount = bindValueCount;
        final boolean inClauseParameterPaddingEnabled = paddingEnabled && bindValueCount > 2;
        if (inClauseParameterPaddingEnabled) {
            int bindValuePaddingCount = MathHelper.ceilingPowerOfTwo(bindValueCount);
            if (inExprLimit > 0 && bindValuePaddingCount > inExprLimit) {
                bindValuePaddingCount = inExprLimit;
            }
            if (bindValueCount < bindValuePaddingCount) {
                bindValueMaxCount = bindValuePaddingCount;
            }
        }
        return bindValueMaxCount;
    }
    
    private SelectInterpretationsKey selectInterpretationsKey(final ResultSetMapping resultSetMapping) {
        return new SelectInterpretationsKey(this.getQueryString(), resultSetMapping, this.getSynchronizedQuerySpaces(), this.getQueryOptions().getTupleTransformer(), this.getQueryOptions().getResultListTransformer());
    }
    
    private boolean isCacheableQuery() {
        return !this.parameterBindings.hasAnyMultiValuedBindings();
    }
    
    @Override
    protected ScrollableResultsImplementor<R> doScroll(final ScrollMode scrollMode) {
        return this.resolveSelectQueryPlan().performScroll(scrollMode, this);
    }
    
    @Override
    protected int doExecuteUpdate() {
        return this.resolveNonSelectQueryPlan().executeUpdate(this);
    }
    
    private NonSelectQueryPlan resolveNonSelectQueryPlan() {
        NonSelectQueryPlan queryPlan = null;
        final QueryInterpretationCache.Key cacheKey = this.generateNonSelectInterpretationsKey();
        if (cacheKey != null) {
            queryPlan = this.getSession().getFactory().getQueryEngine().getInterpretationCache().getNonSelectQueryPlan(cacheKey);
        }
        if (queryPlan == null) {
            final String sqlString = this.expandParameterLists();
            queryPlan = new NativeNonSelectQueryPlanImpl(sqlString, this.querySpaces, this.parameterOccurrences);
            if (cacheKey != null) {
                this.getSession().getFactory().getQueryEngine().getInterpretationCache().cacheNonSelectQueryPlan(cacheKey, queryPlan);
            }
        }
        return queryPlan;
    }
    
    protected NonSelectInterpretationsKey generateNonSelectInterpretationsKey() {
        return this.isCacheableQuery() ? new NonSelectInterpretationsKey(this.getQueryString(), this.getSynchronizedQuerySpaces()) : null;
    }
    
    @Override
    public void addResultTypeClass(final Class<?> resultClass) {
        assert this.resultSetMapping.getNumberOfResultBuilders() == 0;
        this.registerBuilder(Builders.resultClassBuilder(resultClass, this.getSessionFactory()));
    }
    
    @Override
    public NativeQueryImplementor<R> addScalar(final String columnAlias) {
        return this.registerBuilder(Builders.scalar(columnAlias));
    }
    
    public NativeQueryImplementor<R> addScalar(final int position, final Class<?> type) {
        return this.registerBuilder(Builders.scalar(position, this.getSessionFactory().getTypeConfiguration().getBasicTypeRegistry().getRegisteredType(type)));
    }
    
    protected NativeQueryImplementor<R> registerBuilder(final ResultBuilder builder) {
        this.resultSetMapping.addResultBuilder(builder);
        return this;
    }
    
    @Override
    public NativeQuery<R> addScalar(final String columnAlias, final BasicTypeReference type) {
        return this.registerBuilder(Builders.scalar(columnAlias, this.getSessionFactory().getTypeConfiguration().getBasicTypeRegistry().resolve((BasicTypeReference<Object>)type)));
    }
    
    @Override
    public NativeQueryImplementor<R> addScalar(final String columnAlias, final BasicDomainType type) {
        return this.registerBuilder(Builders.scalar(columnAlias, (BasicType<?>)type));
    }
    
    @Override
    public NativeQueryImplementor<R> addScalar(final String columnAlias, final Class javaType) {
        return this.registerBuilder(Builders.scalar(columnAlias, javaType, this.getSessionFactory()));
    }
    
    @Override
    public <C> NativeQueryImplementor<R> addScalar(final String columnAlias, final Class<C> jdbcJavaType, final AttributeConverter<?, C> converter) {
        return this.registerBuilder(Builders.converted(columnAlias, jdbcJavaType, converter, this.getSessionFactory()));
    }
    
    @Override
    public <O, J> NativeQueryImplementor<R> addScalar(final String columnAlias, final Class<O> domainJavaType, final Class<J> jdbcJavaType, final AttributeConverter<O, J> converter) {
        return this.registerBuilder(Builders.converted(columnAlias, domainJavaType, jdbcJavaType, converter, this.getSessionFactory()));
    }
    
    @Override
    public <C> NativeQueryImplementor<R> addScalar(final String columnAlias, final Class<C> relationalJavaType, final Class<? extends AttributeConverter<?, C>> converter) {
        return this.registerBuilder(Builders.converted(columnAlias, relationalJavaType, converter, this.getSessionFactory()));
    }
    
    @Override
    public <O, J> NativeQueryImplementor<R> addScalar(final String columnAlias, final Class<O> domainJavaType, final Class<J> jdbcJavaType, final Class<? extends AttributeConverter<O, J>> converterJavaType) {
        return this.registerBuilder(Builders.converted(columnAlias, domainJavaType, jdbcJavaType, converterJavaType, this.getSessionFactory()));
    }
    
    @Override
    public <J> NativeQuery.InstantiationResultNode<J> addInstantiation(final Class<J> targetJavaType) {
        final DynamicResultBuilderInstantiation<J> builder = Builders.instantiation(targetJavaType, this.getSessionFactory());
        this.registerBuilder(builder);
        return builder;
    }
    
    @Override
    public NativeQueryImplementor<R> addAttributeResult(final String columnAlias, final Class entityJavaType, final String attributePath) {
        return this.addAttributeResult(columnAlias, entityJavaType.getName(), attributePath);
    }
    
    @Override
    public NativeQueryImplementor<R> addAttributeResult(final String columnAlias, final String entityName, final String attributePath) {
        this.registerBuilder(Builders.attributeResult(columnAlias, entityName, attributePath, this.getSessionFactory()));
        return this;
    }
    
    @Override
    public NativeQueryImplementor<R> addAttributeResult(final String columnAlias, final SingularAttribute attribute) {
        this.registerBuilder(Builders.attributeResult(columnAlias, attribute));
        return this;
    }
    
    @Override
    public DynamicResultBuilderEntityStandard addRoot(final String tableAlias, final String entityName) {
        final DynamicResultBuilderEntityStandard resultBuilder = Builders.entity(tableAlias, entityName, this.getSessionFactory());
        this.resultSetMapping.addResultBuilder(resultBuilder);
        return resultBuilder;
    }
    
    @Override
    public DynamicResultBuilderEntityStandard addRoot(final String tableAlias, final Class entityType) {
        return this.addRoot(tableAlias, entityType.getName());
    }
    
    @Override
    public NativeQueryImplementor<R> addEntity(final String entityName) {
        return this.addEntity(StringHelper.unqualify(entityName), entityName);
    }
    
    @Override
    public NativeQueryImplementor<R> addEntity(final String tableAlias, final String entityName) {
        this.registerBuilder(Builders.entityCalculated(tableAlias, entityName, this.getSessionFactory()));
        return this;
    }
    
    @Override
    public NativeQueryImplementor<R> addEntity(final String tableAlias, final String entityName, final LockMode lockMode) {
        this.registerBuilder(Builders.entityCalculated(tableAlias, entityName, lockMode, this.getSessionFactory()));
        return this;
    }
    
    @Override
    public NativeQueryImplementor<R> addEntity(final Class entityType) {
        return this.addEntity(entityType.getName());
    }
    
    @Override
    public NativeQueryImplementor<R> addEntity(final Class<R> entityType, final LockMode lockMode) {
        return this.addEntity(StringHelper.unqualify(entityType.getName()), entityType.getName(), lockMode);
    }
    
    @Override
    public NativeQueryImplementor<R> addEntity(final String tableAlias, final Class entityClass) {
        return this.addEntity(tableAlias, entityClass.getName());
    }
    
    @Override
    public NativeQueryImplementor<R> addEntity(final String tableAlias, final Class entityClass, final LockMode lockMode) {
        return this.addEntity(tableAlias, entityClass.getName(), lockMode);
    }
    
    @Override
    public NativeQuery.FetchReturn addFetch(final String tableAlias, final String ownerTableAlias, final String joinPropertyName) {
        final DynamicFetchBuilderLegacy fetchBuilder = Builders.fetch(tableAlias, ownerTableAlias, joinPropertyName);
        this.resultSetMapping.addLegacyFetchBuilder(fetchBuilder);
        return fetchBuilder;
    }
    
    @Override
    public NativeQueryImplementor<R> addJoin(final String tableAlias, final String path) {
        this.createFetchJoin(tableAlias, path);
        return this;
    }
    
    private NativeQuery.FetchReturn createFetchJoin(final String tableAlias, final String path) {
        final int loc = path.indexOf(46);
        if (loc < 0) {
            throw new PathException("Not a property path '" + path);
        }
        final String ownerTableAlias = path.substring(0, loc);
        final String joinedPropertyName = path.substring(loc + 1);
        return this.addFetch(tableAlias, ownerTableAlias, joinedPropertyName);
    }
    
    @Override
    public NativeQueryImplementor<R> addJoin(final String tableAlias, final String ownerTableAlias, final String joinPropertyName) {
        this.addFetch(tableAlias, ownerTableAlias, joinPropertyName);
        return this;
    }
    
    @Override
    public NativeQueryImplementor<R> addJoin(final String tableAlias, final String path, final LockMode lockMode) {
        this.createFetchJoin(tableAlias, path).setLockMode(lockMode);
        return this;
    }
    
    @Override
    public Collection<String> getSynchronizedQuerySpaces() {
        return this.querySpaces;
    }
    
    @Override
    public NativeQueryImplementor<R> addSynchronizedQuerySpace(final String querySpace) {
        this.addQuerySpaces(querySpace);
        return this;
    }
    
    protected void addQuerySpaces(final String... spaces) {
        if (spaces != null) {
            if (this.querySpaces == null) {
                this.querySpaces = new HashSet<String>();
            }
            Collections.addAll(this.querySpaces, spaces);
        }
    }
    
    protected void addQuerySpaces(final Serializable... spaces) {
        if (spaces != null) {
            if (this.querySpaces == null) {
                this.querySpaces = new HashSet<String>();
            }
            Collections.addAll(this.querySpaces, (String[])spaces);
        }
    }
    
    @Override
    public NativeQueryImplementor<R> addSynchronizedEntityName(final String entityName) throws MappingException {
        final EntityPersister entityDescriptor = this.getSession().getFactory().getRuntimeMetamodels().getMappingMetamodel().getEntityDescriptor(entityName);
        this.addQuerySpaces(entityDescriptor.getQuerySpaces());
        return this;
    }
    
    @Override
    public NativeQueryImplementor<R> addSynchronizedEntityClass(final Class entityClass) throws MappingException {
        final EntityPersister entityDescriptor = this.getSession().getFactory().getRuntimeMetamodels().getMappingMetamodel().getEntityDescriptor(entityClass);
        this.addQuerySpaces(entityDescriptor.getQuerySpaces());
        return this;
    }
    
    @Override
    public NativeQueryImplementor<R> setHibernateFlushMode(final FlushMode flushMode) {
        super.setHibernateFlushMode(flushMode);
        return this;
    }
    
    @Override
    public NativeQueryImplementor<R> setFlushMode(final FlushModeType flushModeType) {
        super.setFlushMode(flushModeType);
        return this;
    }
    
    @Override
    public NativeQueryImplementor<R> setCacheMode(final CacheMode cacheMode) {
        super.setCacheMode(cacheMode);
        return this;
    }
    
    @Override
    public NativeQueryImplementor<R> setCacheRetrieveMode(final CacheRetrieveMode cacheRetrieveMode) {
        super.setCacheRetrieveMode(cacheRetrieveMode);
        return this;
    }
    
    @Override
    public NativeQueryImplementor<R> setCacheStoreMode(final CacheStoreMode cacheStoreMode) {
        super.setCacheStoreMode(cacheStoreMode);
        return this;
    }
    
    @Override
    public NativeQueryImplementor<R> setCacheable(final boolean cacheable) {
        super.setCacheable(cacheable);
        return this;
    }
    
    @Override
    public NativeQueryImplementor<R> setCacheRegion(final String cacheRegion) {
        super.setCacheRegion(cacheRegion);
        return this;
    }
    
    @Override
    public NativeQueryImplementor<R> setQueryPlanCacheable(final boolean queryPlanCacheable) {
        super.setQueryPlanCacheable(queryPlanCacheable);
        return this;
    }
    
    @Override
    public NativeQueryImplementor<R> setTimeout(final int timeout) {
        super.setTimeout(timeout);
        return this;
    }
    
    @Override
    public NativeQueryImplementor<R> setFetchSize(final int fetchSize) {
        super.setFetchSize(fetchSize);
        return this;
    }
    
    @Override
    public NativeQueryImplementor<R> setReadOnly(final boolean readOnly) {
        super.setReadOnly(readOnly);
        return this;
    }
    
    @Override
    public <T> T unwrap(final Class<T> javaType) {
        if (javaType.isAssignableFrom(this.getClass())) {
            return (T)this;
        }
        if (javaType.isAssignableFrom(ParameterMetadata.class)) {
            return (T)this.parameterMetadata;
        }
        if (javaType.isAssignableFrom(QueryParameterBindings.class)) {
            return (T)this.parameterBindings;
        }
        if (javaType.isAssignableFrom(EntityManager.class)) {
            return (T)this.getSession();
        }
        if (javaType.isAssignableFrom(EntityManagerFactory.class)) {
            return (T)this.getSession().getFactory();
        }
        throw new PersistenceException("Unrecognized unwrap type [" + javaType.getName());
    }
    
    @Override
    public NativeQueryImplementor<R> setComment(final String comment) {
        super.setComment(comment);
        return this;
    }
    
    @Override
    public NativeQueryImplementor<R> addQueryHint(final String hint) {
        super.addQueryHint(hint);
        return this;
    }
    
    @Override
    protected void collectHints(final Map<String, Object> hints) {
        super.collectHints(hints);
        this.putIfNotNull(hints, "ru.elementcraft.commons.__libraries__.org.hibernate.lockMode", this.getLockOptions().getLockMode());
    }
    
    @Override
    protected void applySynchronizeSpacesHint(final Object value) {
        this.applySynchronizeSpace(value);
    }
    
    protected void applySynchronizeSpace(final Object value) {
        if (value instanceof String) {
            this.addSynchronizedQuerySpace((String)value);
        }
        else if (value instanceof Class) {
            this.addSynchronizedEntityClass((Class)value);
        }
        else if (value instanceof Object[]) {
            for (final Object element : (Object[])value) {
                this.applySynchronizeSpace(element);
            }
        }
        else if (value instanceof Iterable) {
            for (final Object element2 : (Iterable)value) {
                this.applySynchronizeSpace(element2);
            }
        }
    }
    
    @Override
    public NativeQueryImplementor<R> setParameter(final String name, final Object value) {
        super.setParameter(name, value);
        return this;
    }
    
    @Override
    public <P> NativeQueryImplementor<R> setParameter(final String name, final P value, final Class<P> javaTypeClass) {
        super.setParameter(name, value, javaTypeClass);
        return this;
    }
    
    @Override
    public <P> NativeQueryImplementor<R> setParameter(final String name, final P value, final BindableType<P> type) {
        super.setParameter(name, value, type);
        return this;
    }
    
    @Override
    public NativeQueryImplementor<R> setParameter(final String name, final Calendar value, final TemporalType temporalType) {
        super.setParameter(name, value, temporalType);
        return this;
    }
    
    @Override
    public NativeQueryImplementor<R> setParameter(final String name, final Instant value, final TemporalType temporalType) {
        super.setParameter(name, value, temporalType);
        return this;
    }
    
    @Override
    public NativeQueryImplementor<R> setParameter(final String name, final Date value, final TemporalType temporalType) {
        super.setParameter(name, value, temporalType);
        return this;
    }
    
    @Override
    public NativeQueryImplementor<R> setParameter(final int position, final Object value) {
        super.setParameter(position, value);
        return this;
    }
    
    @Override
    public <P> NativeQueryImplementor<R> setParameter(final int position, final P value, final Class<P> javaTypeClass) {
        super.setParameter(position, value, javaTypeClass);
        return this;
    }
    
    @Override
    public <P> NativeQueryImplementor<R> setParameter(final int position, final P value, final BindableType<P> type) {
        super.setParameter(position, value, type);
        return this;
    }
    
    @Override
    public NativeQueryImplementor<R> setParameter(final int position, final Instant value, final TemporalType temporalType) {
        super.setParameter(position, value, temporalType);
        return this;
    }
    
    @Override
    public NativeQueryImplementor<R> setParameter(final int position, final Calendar value, final TemporalType temporalType) {
        super.setParameter(position, value, temporalType);
        return this;
    }
    
    @Override
    public NativeQueryImplementor<R> setParameter(final int position, final Date value, final TemporalType temporalType) {
        super.setParameter(position, value, temporalType);
        return this;
    }
    
    @Override
    public <P> NativeQueryImplementor<R> setParameter(final QueryParameter<P> parameter, final P value) {
        super.setParameter(parameter, value);
        return this;
    }
    
    @Override
    public <P> NativeQueryImplementor<R> setParameter(final QueryParameter<P> parameter, final P value, final Class<P> javaTypeClass) {
        super.setParameter(parameter, value, javaTypeClass);
        return this;
    }
    
    @Override
    public <P> NativeQueryImplementor<R> setParameter(final QueryParameter<P> parameter, final P value, final BindableType<P> type) {
        super.setParameter(parameter, value, type);
        return this;
    }
    
    @Override
    public <P> NativeQueryImplementor<R> setParameter(final Parameter<P> parameter, final P value) {
        super.setParameter(parameter, value);
        return this;
    }
    
    @Override
    public NativeQueryImplementor<R> setParameter(final Parameter<Calendar> param, final Calendar value, final TemporalType temporalType) {
        super.setParameter(param, value, temporalType);
        return this;
    }
    
    @Override
    public NativeQueryImplementor<R> setParameter(final Parameter<Date> param, final Date value, final TemporalType temporalType) {
        super.setParameter(param, value, temporalType);
        return this;
    }
    
    @Override
    public NativeQueryImplementor<R> setParameterList(final String name, final Collection values) {
        super.setParameterList(name, values);
        return this;
    }
    
    @Override
    public <P> NativeQueryImplementor<R> setParameterList(final String name, final Collection<? extends P> values, final Class<P> javaTypeClass) {
        super.setParameterList(name, values, javaTypeClass);
        return this;
    }
    
    @Override
    public <P> NativeQueryImplementor<R> setParameterList(final String name, final Collection<? extends P> values, final BindableType<P> type) {
        super.setParameterList(name, values, type);
        return this;
    }
    
    @Override
    public NativeQueryImplementor<R> setParameterList(final String name, final Object[] values) {
        super.setParameterList(name, values);
        return this;
    }
    
    @Override
    public <P> NativeQueryImplementor<R> setParameterList(final String name, final P[] values, final Class<P> javaTypeClass) {
        super.setParameterList(name, values, javaTypeClass);
        return this;
    }
    
    @Override
    public <P> NativeQueryImplementor<R> setParameterList(final String name, final P[] values, final BindableType<P> type) {
        super.setParameterList(name, values, type);
        return this;
    }
    
    @Override
    public NativeQueryImplementor<R> setParameterList(final int position, final Collection values) {
        super.setParameterList(position, values);
        return this;
    }
    
    @Override
    public <P> NativeQueryImplementor<R> setParameterList(final int position, final Collection<? extends P> values, final Class<P> javaTypeClass) {
        super.setParameterList(position, values, javaTypeClass);
        return this;
    }
    
    @Override
    public <P> NativeQueryImplementor<R> setParameterList(final int position, final Collection<? extends P> values, final BindableType<P> type) {
        super.setParameterList(position, values, type);
        return this;
    }
    
    @Override
    public NativeQueryImplementor<R> setParameterList(final int position, final Object[] values) {
        super.setParameterList(position, values);
        return this;
    }
    
    @Override
    public <P> NativeQueryImplementor<R> setParameterList(final int position, final P[] values, final Class<P> javaTypeClass) {
        super.setParameterList(position, values, javaTypeClass);
        return this;
    }
    
    @Override
    public <P> NativeQueryImplementor<R> setParameterList(final int position, final P[] values, final BindableType<P> type) {
        super.setParameterList(position, values, type);
        return this;
    }
    
    @Override
    public <P> NativeQueryImplementor<R> setParameterList(final QueryParameter<P> parameter, final Collection<? extends P> values) {
        super.setParameterList(parameter, values);
        return this;
    }
    
    @Override
    public <P> NativeQueryImplementor<R> setParameterList(final QueryParameter<P> parameter, final Collection<? extends P> values, final Class<P> javaTypeClass) {
        super.setParameterList(parameter, values, javaTypeClass);
        return this;
    }
    
    @Override
    public <P> NativeQueryImplementor<R> setParameterList(final QueryParameter<P> parameter, final Collection<? extends P> values, final BindableType<P> type) {
        super.setParameterList(parameter, values, type);
        return this;
    }
    
    @Override
    public <P> NativeQueryImplementor<R> setParameterList(final QueryParameter<P> parameter, final P[] values) {
        super.setParameterList(parameter, values);
        return this;
    }
    
    @Override
    public <P> NativeQueryImplementor<R> setParameterList(final QueryParameter<P> parameter, final P[] values, final Class<P> javaTypeClass) {
        super.setParameterList(parameter, values, javaTypeClass);
        return this;
    }
    
    @Override
    public <P> NativeQueryImplementor<R> setParameterList(final QueryParameter<P> parameter, final P[] values, final BindableType<P> type) {
        super.setParameterList(parameter, values, type);
        return this;
    }
    
    @Override
    public NativeQueryImplementor<R> setProperties(final Map map) {
        super.setProperties(map);
        return this;
    }
    
    @Override
    public NativeQueryImplementor<R> setProperties(final Object bean) {
        super.setProperties(bean);
        return this;
    }
    
    @Deprecated
    @Override
    public <S> NativeQueryImplementor<S> setResultTransformer(final ResultTransformer<S> transformer) {
        return this.setTupleTransformer(transformer).setResultListTransformer((ResultListTransformer<S>)transformer);
    }
    
    @Override
    public NativeQueryImplementor<R> setMaxResults(final int maxResult) {
        super.setMaxResults(maxResult);
        return this;
    }
    
    @Override
    public NativeQueryImplementor<R> setFirstResult(final int startPosition) {
        super.setFirstResult(startPosition);
        return this;
    }
    
    @Override
    public Query<R> setOrder(final List<Order<? super R>> orderList) {
        throw new UnsupportedOperationException("Ordering not currently supported for native queries");
    }
    
    @Override
    public Query<R> setOrder(final Order<? super R> order) {
        throw new UnsupportedOperationException("Ordering not currently supported for native queries");
    }
    
    @Override
    public NativeQueryImplementor<R> setHint(final String hintName, final Object value) {
        super.setHint(hintName, value);
        return this;
    }
    
    private static class ParameterInterpretationImpl implements ParameterInterpretation
    {
        private final String sqlString;
        private final List<ParameterOccurrence> parameterList;
        private final Map<Integer, QueryParameterImplementor<?>> positionalParameters;
        private final Map<String, QueryParameterImplementor<?>> namedParameters;
        
        public ParameterInterpretationImpl(final ParameterRecognizerImpl parameterRecognizer) {
            this.sqlString = parameterRecognizer.getAdjustedSqlString();
            this.parameterList = parameterRecognizer.getParameterList();
            this.positionalParameters = parameterRecognizer.getPositionalQueryParameters();
            this.namedParameters = parameterRecognizer.getNamedQueryParameters();
        }
        
        @Override
        public List<ParameterOccurrence> getOrderedParameterOccurrences() {
            return this.parameterList;
        }
        
        @Override
        public ParameterMetadataImplementor toParameterMetadata(final SharedSessionContractImplementor session1) {
            if (CollectionHelper.isEmpty(this.positionalParameters) && CollectionHelper.isEmpty(this.namedParameters)) {
                return ParameterMetadataImpl.EMPTY;
            }
            return new ParameterMetadataImpl(this.positionalParameters, this.namedParameters);
        }
        
        @Override
        public String getAdjustedSqlString() {
            return this.sqlString;
        }
        
        @Override
        public String toString() {
            final StringBuilder buffer = new StringBuilder("ParameterInterpretationImpl (").append(this.sqlString).append(") : {");
            final String lineSeparator = System.lineSeparator();
            if (CollectionHelper.isNotEmpty(this.parameterList)) {
                for (int i = 0, size = this.parameterList.size(); i < size; ++i) {
                    buffer.append(lineSeparator).append("    ,");
                }
                buffer.setLength();
            }
            return buffer.append(lineSeparator).append("}").toString();
        }
    }
    
    @FunctionalInterface
    private interface ResultSetMappingHandler
    {
        boolean resolveResultSetMapping(final ResultSetMapping p0, final Consumer<String> p1, final ResultSetMappingResolutionContext p2);
    }
}
