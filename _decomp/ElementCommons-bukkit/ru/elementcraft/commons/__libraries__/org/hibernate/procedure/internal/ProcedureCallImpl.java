// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.procedure.internal;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.StoredProcedureQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SynchronizeableQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.NamedParametersNotSupportedException;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.ProcedureCall;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.ParameterMetadataImplementor;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TypedQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.MutationQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.CommonQueryContract;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SelectionQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.ScrollableResults;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ParameterMetadata;
import java.util.stream.Stream;
import java.util.Date;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import java.util.Calendar;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Parameter;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.FlushModeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.LockModeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.PersistenceException;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.NonUniqueResultException;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.NoResultException;
import ru.elementcraft.commons.__libraries__.org.hibernate.result.NoMoreReturnsException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.ScrollableResultsImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.ScrollMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.KeyedResultList;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.KeyedPage;
import ru.elementcraft.commons.__libraries__.org.hibernate.result.Output;
import ru.elementcraft.commons.__libraries__.org.hibernate.result.UpdateCountOutput;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.NoSuchParameterException;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.ParameterStrategyException;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TransactionRequiredException;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.NoMoreOutputsException;
import ru.elementcraft.commons.__libraries__.org.hibernate.result.ResultSetOutput;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.RootGraph;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.GraphSemantic;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.RootGraphImplementor;
import java.util.Collection;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterBinding;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcCallRefCursorExtractorImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQueryCall;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.CallableStatementSupport;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.result.internal.OutputsExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBinding;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcParameterBindingImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.JdbcParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.QueryParameter;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcParameterBindingsImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.ProcedureParameterMetadataImplementor;
import java.sql.CallableStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcCallRefCursorExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcCallParameterRegistration;
import java.util.IdentityHashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.BindableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.ProcedureParameterImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.procedure.ProcedureParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ParameterMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.Query;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.Order;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.OutputableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicTypeReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.FunctionReturnImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.ParameterStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.MutableQueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import java.util.List;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.NamedQueryMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.NamedCallableQueryMemento;
import java.util.function.Consumer;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.ProcedureOutputs;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.QueryOptionsImpl;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultSetMapping;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.result.spi.ResultContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.ProcedureCallImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.AbstractQuery;

public class ProcedureCallImpl<R> extends AbstractQuery<R> implements ProcedureCallImplementor<R>, ResultContext
{
    private static final Logger LOG;
    private final String procedureName;
    private FunctionReturnImpl<R> functionReturn;
    private final ProcedureParameterMetadataImpl parameterMetadata;
    private final ProcedureParamBindings paramBindings;
    private final ResultSetMapping resultSetMapping;
    private Set<String> synchronizedQuerySpaces;
    private final QueryOptionsImpl queryOptions;
    private ProcedureOutputsImpl outputs;
    private ProcedureOutputs procedureResult;
    
    public ProcedureCallImpl(final SharedSessionContractImplementor session, final String procedureName) {
        super(session);
        this.queryOptions = new QueryOptionsImpl();
        this.procedureName = procedureName;
        this.parameterMetadata = new ProcedureParameterMetadataImpl();
        this.paramBindings = new ProcedureParamBindings(this.parameterMetadata, this.getSessionFactory());
        this.resultSetMapping = ResultSetMapping.resolveResultSetMapping(procedureName, true, session.getSessionFactory());
        this.synchronizedQuerySpaces = null;
    }
    
    public ProcedureCallImpl(final SharedSessionContractImplementor session, final String procedureName, final Class<?>... resultClasses) {
        super(session);
        this.queryOptions = new QueryOptionsImpl();
        assert resultClasses != null && resultClasses.length > 0;
        this.procedureName = procedureName;
        this.parameterMetadata = new ProcedureParameterMetadataImpl();
        this.paramBindings = new ProcedureParamBindings(this.parameterMetadata, this.getSessionFactory());
        this.synchronizedQuerySpaces = new HashSet<String>();
        final String mappingId = procedureName + ":" + StringHelper.join(",", resultClasses);
        this.resultSetMapping = ResultSetMapping.resolveResultSetMapping(mappingId, session.getSessionFactory());
        final ResultSetMapping resultSetMapping = this.resultSetMapping;
        final Set<String> synchronizedQuerySpaces = this.synchronizedQuerySpaces;
        Objects.requireNonNull(synchronizedQuerySpaces);
        Util.resolveResultSetMappingClasses(resultClasses, resultSetMapping, (Consumer<String>)synchronizedQuerySpaces::add, () -> this.getSession().getFactory());
    }
    
    public ProcedureCallImpl(final SharedSessionContractImplementor session, final String procedureName, final String... resultSetMappingNames) {
        super(session);
        this.queryOptions = new QueryOptionsImpl();
        assert resultSetMappingNames != null && resultSetMappingNames.length > 0;
        this.procedureName = procedureName;
        this.parameterMetadata = new ProcedureParameterMetadataImpl();
        this.paramBindings = new ProcedureParamBindings(this.parameterMetadata, this.getSessionFactory());
        this.synchronizedQuerySpaces = new HashSet<String>();
        final String mappingId = procedureName + ":" + StringHelper.join(",", resultSetMappingNames);
        this.resultSetMapping = ResultSetMapping.resolveResultSetMapping(mappingId, session.getSessionFactory());
        final ResultSetMapping resultSetMapping = this.resultSetMapping;
        final Set<String> synchronizedQuerySpaces = this.synchronizedQuerySpaces;
        Objects.requireNonNull(synchronizedQuerySpaces);
        Util.resolveResultSetMappingNames(resultSetMappingNames, resultSetMapping, (Consumer<String>)synchronizedQuerySpaces::add, () -> this.getSession().getFactory());
    }
    
    ProcedureCallImpl(final SharedSessionContractImplementor session, final NamedCallableQueryMemento memento) {
        super(session);
        this.queryOptions = new QueryOptionsImpl();
        this.procedureName = memento.getCallableName();
        this.parameterMetadata = new ProcedureParameterMetadataImpl(memento, session);
        this.paramBindings = new ProcedureParamBindings(this.parameterMetadata, this.getSessionFactory());
        this.synchronizedQuerySpaces = CollectionHelper.makeCopy(memento.getQuerySpaces());
        this.resultSetMapping = ResultSetMapping.resolveResultSetMapping(memento.getRegistrationName(), session.getSessionFactory());
        final String[] resultSetMappingNames = memento.getResultSetMappingNames();
        final Class<?>[] resultSetMappingClasses = memento.getResultSetMappingClasses();
        final ResultSetMapping resultSetMapping = this.resultSetMapping;
        final Set<String> synchronizedQuerySpaces = this.synchronizedQuerySpaces;
        Objects.requireNonNull(synchronizedQuerySpaces);
        Util.resolveResultSetMappings(resultSetMappingNames, resultSetMappingClasses, resultSetMapping, (Consumer<String>)synchronizedQuerySpaces::add, () -> this.getSession().getFactory());
        this.applyOptions(memento);
    }
    
    ProcedureCallImpl(final SharedSessionContractImplementor session, final NamedCallableQueryMemento memento, final Class<?>... resultTypes) {
        super(session);
        this.queryOptions = new QueryOptionsImpl();
        this.procedureName = memento.getCallableName();
        this.parameterMetadata = new ProcedureParameterMetadataImpl(memento, session);
        this.paramBindings = new ProcedureParamBindings(this.parameterMetadata, this.getSessionFactory());
        this.synchronizedQuerySpaces = CollectionHelper.makeCopy(memento.getQuerySpaces());
        final String mappingId = this.procedureName + ":" + StringHelper.join(",", resultTypes);
        this.resultSetMapping = ResultSetMapping.resolveResultSetMapping(mappingId, session.getSessionFactory());
        final String[] resultSetMappingNames = null;
        final ResultSetMapping resultSetMapping = this.resultSetMapping;
        final Set<String> synchronizedQuerySpaces = this.synchronizedQuerySpaces;
        Objects.requireNonNull(synchronizedQuerySpaces);
        Util.resolveResultSetMappings(resultSetMappingNames, resultTypes, resultSetMapping, (Consumer<String>)synchronizedQuerySpaces::add, () -> this.getSession().getFactory());
        this.applyOptions(memento);
    }
    
    public ProcedureCallImpl(final SharedSessionContractImplementor session, final NamedCallableQueryMementoImpl memento, final String... resultSetMappingNames) {
        super(session);
        this.queryOptions = new QueryOptionsImpl();
        this.procedureName = memento.getCallableName();
        this.parameterMetadata = new ProcedureParameterMetadataImpl(memento, session);
        this.paramBindings = new ProcedureParamBindings(this.parameterMetadata, this.getSessionFactory());
        this.synchronizedQuerySpaces = CollectionHelper.makeCopy(memento.getQuerySpaces());
        final String mappingId = this.procedureName + ":" + StringHelper.join(",", resultSetMappingNames);
        this.resultSetMapping = ResultSetMapping.resolveResultSetMapping(mappingId, session.getSessionFactory());
        final Class[] resultSetMappingClasses = null;
        final ResultSetMapping resultSetMapping = this.resultSetMapping;
        final Set<String> synchronizedQuerySpaces = this.synchronizedQuerySpaces;
        Objects.requireNonNull(synchronizedQuerySpaces);
        Util.resolveResultSetMappings(resultSetMappingNames, resultSetMappingClasses, resultSetMapping, (Consumer<String>)synchronizedQuerySpaces::add, () -> this.getSession().getFactory());
        this.applyOptions(memento);
    }
    
    protected void applyOptions(final NamedCallableQueryMemento memento) {
        super.applyOptions(memento);
        if (memento.getHints() != null) {
            final Object callableFunction = memento.getHints().get("ru.elementcraft.commons.__libraries__.org.hibernate.callableFunction");
            if (callableFunction != null && Boolean.parseBoolean(callableFunction.toString())) {
                this.applyCallableFunctionHint();
            }
        }
    }
    
    private void applyCallableFunctionHint() {
        final List<Class<?>> resultTypes = new ArrayList<Class<?>>();
        this.resultSetMapping.visitResultBuilders((index, resultBuilder) -> resultTypes.add(resultBuilder.getJavaType()));
        final TypeConfiguration typeConfiguration = this.getSessionFactory().getTypeConfiguration();
        final BasicType<?> type;
        if (resultTypes.size() != 1 || (type = typeConfiguration.getBasicTypeForJavaType(resultTypes.get(0))) == null) {
            this.markAsFunctionCall(2012);
        }
        else {
            this.markAsFunctionCall(type);
        }
    }
    
    @Override
    public String getProcedureName() {
        return this.procedureName;
    }
    
    @Override
    public MutableQueryOptions getQueryOptions() {
        return this.queryOptions;
    }
    
    @Override
    public ProcedureParameterMetadataImpl getParameterMetadata() {
        return this.parameterMetadata;
    }
    
    @Override
    public QueryParameterBindings getQueryParameterBindings() {
        return this.paramBindings;
    }
    
    @Override
    public ParameterStrategy getParameterStrategy() {
        return this.getParameterMetadata().getParameterStrategy();
    }
    
    @Override
    public boolean isFunctionCall() {
        return this.functionReturn != null;
    }
    
    @Override
    public FunctionReturnImplementor<R> getFunctionReturn() {
        return this.functionReturn;
    }
    
    @Override
    public ProcedureCallImpl<R> markAsFunctionCall(final int sqlType) {
        this.functionReturn = new FunctionReturnImpl<R>(this, sqlType);
        return this;
    }
    
    @Override
    public ProcedureCallImpl<R> markAsFunctionCall(final Class<?> resultType) {
        final TypeConfiguration typeConfiguration = this.getSessionFactory().getTypeConfiguration();
        final BasicType<?> basicType = typeConfiguration.getBasicTypeForJavaType(resultType);
        if (basicType == null) {
            throw new IllegalArgumentException("Could not resolve a BasicType for the java type: " + resultType.getName());
        }
        return this.markAsFunctionCall(basicType);
    }
    
    @Override
    public ProcedureCallImpl<R> markAsFunctionCall(final BasicTypeReference<?> typeReference) {
        final BasicType<?> basicType = this.getSessionFactory().getTypeConfiguration().getBasicTypeRegistry().resolve(typeReference);
        if (basicType == null) {
            throw new IllegalArgumentException("Could not resolve a BasicType for the java type: " + typeReference.getName());
        }
        return this.markAsFunctionCall(basicType);
    }
    
    private ProcedureCallImpl<R> markAsFunctionCall(final BasicType<?> basicType) {
        if (this.resultSetMapping.getNumberOfResultBuilders() == 0) {
            this.resultSetMapping.addResultBuilder(new ScalarDomainResultBuilder<Object>(basicType.getExpressibleJavaType()));
        }
        this.functionReturn = new FunctionReturnImpl<R>(this, (OutputableType<R>)basicType);
        return this;
    }
    
    @Override
    public QueryParameterBindings getParameterBindings() {
        return this.paramBindings;
    }
    
    @Override
    public SessionFactoryImplementor getSessionFactory() {
        return this.getSession().getFactory();
    }
    
    @Override
    public Query<R> setOrder(final List<Order<? super R>> orderList) {
        throw new UnsupportedOperationException("Ordering not supported for stored procedure calls");
    }
    
    @Override
    public Query<R> setOrder(final Order<? super R> order) {
        throw new UnsupportedOperationException("Ordering not supported for stored procedure calls");
    }
    
    @Override
    public ProcedureCallImplementor<R> registerStoredProcedureParameter(final int position, final Class type, final ParameterMode mode) {
        this.getSession().checkOpen(true);
        try {
            this.registerParameter(position, (Class<Object>)type, mode);
        }
        catch (final HibernateException he) {
            throw this.getSession().getExceptionConverter().convert(he);
        }
        catch (final RuntimeException e) {
            this.getSession().markForRollbackOnly();
            throw e;
        }
        return this;
    }
    
    @Override
    public ProcedureCallImplementor<R> registerStoredProcedureParameter(final String parameterName, final Class type, final ParameterMode mode) {
        this.getSession().checkOpen(true);
        try {
            this.registerParameter(parameterName, (Class<Object>)type, mode);
        }
        catch (final HibernateException he) {
            throw this.getSession().getExceptionConverter().convert(he);
        }
        catch (final RuntimeException e) {
            this.getSession().markForRollbackOnly();
            throw e;
        }
        return this;
    }
    
    @Override
    public ProcedureCallImplementor<R> registerStoredProcedureParameter(final int position, final BasicTypeReference<?> type, final ParameterMode mode) {
        this.getSession().checkOpen(true);
        try {
            this.registerParameter(position, type, mode);
        }
        catch (final HibernateException he) {
            throw this.getSession().getExceptionConverter().convert(he);
        }
        catch (final RuntimeException e) {
            this.getSession().markForRollbackOnly();
            throw e;
        }
        return this;
    }
    
    @Override
    public ProcedureCallImplementor<R> registerStoredProcedureParameter(final String parameterName, final BasicTypeReference<?> type, final ParameterMode mode) {
        this.getSession().checkOpen(true);
        try {
            this.registerParameter(parameterName, type, mode);
        }
        catch (final HibernateException he) {
            throw this.getSession().getExceptionConverter().convert(he);
        }
        catch (final RuntimeException e) {
            this.getSession().markForRollbackOnly();
            throw e;
        }
        return this;
    }
    
    @Override
    public <T> ProcedureParameter<T> registerParameter(final int position, final Class<T> javaType, final ParameterMode mode) {
        final BindableType<T> parameterType = this.getSessionFactory().getMappingMetamodel().resolveParameterBindType(javaType);
        final ProcedureParameterImpl<T> procedureParameter = new ProcedureParameterImpl<T>(position, mode, this.getExpressibleJavaType(parameterType), parameterType);
        this.registerParameter(procedureParameter);
        return procedureParameter;
    }
    
    @Override
    public <T> ProcedureParameter<T> registerParameter(final int position, final BasicTypeReference<T> typeReference, final ParameterMode mode) {
        final BasicType<T> basicType = this.getSessionFactory().getTypeConfiguration().getBasicTypeRegistry().resolve(typeReference);
        final ProcedureParameterImpl<T> procedureParameter = new ProcedureParameterImpl<T>(position, mode, basicType.getJavaType(), basicType);
        this.registerParameter(procedureParameter);
        return procedureParameter;
    }
    
    private void registerParameter(final ProcedureParameterImplementor<?> parameter) {
        this.getParameterMetadata().registerParameter(parameter);
    }
    
    @Override
    public ProcedureParameterImplementor<?> getParameterRegistration(final int position) {
        return this.getParameterMetadata().getQueryParameter(position);
    }
    
    @Override
    public <T> ProcedureParameterImplementor<T> registerParameter(final String name, final Class<T> javaType, final ParameterMode mode) {
        final BindableType<T> parameterType = this.getSessionFactory().getMappingMetamodel().resolveParameterBindType(javaType);
        final ProcedureParameterImpl<T> parameter = new ProcedureParameterImpl<T>(name, mode, this.getExpressibleJavaType(parameterType), parameterType);
        this.registerParameter(parameter);
        return parameter;
    }
    
    private <T> Class<T> getExpressibleJavaType(final BindableType<T> parameterType) {
        if (parameterType == null) {
            return null;
        }
        final SqmExpressible<T> sqmExpressible = parameterType.resolveExpressible(this.getSessionFactory());
        assert sqmExpressible != null;
        return sqmExpressible.getExpressibleJavaType().getJavaTypeClass();
    }
    
    @Override
    public <T> ProcedureParameterImplementor<T> registerParameter(final String name, final BasicTypeReference<T> typeReference, final ParameterMode mode) {
        final BasicType<T> basicType = this.getSessionFactory().getTypeConfiguration().getBasicTypeRegistry().resolve(typeReference);
        final ProcedureParameterImpl<T> parameter = new ProcedureParameterImpl<T>(name, mode, basicType.getJavaType(), basicType);
        this.registerParameter(parameter);
        return parameter;
    }
    
    @Override
    public ProcedureParameterImplementor<?> getParameterRegistration(final String name) {
        return this.getParameterMetadata().getQueryParameter(name);
    }
    
    @Override
    public List getRegisteredParameters() {
        return this.getParameterMetadata().getRegistrationsAsList();
    }
    
    @Override
    public ProcedureOutputs getOutputs() {
        if (this.outputs == null) {
            this.outputs = this.buildOutputs();
        }
        return this.outputs;
    }
    
    private ProcedureOutputsImpl buildOutputs() {
        final CallableStatementSupport callableStatementSupport = this.getSession().getJdbcServices().getJdbcEnvironment().getDialect().getCallableStatementSupport();
        final JdbcOperationQueryCall call = callableStatementSupport.interpretCall(this);
        final Map<ProcedureParameter<?>, JdbcCallParameterRegistration> parameterRegistrations = new IdentityHashMap<ProcedureParameter<?>, JdbcCallParameterRegistration>();
        final List<JdbcCallRefCursorExtractor> refCursorExtractors = new ArrayList<JdbcCallRefCursorExtractor>();
        if (call.getFunctionReturn() != null) {
            parameterRegistrations.put(this.functionReturn, call.getFunctionReturn());
            final JdbcCallRefCursorExtractorImpl refCursorExtractor = call.getFunctionReturn().getRefCursorExtractor();
            if (refCursorExtractor != null) {
                refCursorExtractors.add(refCursorExtractor);
            }
        }
        final List<? extends ProcedureParameterImplementor<?>> registrations = this.getParameterMetadata().getRegistrationsAsList();
        final List<JdbcCallParameterRegistration> jdbcParameters = call.getParameterRegistrations();
        for (int i = 0; i < registrations.size(); ++i) {
            final JdbcCallParameterRegistration jdbcCallParameterRegistration = jdbcParameters.get(i);
            parameterRegistrations.put((ProcedureParameter)registrations.get(i), jdbcCallParameterRegistration);
            final JdbcCallRefCursorExtractorImpl refCursorExtractor2 = jdbcCallParameterRegistration.getRefCursorExtractor();
            if (refCursorExtractor2 != null) {
                refCursorExtractors.add(refCursorExtractor2);
            }
        }
        ProcedureCallImpl.LOG.debugf("Preparing procedure call : %s", call);
        final String sqlString = call.getSqlString();
        final CallableStatement statement = (CallableStatement)this.getSession().getJdbcCoordinator().getStatementPreparer().prepareStatement(sqlString, true);
        try {
            callableStatementSupport.registerParameters(this.procedureName, call, statement, this.parameterMetadata, this.getSession());
            final JdbcParameterBindings jdbcParameterBindings = new JdbcParameterBindingsImpl(parameterRegistrations.size());
            for (final Map.Entry<ProcedureParameter<?>, JdbcCallParameterRegistration> entry : parameterRegistrations.entrySet()) {
                final JdbcCallParameterRegistration registration = entry.getValue();
                if (registration.getParameterBinder() != null) {
                    final ProcedureParameter<?> parameter = entry.getKey();
                    final QueryParameterBinding<?> binding = this.getParameterBindings().getBinding(parameter);
                    if (!binding.isBound()) {
                        if (parameter.getPosition() == null) {
                            throw new IllegalArgumentException("The parameter named [" + parameter + "] was not set! You need to call the setParameter method.");
                        }
                        throw new IllegalArgumentException("The parameter at position [" + parameter + "] was not set! You need to call the setParameter method.");
                    }
                    else {
                        final JdbcMapping parameterType = (JdbcMapping)registration.getParameterType();
                        final Object bindValue = binding.getBindValue();
                        jdbcParameterBindings.addBinding((JdbcParameter)registration.getParameterBinder(), new JdbcParameterBindingImpl(parameterType, parameterType.convertToRelationalValue(bindValue)));
                    }
                }
            }
            final ExecutionContext executionContext = new OutputsExecutionContext(this.getSession());
            int paramBindingPosition = (call.getFunctionReturn() == null) ? 1 : 2;
            for (final JdbcParameterBinder parameterBinder : call.getParameterBinders()) {
                parameterBinder.bindParameterValue(statement, paramBindingPosition, jdbcParameterBindings, executionContext);
                ++paramBindingPosition;
            }
        }
        catch (final SQLException e) {
            this.getSession().getJdbcCoordinator().getLogicalConnection().getResourceRegistry().release(statement);
            throw this.getSession().getJdbcServices().getSqlExceptionHelper().convert(e, "Error registering CallableStatement parameters", this.procedureName);
        }
        return new ProcedureOutputsImpl(this, parameterRegistrations, refCursorExtractors.toArray(new JdbcCallRefCursorExtractor[0]), statement, sqlString);
    }
    
    @Override
    public String getQueryString() {
        return null;
    }
    
    protected Set<String> synchronizedQuerySpaces() {
        if (this.synchronizedQuerySpaces == null) {
            this.synchronizedQuerySpaces = new HashSet<String>();
        }
        return this.synchronizedQuerySpaces;
    }
    
    @Override
    public Set<String> getSynchronizedQuerySpaces() {
        if (this.synchronizedQuerySpaces == null) {
            return Collections.emptySet();
        }
        return Collections.unmodifiableSet((Set<? extends String>)this.synchronizedQuerySpaces);
    }
    
    @Override
    public ProcedureCallImplementor<R> addSynchronizedQuerySpace(final String querySpace) {
        this.synchronizedQuerySpaces().add(querySpace);
        return this;
    }
    
    @Override
    public ProcedureCallImplementor<R> addSynchronizedEntityName(final String entityName) {
        final EntityPersister entityDescriptor = this.getSession().getFactory().getRuntimeMetamodels().getMappingMetamodel().getEntityDescriptor(entityName);
        this.addSynchronizedQuerySpaces(entityDescriptor);
        return this;
    }
    
    protected void addSynchronizedQuerySpaces(final EntityPersister persister) {
        this.synchronizedQuerySpaces().addAll(Arrays.asList((String[])persister.getQuerySpaces()));
    }
    
    @Override
    public ProcedureCallImplementor<R> addSynchronizedEntityClass(final Class entityClass) {
        final EntityPersister entityDescriptor = this.getSession().getFactory().getRuntimeMetamodels().getMappingMetamodel().getEntityDescriptor(entityClass);
        this.addSynchronizedQuerySpaces(entityDescriptor);
        return this;
    }
    
    @Override
    public NamedCallableQueryMemento toMemento(final String name) {
        return new NamedCallableQueryMementoImpl(name, this.procedureName, this.getParameterStrategy(), toParameterMementos(this.parameterMetadata), null, null, this.getSynchronizedQuerySpaces(), this.isCacheable(), this.getCacheRegion(), this.getCacheMode(), this.getHibernateFlushMode(), this.isReadOnly(), this.getTimeout(), this.getFetchSize(), this.getComment(), this.getHints());
    }
    
    private static List<NamedCallableQueryMemento.ParameterMemento> toParameterMementos(final ProcedureParameterMetadataImpl parameterMetadata) {
        if (parameterMetadata.getParameterStrategy() == ParameterStrategy.UNKNOWN) {
            return Collections.emptyList();
        }
        final List<NamedCallableQueryMemento.ParameterMemento> mementos = new ArrayList<NamedCallableQueryMemento.ParameterMemento>();
        parameterMetadata.visitRegistrations(queryParameter -> mementos.add(NamedCallableQueryMementoImpl.ParameterMementoImpl.fromRegistration((ProcedureParameterImplementor<Object>)queryParameter)));
        return mementos;
    }
    
    @Override
    protected void applyGraph(final RootGraphImplementor<?> entityGraph, final GraphSemantic graphSemantic) {
        throw new IllegalStateException("EntityGraph hints are not supported for ProcedureCall/StoredProcedureQuery");
    }
    
    @Override
    public Query<R> applyGraph(final RootGraph graph, final GraphSemantic semantic) {
        throw new IllegalStateException("EntityGraph hints are not supported for ProcedureCall/StoredProcedureQuery");
    }
    
    @Override
    public boolean execute() {
        try {
            return this.outputs().getCurrent() instanceof ResultSetOutput;
        }
        catch (final NoMoreOutputsException e) {
            return false;
        }
        catch (final HibernateException he) {
            throw this.getSession().getExceptionConverter().convert(he);
        }
        catch (final RuntimeException e2) {
            this.getSession().markForRollbackOnly();
            throw e2;
        }
    }
    
    protected ProcedureOutputs outputs() {
        if (this.procedureResult == null) {
            this.procedureResult = this.getOutputs();
        }
        return this.procedureResult;
    }
    
    @Override
    protected int doExecuteUpdate() {
        if (!this.getSession().isTransactionInProgress()) {
            throw new TransactionRequiredException("ru.elementcraft.commons.__libraries__.jakarta.persistence.Query.executeUpdate requires active transaction");
        }
        try {
            this.execute();
            return this.getUpdateCount();
        }
        finally {
            this.outputs().release();
        }
    }
    
    @Override
    public Object getOutputParameterValue(final int position) {
        try {
            return this.outputs().getOutputParameterValue(position);
        }
        catch (final ParameterStrategyException e) {
            throw new IllegalArgumentException("Invalid mix of named and positional parameters", e);
        }
        catch (final NoSuchParameterException e2) {
            throw new IllegalArgumentException(e2.getMessage(), e2);
        }
    }
    
    @Override
    public Object getOutputParameterValue(final String parameterName) {
        try {
            return this.outputs().getOutputParameterValue(parameterName);
        }
        catch (final ParameterStrategyException e) {
            throw new IllegalArgumentException("Invalid mix of named and positional parameters", e);
        }
        catch (final NoSuchParameterException e2) {
            throw new IllegalArgumentException(e2.getMessage(), e2);
        }
    }
    
    @Override
    public boolean hasMoreResults() {
        return this.outputs().goToNext() && this.outputs().getCurrent() instanceof ResultSetOutput;
    }
    
    @Override
    public int getUpdateCount() {
        try {
            final Output rtn = this.outputs().getCurrent();
            if (rtn == null) {
                return -1;
            }
            if (rtn instanceof UpdateCountOutput) {
                return ((UpdateCountOutput)rtn).getUpdateCount();
            }
            return -1;
        }
        catch (final NoMoreOutputsException e) {
            return -1;
        }
        catch (final HibernateException he) {
            throw this.getSession().getExceptionConverter().convert(he);
        }
        catch (final RuntimeException e2) {
            this.getSession().markForRollbackOnly();
            throw e2;
        }
    }
    
    @Override
    protected List<R> doList() {
        if (this.getMaxResults() == 0) {
            return Collections.emptyList();
        }
        try {
            final Output rtn = this.outputs().getCurrent();
            if (!(rtn instanceof ResultSetOutput)) {
                throw new IllegalStateException("Current CallableStatement was not a ResultSet, but getResultList was called");
            }
            return ((ResultSetOutput)rtn).getResultList();
        }
        catch (final NoMoreOutputsException e) {
            return null;
        }
        catch (final HibernateException he) {
            throw this.getSession().getExceptionConverter().convert(he);
        }
        catch (final RuntimeException e2) {
            this.getSession().markForRollbackOnly();
            throw e2;
        }
    }
    
    @Override
    public long getResultCount() {
        throw new UnsupportedOperationException("getResultCount() not implemented for ProcedureCall/StoredProcedureQuery");
    }
    
    @Override
    public KeyedResultList<R> getKeyedResultList(final KeyedPage<R> page) {
        throw new UnsupportedOperationException("getKeyedResultList() not implemented for ProcedureCall/StoredProcedureQuery");
    }
    
    @Override
    public ScrollableResultsImplementor<R> scroll(final ScrollMode scrollMode) {
        throw new UnsupportedOperationException("scroll() is not implemented for ProcedureCall/StoredProcedureQuery");
    }
    
    @Override
    protected ScrollableResultsImplementor<R> doScroll(final ScrollMode scrollMode) {
        throw new UnsupportedOperationException("scroll() is not implemented for ProcedureCall/StoredProcedureQuery");
    }
    
    @Override
    public List<R> getResultList() {
        if (this.getMaxResults() == 0) {
            return Collections.EMPTY_LIST;
        }
        try {
            final Output rtn = this.outputs().getCurrent();
            if (!(rtn instanceof ResultSetOutput)) {
                throw new IllegalStateException("Current CallableStatement ou was not a ResultSet, but getResultList was called");
            }
            return ((ResultSetOutput)rtn).getResultList();
        }
        catch (final NoMoreReturnsException e) {
            return null;
        }
        catch (final HibernateException he) {
            throw this.getSession().getExceptionConverter().convert(he);
        }
        catch (final RuntimeException e2) {
            this.getSession().markForRollbackOnly();
            throw e2;
        }
    }
    
    @Override
    public R getSingleResult() {
        final List<R> resultList = this.getResultList();
        if (resultList == null || resultList.isEmpty()) {
            throw new NoResultException(String.format("Call to stored procedure [%s] returned no results", this.getProcedureName()));
        }
        if (resultList.size() > 1) {
            throw new NonUniqueResultException(String.format("Call to stored procedure [%s] returned multiple results", this.getProcedureName()));
        }
        return resultList.get(0);
    }
    
    @Override
    public R getSingleResultOrNull() {
        final List<R> resultList = this.getResultList();
        if (resultList == null || resultList.isEmpty()) {
            return null;
        }
        if (resultList.size() > 1) {
            throw new NonUniqueResultException(String.format("Call to stored procedure [%s] returned multiple results", this.getProcedureName()));
        }
        return resultList.get(0);
    }
    
    @Override
    public <T> T unwrap(final Class<T> cls) {
        if (cls.isInstance(this)) {
            return (T)this;
        }
        if (cls.isInstance(this.parameterMetadata)) {
            return (T)this.parameterMetadata;
        }
        if (cls.isInstance(this.paramBindings)) {
            return (T)this.paramBindings;
        }
        if (cls.isInstance(this.queryOptions)) {
            return (T)this.queryOptions;
        }
        if (cls.isInstance(this.getSession())) {
            return (T)this.getSession();
        }
        if (ProcedureOutputs.class.isAssignableFrom(cls)) {
            return (T)this.getOutputs();
        }
        throw new PersistenceException("Unrecognized unwrap type : " + cls.getName());
    }
    
    @Override
    public QueryImplementor<R> setLockMode(final String alias, final LockMode lockMode) {
        throw new IllegalStateException("Illegal attempt to set lock mode for a procedure calls");
    }
    
    @Override
    public ProcedureCallImplementor<R> setLockMode(final LockModeType lockMode) {
        throw new IllegalStateException("Illegal attempt to set lock mode for a procedure calls");
    }
    
    @Override
    public LockModeType getLockMode() {
        throw new IllegalStateException("Illegal attempt to get lock mode on a native-query");
    }
    
    @Override
    public QueryImplementor<R> setLockOptions(final LockOptions lockOptions) {
        throw new UnsupportedOperationException("setLockOptions does not apply to procedure calls");
    }
    
    @Override
    public ProcedureCallImplementor<R> setHint(final String hintName, final Object value) {
        if ("ru.elementcraft.commons.__libraries__.org.hibernate.callableFunction".equals(hintName)) {
            if (value != null && Boolean.parseBoolean(value.toString())) {
                this.applyCallableFunctionHint();
            }
        }
        else {
            super.setHint(hintName, value);
        }
        return this;
    }
    
    @Override
    public ProcedureCallImplementor<R> setFlushMode(final FlushModeType flushModeType) {
        super.setFlushMode(flushModeType);
        return this;
    }
    
    @Override
    public <P> ProcedureCallImplementor<R> setParameter(final QueryParameter<P> parameter, final P value) {
        super.setParameter(parameter, value);
        return this;
    }
    
    @Override
    public <P> ProcedureCallImplementor<R> setParameter(final Parameter<P> parameter, final P value) {
        super.setParameter(parameter, value);
        return this;
    }
    
    @Override
    public ProcedureCallImplementor<R> setParameter(final String name, final Object value) {
        super.setParameter(name, value);
        return this;
    }
    
    @Override
    public ProcedureCallImplementor<R> setParameter(final int position, final Object value) {
        super.setParameter(position, value);
        return this;
    }
    
    @Override
    public <P> ProcedureCallImplementor<R> setParameter(final QueryParameter<P> parameter, final P value, final BindableType<P> type) {
        super.setParameter(parameter, value, type);
        return this;
    }
    
    @Override
    public <P> ProcedureCallImplementor<R> setParameter(final String name, final P value, final BindableType<P> type) {
        super.setParameter(name, value, type);
        return this;
    }
    
    @Override
    public <P> ProcedureCallImplementor<R> setParameter(final int position, final P value, final BindableType<P> type) {
        super.setParameter(position, value, type);
        return this;
    }
    
    @Override
    public ProcedureCallImplementor<R> setParameter(final Parameter<Calendar> parameter, final Calendar value, final TemporalType temporalPrecision) {
        super.setParameter(parameter, value, temporalPrecision);
        return this;
    }
    
    @Override
    public ProcedureCallImplementor<R> setParameter(final Parameter<Date> parameter, final Date value, final TemporalType temporalPrecision) {
        super.setParameter(parameter, value, temporalPrecision);
        return this;
    }
    
    @Override
    public ProcedureCallImplementor<R> setParameter(final String name, final Calendar value, final TemporalType temporalPrecision) {
        super.setParameter(name, value, temporalPrecision);
        return this;
    }
    
    @Override
    public ProcedureCallImplementor<R> setParameter(final String name, final Date value, final TemporalType temporalPrecision) {
        super.setParameter(name, value, temporalPrecision);
        return this;
    }
    
    @Override
    public ProcedureCallImplementor<R> setParameter(final int position, final Calendar value, final TemporalType temporalPrecision) {
        super.setParameter(position, value, temporalPrecision);
        return this;
    }
    
    @Override
    public ProcedureCallImplementor<R> setParameter(final int position, final Date value, final TemporalType temporalPrecision) {
        super.setParameter(position, value, temporalPrecision);
        return this;
    }
    
    @Override
    public Stream<R> getResultStream() {
        return this.getResultList().stream();
    }
    
    @Override
    public Stream stream() {
        return this.getResultStream();
    }
    
    public ResultSetMapping getResultSetMapping() {
        return this.resultSetMapping;
    }
    
    static {
        LOG = Logger.getLogger(ProcedureCallImpl.class);
    }
}
