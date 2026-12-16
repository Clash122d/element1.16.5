// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.Remove;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.internal.ParameterParser;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.spi.ParameterRecognizer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SecondPass;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.SqlResultSetMappings;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.CacheModeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.FlushModeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.CacheMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.internal.NamedHqlQueryDefinitionImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.HQLSelect;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.NamedNativeQueries;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.NamedQueries;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import java.util.Iterator;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.internal.NamedProcedureCallDefinitionImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.annotationfactory.AnnotationFactory;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ParameterMode;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.annotationfactory.AnnotationDescriptor;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.NamedStoredProcedureQuery;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.QueryHint;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.StoredProcedureParameter;
import java.util.ArrayList;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.query.NamedProcedureCallDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.DeprecationLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.SqlResultSetMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.query.NamedResultSetMappingDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.query.SqlResultSetMappingDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.SQLSelect;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.query.NamedNativeQueryDefinition;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.query.NamedNativeQueryDefinitionBuilder;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.NamedNativeQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.query.NamedHqlQueryDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.AnnotationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.NamedQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public abstract class QueryBinder
{
    private static final CoreMessageLogger LOG;
    
    public static void bindQuery(final NamedQuery namedQuery, final MetadataBuildingContext context, final boolean isDefault) {
        if (namedQuery == null) {
            return;
        }
        final String queryName = namedQuery.name();
        final String queryString = namedQuery.query();
        if (queryName.isEmpty()) {
            throw new AnnotationException("Class or package level '@NamedQuery' annotation must specify a 'name'");
        }
        if (QueryBinder.LOG.isDebugEnabled()) {
            QueryBinder.LOG.debugf("Binding named query: %s => %s", queryName, queryString);
        }
        final QueryHintDefinition hints = new QueryHintDefinition(queryName, namedQuery.hints());
        final NamedHqlQueryDefinition queryMapping = new NamedHqlQueryDefinition.Builder(queryName).setHqlString(queryString).setCacheable(hints.getCacheability()).setCacheMode(hints.getCacheMode()).setCacheRegion(hints.getString("ru.elementcraft.commons.__libraries__.org.hibernate.cacheRegion")).setTimeout(hints.getTimeout()).setFetchSize(hints.getInteger("ru.elementcraft.commons.__libraries__.org.hibernate.fetchSize")).setFlushMode(hints.getFlushMode()).setReadOnly(hints.getBooleanWrapper("ru.elementcraft.commons.__libraries__.org.hibernate.readOnly")).setLockOptions(hints.determineLockOptions(namedQuery)).setComment(hints.getString("ru.elementcraft.commons.__libraries__.org.hibernate.comment")).build();
        if (isDefault) {
            context.getMetadataCollector().addDefaultQuery(queryMapping);
        }
        else {
            context.getMetadataCollector().addNamedQuery(queryMapping);
        }
    }
    
    public static void bindNativeQuery(final NamedNativeQuery namedNativeQuery, final MetadataBuildingContext context, final boolean isDefault) {
        if (namedNativeQuery == null) {
            return;
        }
        final String registrationName = namedNativeQuery.name();
        final String queryString = namedNativeQuery.query();
        if (registrationName.isEmpty()) {
            throw new AnnotationException("Class or package level '@NamedNativeQuery' annotation must specify a 'name'");
        }
        final QueryHintDefinition hints = new QueryHintDefinition(registrationName, namedNativeQuery.hints());
        final String resultSetMappingName = namedNativeQuery.resultSetMapping();
        final String resultSetMappingClassName = Void.TYPE.equals(namedNativeQuery.resultClass()) ? null : namedNativeQuery.resultClass().getName();
        final NamedNativeQueryDefinitionBuilder builder = new NamedNativeQueryDefinitionBuilder(registrationName).setSqlString(queryString).setResultSetMappingName(resultSetMappingName).setResultSetMappingClassName(resultSetMappingClassName).setQuerySpaces(null).setCacheable(hints.getCacheability()).setCacheMode(hints.getCacheMode()).setCacheRegion(hints.getString("ru.elementcraft.commons.__libraries__.org.hibernate.cacheRegion")).setTimeout(hints.getTimeout()).setFetchSize(hints.getInteger("ru.elementcraft.commons.__libraries__.org.hibernate.fetchSize")).setFlushMode(hints.getFlushMode()).setReadOnly(hints.getBooleanWrapper("ru.elementcraft.commons.__libraries__.org.hibernate.readOnly")).setComment(hints.getString("ru.elementcraft.commons.__libraries__.org.hibernate.comment")).addHints(hints.getHintsMap());
        final NamedNativeQueryDefinition queryDefinition = builder.build();
        if (QueryBinder.LOG.isDebugEnabled()) {
            QueryBinder.LOG.debugf("Binding named native query: %s => %s", queryDefinition.getRegistrationName(), queryDefinition.getSqlQueryString());
        }
        if (isDefault) {
            context.getMetadataCollector().addDefaultNamedNativeQuery(queryDefinition);
        }
        else {
            context.getMetadataCollector().addNamedNativeQuery(queryDefinition);
        }
    }
    
    public static void bindNativeQuery(final String name, final SQLSelect sqlSelect, final XClass annotatedClass, final MetadataBuildingContext context) {
        final NamedNativeQueryDefinitionBuilder builder = new NamedNativeQueryDefinitionBuilder(name).setFlushMode(FlushMode.MANUAL).setSqlString(sqlSelect.sql()).setQuerySpaces(CollectionHelper.setOf(sqlSelect.querySpaces()));
        if (annotatedClass != null) {
            builder.setResultSetMappingClassName(annotatedClass.getName());
        }
        final SqlResultSetMapping resultSetMapping = sqlSelect.resultSetMapping();
        if (resultSetMapping.columns().length != 0 || resultSetMapping.entities().length != 0 || resultSetMapping.classes().length != 0) {
            context.getMetadataCollector().addResultSetMapping(SqlResultSetMappingDescriptor.from(resultSetMapping, name));
            builder.setResultSetMappingName(name);
        }
        context.getMetadataCollector().addNamedNativeQuery(builder.build());
    }
    
    public static void bindNativeQuery(final ru.elementcraft.commons.__libraries__.org.hibernate.annotations.NamedNativeQuery namedNativeQuery, final MetadataBuildingContext context) {
        if (namedNativeQuery == null) {
            return;
        }
        final String registrationName = namedNativeQuery.name();
        if (registrationName.isEmpty()) {
            throw new AnnotationException("Class or package level '@NamedNativeQuery' annotation must specify a 'name'");
        }
        final String resultSetMappingName = namedNativeQuery.resultSetMapping();
        final String resultSetMappingClassName = Void.TYPE.equals(namedNativeQuery.resultClass()) ? null : namedNativeQuery.resultClass().getName();
        final NamedNativeQueryDefinitionBuilder builder = new NamedNativeQueryDefinitionBuilder(registrationName).setSqlString(namedNativeQuery.query()).setResultSetMappingName(resultSetMappingName).setResultSetMappingClassName(resultSetMappingClassName).setCacheable(namedNativeQuery.cacheable()).setCacheRegion(StringHelper.nullIfEmpty(namedNativeQuery.cacheRegion())).setCacheMode(getCacheMode(namedNativeQuery)).setTimeout((namedNativeQuery.timeout() < 0) ? null : Integer.valueOf(namedNativeQuery.timeout())).setFetchSize((namedNativeQuery.fetchSize() < 0) ? null : Integer.valueOf(namedNativeQuery.fetchSize())).setFlushMode(getFlushMode(namedNativeQuery.flushMode())).setReadOnly(namedNativeQuery.readOnly()).setQuerySpaces(CollectionHelper.setOf(namedNativeQuery.querySpaces())).setComment(StringHelper.nullIfEmpty(namedNativeQuery.comment()));
        if (namedNativeQuery.callable()) {
            final NamedProcedureCallDefinition definition = createStoredProcedure(builder, context, () -> illegalCallSyntax(namedNativeQuery));
            context.getMetadataCollector().addNamedProcedureCallDefinition(definition);
            DeprecationLogger.DEPRECATION_LOGGER.warn("Marking named native queries as callable is no longer supported; use '@jakarta.persistence.NamedStoredProcedureQuery' instead. Ignoring.");
        }
        else {
            final NamedNativeQueryDefinition queryDefinition = builder.build();
            if (QueryBinder.LOG.isDebugEnabled()) {
                QueryBinder.LOG.debugf("Binding named native query: %s => %s", queryDefinition.getRegistrationName(), queryDefinition.getSqlQueryString());
            }
            context.getMetadataCollector().addNamedNativeQuery(queryDefinition);
        }
    }
    
    public static NamedProcedureCallDefinition createStoredProcedure(final NamedNativeQueryDefinitionBuilder builder, final MetadataBuildingContext context, final Supplier<RuntimeException> exceptionProducer) {
        final List<StoredProcedureParameter> storedProcedureParameters = new ArrayList<StoredProcedureParameter>();
        final List<QueryHint> queryHints = new ArrayList<QueryHint>();
        final String sqlString = builder.getSqlString().trim();
        if (!sqlString.startsWith("{") || !sqlString.endsWith("}")) {
            throw exceptionProducer.get();
        }
        final JdbcCall jdbcCall = parseJdbcCall(sqlString, exceptionProducer);
        final AnnotationDescriptor descriptor = new AnnotationDescriptor(NamedStoredProcedureQuery.class);
        descriptor.setValue("name", builder.getName());
        descriptor.setValue("procedureName", jdbcCall.callableName);
        for (final String parameterName : jdbcCall.parameters) {
            final AnnotationDescriptor parameterDescriptor = new AnnotationDescriptor(StoredProcedureParameter.class);
            parameterDescriptor.setValue("name", parameterName);
            parameterDescriptor.setValue("mode", ParameterMode.IN);
            final String typeName = builder.getParameterTypes().get(parameterName);
            if (typeName == null) {
                parameterDescriptor.setValue("type", Object.class);
            }
            else {
                final BasicType<Object> registeredType = context.getBootstrapContext().getTypeConfiguration().getBasicTypeRegistry().getRegisteredType(typeName);
                parameterDescriptor.setValue("type", registeredType.getJavaType());
            }
            storedProcedureParameters.add(AnnotationFactory.create(parameterDescriptor));
        }
        descriptor.setValue("parameters", storedProcedureParameters.toArray(new StoredProcedureParameter[storedProcedureParameters.size()]));
        if (builder.getResultSetMappingName() != null) {
            descriptor.setValue("resultSetMappings", new String[] { builder.getResultSetMappingName() });
        }
        else {
            descriptor.setValue("resultSetMappings", new String[0]);
        }
        if (builder.getResultSetMappingClassName() != null) {
            descriptor.setValue("resultClasses", new Class[] { context.getBootstrapContext().getClassLoaderAccess().classForName(builder.getResultSetMappingClassName()) });
        }
        else {
            descriptor.setValue("resultClasses", new Class[0]);
        }
        if (builder.getQuerySpaces() != null) {
            final AnnotationDescriptor hintDescriptor = new AnnotationDescriptor(QueryHint.class);
            hintDescriptor.setValue("name", "ru.elementcraft.commons.__libraries__.org.hibernate.query.native.spaces");
            hintDescriptor.setValue("value", String.join(" ", builder.getQuerySpaces()));
            queryHints.add(AnnotationFactory.create(hintDescriptor));
        }
        if (jdbcCall.resultParameter) {
            final AnnotationDescriptor hintDescriptor2 = new AnnotationDescriptor(QueryHint.class);
            hintDescriptor2.setValue("name", "ru.elementcraft.commons.__libraries__.org.hibernate.callableFunction");
            hintDescriptor2.setValue("value", "true");
            queryHints.add(AnnotationFactory.create(hintDescriptor2));
        }
        descriptor.setValue("hints", queryHints.toArray(new QueryHint[queryHints.size()]));
        return new NamedProcedureCallDefinitionImpl(AnnotationFactory.create(descriptor));
    }
    
    public static void bindQueries(final NamedQueries namedQueries, final MetadataBuildingContext context, final boolean isDefault) {
        if (namedQueries != null) {
            for (final NamedQuery namedQuery : namedQueries.value()) {
                bindQuery(namedQuery, context, isDefault);
            }
        }
    }
    
    public static void bindNativeQueries(final NamedNativeQueries namedNativeQueries, final MetadataBuildingContext context, final boolean isDefault) {
        if (namedNativeQueries != null) {
            for (final NamedNativeQuery namedNativeQuery : namedNativeQueries.value()) {
                bindNativeQuery(namedNativeQuery, context, isDefault);
            }
        }
    }
    
    public static void bindNativeQueries(final ru.elementcraft.commons.__libraries__.org.hibernate.annotations.NamedNativeQueries namedNativeQueries, final MetadataBuildingContext context) {
        if (namedNativeQueries != null) {
            for (final ru.elementcraft.commons.__libraries__.org.hibernate.annotations.NamedNativeQuery namedNativeQuery : namedNativeQueries.value()) {
                bindNativeQuery(namedNativeQuery, context);
            }
        }
    }
    
    public static void bindQuery(final String name, final HQLSelect hqlSelect, final MetadataBuildingContext context) {
        final NamedHqlQueryDefinition hqlQueryDefinition = new NamedHqlQueryDefinition.Builder(name).setFlushMode(FlushMode.MANUAL).setHqlString(hqlSelect.query()).build();
        context.getMetadataCollector().addNamedQuery(hqlQueryDefinition);
    }
    
    public static void bindQuery(final ru.elementcraft.commons.__libraries__.org.hibernate.annotations.NamedQuery namedQuery, final MetadataBuildingContext context) {
        if (namedQuery == null) {
            return;
        }
        final String registrationName = namedQuery.name();
        if (registrationName.isEmpty()) {
            throw new AnnotationException("Class or package level '@NamedQuery' annotation must specify a 'name'");
        }
        final NamedHqlQueryDefinition.Builder builder = new NamedHqlQueryDefinition.Builder(registrationName).setHqlString(namedQuery.query()).setCacheable(namedQuery.cacheable()).setCacheRegion(StringHelper.nullIfEmpty(namedQuery.cacheRegion())).setCacheMode(getCacheMode(namedQuery)).setTimeout((namedQuery.timeout() < 0) ? null : Integer.valueOf(namedQuery.timeout())).setFetchSize((namedQuery.fetchSize() < 0) ? null : Integer.valueOf(namedQuery.fetchSize())).setFlushMode(getFlushMode(namedQuery.flushMode())).setReadOnly(namedQuery.readOnly()).setComment(StringHelper.nullIfEmpty(namedQuery.comment()));
        final NamedHqlQueryDefinitionImpl hqlQueryDefinition = builder.build();
        if (QueryBinder.LOG.isDebugEnabled()) {
            QueryBinder.LOG.debugf("Binding named query: %s => %s", hqlQueryDefinition.getRegistrationName(), hqlQueryDefinition.getHqlString());
        }
        context.getMetadataCollector().addNamedQuery(hqlQueryDefinition);
    }
    
    private static CacheMode getCacheMode(final ru.elementcraft.commons.__libraries__.org.hibernate.annotations.NamedQuery namedQuery) {
        final CacheMode cacheMode = CacheMode.fromJpaModes(namedQuery.cacheRetrieveMode(), namedQuery.cacheStoreMode());
        return (cacheMode == null || cacheMode == CacheMode.NORMAL) ? getCacheMode(namedQuery.cacheMode()) : cacheMode;
    }
    
    private static CacheMode getCacheMode(final ru.elementcraft.commons.__libraries__.org.hibernate.annotations.NamedNativeQuery namedNativeQuery) {
        final CacheMode cacheMode = CacheMode.fromJpaModes(namedNativeQuery.cacheRetrieveMode(), namedNativeQuery.cacheStoreMode());
        return (cacheMode == null || cacheMode == CacheMode.NORMAL) ? getCacheMode(namedNativeQuery.cacheMode()) : cacheMode;
    }
    
    private static FlushMode getFlushMode(final FlushModeType flushModeType) {
        switch (flushModeType) {
            case ALWAYS: {
                return FlushMode.ALWAYS;
            }
            case AUTO: {
                return FlushMode.AUTO;
            }
            case COMMIT: {
                return FlushMode.COMMIT;
            }
            case MANUAL: {
                return FlushMode.MANUAL;
            }
            case PERSISTENCE_CONTEXT: {
                return null;
            }
            default: {
                throw new AssertionFailure("Unknown FlushModeType: " + flushModeType);
            }
        }
    }
    
    private static CacheMode getCacheMode(final CacheModeType cacheModeType) {
        switch (cacheModeType) {
            case GET: {
                return CacheMode.GET;
            }
            case IGNORE: {
                return CacheMode.IGNORE;
            }
            case NORMAL: {
                return CacheMode.NORMAL;
            }
            case PUT: {
                return CacheMode.PUT;
            }
            case REFRESH: {
                return CacheMode.REFRESH;
            }
            default: {
                throw new AssertionFailure("Unknown cacheModeType: " + cacheModeType);
            }
        }
    }
    
    public static void bindQueries(final ru.elementcraft.commons.__libraries__.org.hibernate.annotations.NamedQueries namedQueries, final MetadataBuildingContext context) {
        if (namedQueries != null) {
            for (final ru.elementcraft.commons.__libraries__.org.hibernate.annotations.NamedQuery namedQuery : namedQueries.value()) {
                bindQuery(namedQuery, context);
            }
        }
    }
    
    public static void bindNamedStoredProcedureQuery(final NamedStoredProcedureQuery namedStoredProcedureQuery, final MetadataBuildingContext context, final boolean isDefault) {
        if (namedStoredProcedureQuery != null) {
            if (namedStoredProcedureQuery.name().isEmpty()) {
                throw new AnnotationException("Class or package level '@NamedStoredProcedureQuery' annotation must specify a 'name'");
            }
            final NamedProcedureCallDefinitionImpl definition = new NamedProcedureCallDefinitionImpl(namedStoredProcedureQuery);
            if (isDefault) {
                context.getMetadataCollector().addDefaultNamedProcedureCall(definition);
            }
            else {
                context.getMetadataCollector().addNamedProcedureCallDefinition(definition);
            }
            QueryBinder.LOG.debugf("Bound named stored procedure query : %s => %s", definition.getRegistrationName(), definition.getProcedureName());
        }
    }
    
    public static void bindSqlResultSetMappings(final SqlResultSetMappings resultSetMappings, final MetadataBuildingContext context, final boolean isDefault) {
        if (resultSetMappings != null) {
            for (final SqlResultSetMapping resultSetMapping : resultSetMappings.value()) {
                bindSqlResultSetMapping(resultSetMapping, context, isDefault);
            }
        }
    }
    
    public static void bindSqlResultSetMapping(final SqlResultSetMapping resultSetMapping, final MetadataBuildingContext context, final boolean isDefault) {
        context.getMetadataCollector().addSecondPass(new ResultSetMappingSecondPass(resultSetMapping, context, isDefault));
    }
    
    private static JdbcCall parseJdbcCall(final String sqlString, final Supplier<RuntimeException> exceptionProducer) {
        String callableName = null;
        boolean resultParameter = false;
        int index = skipWhitespace(sqlString, 1);
        if (sqlString.charAt(index) == '?') {
            resultParameter = true;
            ++index;
            index = skipWhitespace(sqlString, index);
            if (sqlString.charAt(index) != '=') {
                throw exceptionProducer.get();
            }
            ++index;
            index = skipWhitespace(sqlString, index);
        }
        if (!sqlString.regionMatches(true, index, "call", 0, 4)) {
            throw exceptionProducer.get();
        }
        int procedureStart;
        for (index += 4, index = (procedureStart = skipWhitespace(sqlString, index)); index < sqlString.length(); ++index) {
            final char c = sqlString.charAt(index);
            if (c == '(' || Character.isWhitespace(c)) {
                callableName = sqlString.substring(procedureStart, index);
                break;
            }
        }
        index = skipWhitespace(sqlString, index);
        final ArrayList<String> parameters = new ArrayList<String>();
        ParameterParser.parse(sqlString.substring(index, sqlString.length() - 1), new ParameterRecognizer() {
            @Override
            public void ordinalParameter(final int sourcePosition) {
                parameters.add("");
            }
            
            @Override
            public void namedParameter(final String name, final int sourcePosition) {
                parameters.add(name);
            }
            
            @Override
            public void jpaPositionalParameter(final int label, final int sourcePosition) {
                parameters.add("");
            }
            
            @Override
            public void other(final char character) {
            }
        });
        return new JdbcCall(callableName, resultParameter, parameters);
    }
    
    @Remove
    @Deprecated(since = "6.2")
    public static String parseJdbcCall(final String sqlString, final List<String> parameterNames, final Supplier<RuntimeException> exceptionProducer) {
        String procedureName = null;
        int index = skipWhitespace(sqlString, 1);
        if (sqlString.charAt(index) == '?') {
            ++index;
            index = skipWhitespace(sqlString, index);
            if (sqlString.charAt(index) != '=') {
                throw exceptionProducer.get();
            }
            ++index;
            index = skipWhitespace(sqlString, index);
        }
        if (!sqlString.regionMatches(true, index, "call", 0, 4)) {
            throw exceptionProducer.get();
        }
        int procedureStart;
        for (index += 4, index = (procedureStart = skipWhitespace(sqlString, index)); index < sqlString.length(); ++index) {
            final char c = sqlString.charAt(index);
            if (c == '(' || Character.isWhitespace(c)) {
                procedureName = sqlString.substring(procedureStart, index);
                break;
            }
        }
        index = skipWhitespace(sqlString, index);
        ParameterParser.parse(sqlString.substring(index, sqlString.length() - 1), new ParameterRecognizer() {
            @Override
            public void ordinalParameter(final int sourcePosition) {
                parameterNames.add("");
            }
            
            @Override
            public void namedParameter(final String name, final int sourcePosition) {
                parameterNames.add(name);
            }
            
            @Override
            public void jpaPositionalParameter(final int label, final int sourcePosition) {
                parameterNames.add("");
            }
            
            @Override
            public void other(final char character) {
            }
        });
        return procedureName;
    }
    
    private static int skipWhitespace(final String sqlString, int i) {
        while (i < sqlString.length() && Character.isWhitespace(sqlString.charAt(i))) {
            ++i;
        }
        return i;
    }
    
    private static AnnotationException illegalCallSyntax(final ru.elementcraft.commons.__libraries__.org.hibernate.annotations.NamedNativeQuery queryAnn) {
        return new AnnotationException("Callable 'NamedNativeQuery' named '" + queryAnn.name() + "' does not use the JDBC call syntax");
    }
    
    static {
        LOG = Logger.getMessageLogger(CoreMessageLogger.class, QueryBinder.class.getName());
    }
    
    private static class JdbcCall
    {
        private final String callableName;
        private final boolean resultParameter;
        private final ArrayList<String> parameters;
        
        public JdbcCall(final String callableName, final boolean resultParameter, final ArrayList<String> parameters) {
            this.callableName = callableName;
            this.resultParameter = resultParameter;
            this.parameters = parameters;
        }
    }
}
