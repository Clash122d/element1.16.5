// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.spi;

import java.util.Arrays;
import java.io.InvalidObjectException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.cfgxml.spi.CfgXmlAccessService;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.SessionFactoryRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.TimeZoneStorageStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBean;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBeanRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.internal.FallbackBeanInstanceProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.MutabilityPlan;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.IntervalType;
import java.time.OffsetTime;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.internal.BasicTypeImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.internal.ParameterizedTypeImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.TypecheckUtil;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.BinaryArithmeticOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.QueryParameterJavaObjectType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import java.time.Instant;
import java.time.Duration;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.ZonedDateTime;
import java.time.OffsetDateTime;
import java.time.LocalDateTime;
import java.time.LocalDate;
import java.time.LocalTime;
import java.sql.Timestamp;
import java.sql.Date;
import java.sql.Time;
import java.util.Iterator;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import java.util.function.Supplier;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.BasicTypeRegistration;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.spi.JpaCompliance;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.StandardBasicTypes;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.uuid.LocalObjectUuidHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import java.lang.reflect.Type;
import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal.ArrayTupleType;
import java.util.concurrent.ConcurrentMap;
import java.util.Set;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.spi.DdlTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.spi.JdbcTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.JavaTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactoryObserver;

@Incubating
public class TypeConfiguration implements SessionFactoryObserver, Serializable
{
    private static final CoreMessageLogger log;
    private final String uuid;
    private final Scope scope;
    private final transient JavaTypeRegistry javaTypeRegistry;
    private final transient JdbcTypeRegistry jdbcTypeRegistry;
    private final transient DdlTypeRegistry ddlTypeRegistry;
    private final transient BasicTypeRegistry basicTypeRegistry;
    private final transient Map<Integer, Set<String>> jdbcToHibernateTypeContributionMap;
    private final ConcurrentMap<ArrayCacheKey, ArrayTupleType> arrayTuples;
    private final ConcurrentHashMap<Type, BasicType<?>> basicTypeByJavaType;
    
    public TypeConfiguration() {
        this.uuid = LocalObjectUuidHelper.generateLocalObjectUuid();
        this.jdbcToHibernateTypeContributionMap = new HashMap<Integer, Set<String>>();
        this.arrayTuples = new ConcurrentHashMap<ArrayCacheKey, ArrayTupleType>();
        this.basicTypeByJavaType = new ConcurrentHashMap<Type, BasicType<?>>();
        this.scope = new Scope(this);
        this.javaTypeRegistry = new JavaTypeRegistry(this);
        this.jdbcTypeRegistry = new JdbcTypeRegistry(this);
        this.ddlTypeRegistry = new DdlTypeRegistry(this);
        this.basicTypeRegistry = new BasicTypeRegistry(this);
        StandardBasicTypes.prime(this);
    }
    
    public String getUuid() {
        return this.uuid;
    }
    
    public BasicTypeRegistry getBasicTypeRegistry() {
        return this.basicTypeRegistry;
    }
    
    public JavaTypeRegistry getJavaTypeRegistry() {
        return this.javaTypeRegistry;
    }
    
    public JdbcTypeRegistry getJdbcTypeRegistry() {
        return this.jdbcTypeRegistry;
    }
    
    public DdlTypeRegistry getDdlTypeRegistry() {
        return this.ddlTypeRegistry;
    }
    
    public JdbcTypeIndicators getCurrentBaseSqlTypeIndicators() {
        return this.scope;
    }
    
    public Map<Integer, Set<String>> getJdbcToHibernateTypeContributionMap() {
        return this.jdbcToHibernateTypeContributionMap;
    }
    
    @Deprecated(since = "6.2")
    public MetadataBuildingContext getMetadataBuildingContext() {
        return this.scope.getMetadataBuildingContext();
    }
    
    public void scope(final MetadataBuildingContext metadataBuildingContext) {
        TypeConfiguration.log.debugf("Scoping TypeConfiguration [%s] to MetadataBuildingContext [%s]", this, metadataBuildingContext);
        this.scope.setMetadataBuildingContext(metadataBuildingContext);
    }
    
    public void scope(final SessionFactoryImplementor sessionFactory) {
        TypeConfiguration.log.debugf("Scoping TypeConfiguration [%s] to SessionFactoryImplementor [%s]", this, sessionFactory);
        if (this.scope.getMetadataBuildingContext() == null) {
            throw new IllegalStateException("MetadataBuildingContext not known");
        }
        this.scope.setSessionFactory(sessionFactory);
        sessionFactory.addObserver(this);
    }
    
    @Deprecated(since = "6.2")
    public SessionFactoryImplementor getSessionFactory() {
        return this.scope.getSessionFactory();
    }
    
    @Deprecated(since = "6.2")
    public ServiceRegistry getServiceRegistry() {
        return this.scope.getServiceRegistry();
    }
    
    public JpaCompliance getJpaCompliance() {
        return this.scope.getJpaCompliance();
    }
    
    @Internal
    public Class<?> entityClassForEntityName(final String entityName) {
        return this.scope.entityClassForEntityName(entityName);
    }
    
    @Override
    public void sessionFactoryCreated(final SessionFactory factory) {
        TypeConfiguration.log.tracef("Handling #sessionFactoryCreated from [%s] for TypeConfiguration", factory);
        this.scope.setMetadataBuildingContext(null);
    }
    
    @Override
    public void sessionFactoryClosed(final SessionFactory factory) {
        TypeConfiguration.log.tracef("Handling #sessionFactoryClosed from [%s] for TypeConfiguration", factory);
        this.scope.unsetSessionFactory(factory);
    }
    
    public void addBasicTypeRegistrationContributions(final List<BasicTypeRegistration> contributions) {
        for (final BasicTypeRegistration basicTypeRegistration : contributions) {
            final BasicType<?> basicType = basicTypeRegistration.getBasicType();
            this.basicTypeRegistry.register(basicType, basicTypeRegistration.getRegistrationKeys());
            final JavaTypeRegistry javaTypeRegistry = this.javaTypeRegistry;
            final Class<Object> javaType = basicType.getJavaType();
            final BasicType<?> obj = basicType;
            Objects.requireNonNull(obj);
            javaTypeRegistry.resolveDescriptor(javaType, (Supplier<JavaType<Object>>)obj::getJavaTypeDescriptor);
            this.jdbcToHibernateTypeContributionMap.computeIfAbsent(Integer.valueOf(basicType.getJdbcType().getDefaultSqlTypeCode()), k -> new HashSet()).add(basicType.getName());
        }
    }
    
    public BasicType<?> resolveCastTargetType(final String name) {
        final String lowerCase = name.toLowerCase();
        switch (lowerCase) {
            case "string": {
                return this.getBasicTypeForJavaType((Class<?>)String.class);
            }
            case "character": {
                return this.getBasicTypeForJavaType((Class<?>)Character.class);
            }
            case "byte": {
                return this.getBasicTypeForJavaType((Class<?>)Byte.class);
            }
            case "short": {
                return this.getBasicTypeForJavaType((Class<?>)Short.class);
            }
            case "integer": {
                return this.getBasicTypeForJavaType((Class<?>)Integer.class);
            }
            case "long": {
                return this.getBasicTypeForJavaType((Class<?>)Long.class);
            }
            case "float": {
                return this.getBasicTypeForJavaType((Class<?>)Float.class);
            }
            case "double": {
                return this.getBasicTypeForJavaType((Class<?>)Double.class);
            }
            case "time": {
                return this.getBasicTypeForJavaType((Class<?>)Time.class);
            }
            case "date": {
                return this.getBasicTypeForJavaType((Class<?>)Date.class);
            }
            case "timestamp": {
                return this.getBasicTypeForJavaType((Class<?>)Timestamp.class);
            }
            case "localtime": {
                return this.getBasicTypeForJavaType((Class<?>)LocalTime.class);
            }
            case "localdate": {
                return this.getBasicTypeForJavaType((Class<?>)LocalDate.class);
            }
            case "localdatetime": {
                return this.getBasicTypeForJavaType((Class<?>)LocalDateTime.class);
            }
            case "offsetdatetime": {
                return this.getBasicTypeForJavaType((Class<?>)OffsetDateTime.class);
            }
            case "zoneddatetime": {
                return this.getBasicTypeForJavaType((Class<?>)ZonedDateTime.class);
            }
            case "biginteger": {
                return this.getBasicTypeForJavaType((Class<?>)BigInteger.class);
            }
            case "bigdecimal": {
                return this.getBasicTypeForJavaType((Class<?>)BigDecimal.class);
            }
            case "duration": {
                return this.getBasicTypeForJavaType((Class<?>)Duration.class);
            }
            case "instant": {
                return this.getBasicTypeForJavaType((Class<?>)Instant.class);
            }
            case "binary": {
                return this.getBasicTypeForJavaType((Class<?>)byte[].class);
            }
            case "boolean": {
                return this.getBasicTypeForJavaType((Class<?>)Boolean.class);
            }
            case "truefalse": {
                return this.basicTypeRegistry.getRegisteredType(StandardBasicTypes.TRUE_FALSE.getName());
            }
            case "yesno": {
                return this.basicTypeRegistry.getRegisteredType(StandardBasicTypes.YES_NO.getName());
            }
            case "numericboolean": {
                return this.basicTypeRegistry.getRegisteredType(StandardBasicTypes.NUMERIC_BOOLEAN.getName());
            }
            default: {
                final BasicType<?> registeredBasicType = this.basicTypeRegistry.getRegisteredType(name);
                if (registeredBasicType != null) {
                    return registeredBasicType;
                }
                try {
                    final Class<?> javaTypeClass = this.scope.getServiceRegistry().requireService(ClassLoaderService.class).classForName(name);
                    final JavaType<?> jtd = this.javaTypeRegistry.resolveDescriptor(javaTypeClass);
                    final JdbcType jdbcType = jtd.getRecommendedJdbcType(this.getCurrentBaseSqlTypeIndicators());
                    return this.basicTypeRegistry.resolve(jtd, jdbcType);
                }
                catch (final Exception ex) {
                    throw new HibernateException("unrecognized cast target type: " + name);
                }
                break;
            }
        }
    }
    
    public SqmExpressible<?> resolveTupleType(final List<? extends SqmTypedNode<?>> typedNodes) {
        final SqmExpressible<?>[] components = new SqmExpressible[typedNodes.size()];
        for (int i = 0; i < typedNodes.size(); ++i) {
            final SqmTypedNode<?> tupleElement = (SqmTypedNode<?>)typedNodes.get(i);
            final SqmExpressible<?> sqmExpressible = tupleElement.getNodeType();
            if (tupleElement instanceof SqmParameter && sqmExpressible == null) {
                components[i] = QueryParameterJavaObjectType.INSTANCE;
            }
            else {
                components[i] = ((sqmExpressible != null) ? sqmExpressible : this.getBasicTypeForJavaType(Object.class));
            }
        }
        return this.arrayTuples.computeIfAbsent(new ArrayCacheKey(components), key -> new ArrayTupleType(key.components));
    }
    
    public SqmExpressible<?> resolveArithmeticType(final SqmExpressible<?> firstType, final SqmExpressible<?> secondType, final BinaryArithmeticOperator operator) {
        return this.resolveArithmeticType(firstType, secondType);
    }
    
    public SqmExpressible<?> resolveArithmeticType(final SqmExpressible<?> firstType, final SqmExpressible<?> secondType) {
        if (this.getSqlTemporalType(firstType) != null) {
            if (secondType == null || this.getSqlTemporalType(secondType) != null) {
                return this.getBasicTypeRegistry().getRegisteredType(Duration.class);
            }
            return firstType;
        }
        else {
            if (isDuration(secondType)) {
                return (firstType == null) ? null : secondType;
            }
            if (firstType == null && this.getSqlTemporalType(secondType) != null) {
                return this.getBasicTypeRegistry().getRegisteredType(Duration.class);
            }
            if (firstType != null && (secondType == null || firstType.getRelationalJavaType().isWider(secondType.getRelationalJavaType()))) {
                return this.resolveBasicArithmeticType(firstType);
            }
            return (secondType != null) ? this.resolveBasicArithmeticType(secondType) : null;
        }
    }
    
    private BasicType<?> resolveBasicArithmeticType(final SqmExpressible<?> expressible) {
        if (TypecheckUtil.isNumberArray(expressible)) {
            return (BasicType)expressible.getSqmType();
        }
        return this.getBasicTypeForJavaType(expressible.getRelationalJavaType().getJavaTypeClass());
    }
    
    private static boolean matchesJavaType(final SqmExpressible<?> type, final Class<?> javaType) {
        assert javaType != null;
        return type != null && javaType.isAssignableFrom(type.getRelationalJavaType().getJavaTypeClass());
    }
    
    public <J> BasicType<J> getBasicTypeForGenericJavaType(final Class<? super J> javaType, final Type... typeArguments) {
        return this.getBasicTypeForJavaType(new ParameterizedTypeImpl(javaType, typeArguments, null));
    }
    
    public <J> BasicType<J> getBasicTypeForJavaType(final Class<J> javaType) {
        return this.getBasicTypeForJavaType((Type)javaType);
    }
    
    public <J> BasicType<J> getBasicTypeForJavaType(final Type javaType) {
        final BasicType<?> existing = this.basicTypeByJavaType.get(javaType);
        if (existing != null) {
            return (BasicType<J>)existing;
        }
        final BasicType<J> registeredType = this.basicTypeRegistry.getRegisteredType(javaType);
        if (registeredType != null) {
            this.basicTypeByJavaType.put(javaType, registeredType);
            return registeredType;
        }
        return null;
    }
    
    public <J> BasicType<J> standardBasicTypeForJavaType(final Class<J> javaType) {
        if (javaType == null) {
            return null;
        }
        return this.standardBasicTypeForJavaType(javaType, javaTypeDescriptor -> new BasicTypeImpl(javaTypeDescriptor, javaTypeDescriptor.getRecommendedJdbcType(this.getCurrentBaseSqlTypeIndicators())));
    }
    
    public BasicType<?> standardBasicTypeForJavaType(final Type javaType) {
        if (javaType == null) {
            return null;
        }
        return this.standardBasicTypeForJavaType(javaType, javaTypeDescriptor -> new BasicTypeImpl(javaTypeDescriptor, javaTypeDescriptor.getRecommendedJdbcType(this.getCurrentBaseSqlTypeIndicators())));
    }
    
    public <J> BasicType<J> standardBasicTypeForJavaType(final Class<J> javaType, final Function<JavaType<J>, BasicType<J>> creator) {
        return this.standardBasicTypeForJavaType((Type)javaType, creator);
    }
    
    public <J> BasicType<J> standardBasicTypeForJavaType(final Type javaType, final Function<JavaType<J>, BasicType<J>> creator) {
        if (javaType == null) {
            return null;
        }
        return (BasicType)this.basicTypeByJavaType.computeIfAbsent(javaType, jt -> {
            final BasicType<Object> registeredType = this.basicTypeRegistry.getRegisteredType(javaType);
            if (registeredType != null) {
                return registeredType;
            }
            else {
                return (BasicType<Object>)creator.apply(this.javaTypeRegistry.resolveDescriptor(javaType));
            }
        });
    }
    
    public TemporalType getSqlTemporalType(final SqmExpressible<?> type) {
        if (type == null) {
            return null;
        }
        return getSqlTemporalType(type.getRelationalJavaType().getRecommendedJdbcType(this.getCurrentBaseSqlTypeIndicators()));
    }
    
    public static TemporalType getSqlTemporalType(final JdbcMapping jdbcMapping) {
        return getSqlTemporalType(jdbcMapping.getJdbcType());
    }
    
    public static TemporalType getSqlTemporalType(final JdbcMappingContainer jdbcMappings) {
        assert jdbcMappings.getJdbcTypeCount() == 1;
        return getSqlTemporalType(jdbcMappings.getSingleJdbcMapping().getJdbcType());
    }
    
    public static TemporalType getSqlTemporalType(final MappingModelExpressible<?> type) {
        if (type instanceof BasicValuedMapping) {
            return getSqlTemporalType(((BasicValuedMapping)type).getJdbcMapping().getJdbcType());
        }
        if (type instanceof EmbeddableValuedModelPart) {
            final Class<?> javaTypeClass = ((EmbeddableValuedModelPart)type).getJavaType().getJavaTypeClass();
            if (javaTypeClass == OffsetDateTime.class || javaTypeClass == ZonedDateTime.class) {
                return TemporalType.TIMESTAMP;
            }
            if (javaTypeClass == OffsetTime.class) {
                return TemporalType.TIME;
            }
        }
        return null;
    }
    
    public static TemporalType getSqlTemporalType(final JdbcType descriptor) {
        return getSqlTemporalType(descriptor.getDefaultSqlTypeCode());
    }
    
    protected static TemporalType getSqlTemporalType(final int jdbcTypeCode) {
        switch (jdbcTypeCode) {
            case 93:
            case 2014:
            case 3003: {
                return TemporalType.TIMESTAMP;
            }
            case 92:
            case 2013:
            case 3007: {
                return TemporalType.TIME;
            }
            case 91: {
                return TemporalType.DATE;
            }
            default: {
                return null;
            }
        }
    }
    
    public static IntervalType getSqlIntervalType(final JdbcMappingContainer jdbcMappings) {
        assert jdbcMappings.getJdbcTypeCount() == 1;
        return getSqlIntervalType(jdbcMappings.getSingleJdbcMapping().getJdbcType());
    }
    
    public static IntervalType getSqlIntervalType(final JdbcType descriptor) {
        return getSqlIntervalType(descriptor.getDefaultSqlTypeCode());
    }
    
    protected static IntervalType getSqlIntervalType(final int jdbcTypeCode) {
        switch (jdbcTypeCode) {
            case 3100: {
                return IntervalType.SECOND;
            }
            default: {
                return null;
            }
        }
    }
    
    public static boolean isJdbcTemporalType(final SqmExpressible<?> type) {
        return matchesJavaType(type, java.util.Date.class);
    }
    
    public static boolean isDuration(final SqmExpressible<?> type) {
        return matchesJavaType(type, Duration.class);
    }
    
    @Internal
    public <J> MutabilityPlan<J> createMutabilityPlan(final Class<? extends MutabilityPlan<?>> planClass) {
        if (!this.scope.allowExtensionsInCdi) {
            return FallbackBeanInstanceProducer.INSTANCE.produceBeanInstance(planClass);
        }
        final ManagedBean<? extends MutabilityPlan<?>> planBean = this.scope.getServiceRegistry().requireService(ManagedBeanRegistry.class).getBean(planClass);
        return (MutabilityPlan)planBean.getBeanInstance();
    }
    
    static {
        log = CoreLogging.messageLogger(Scope.class);
    }
    
    private static class Scope implements JdbcTypeIndicators, Serializable
    {
        private final TypeConfiguration typeConfiguration;
        private transient MetadataBuildingContext metadataBuildingContext;
        private transient SessionFactoryImplementor sessionFactory;
        private boolean allowExtensionsInCdi;
        private String sessionFactoryName;
        private String sessionFactoryUuid;
        
        @Override
        public TypeConfiguration getTypeConfiguration() {
            return this.typeConfiguration;
        }
        
        @Override
        public boolean isPreferJavaTimeJdbcTypesEnabled() {
            return (this.sessionFactory == null) ? this.metadataBuildingContext.isPreferJavaTimeJdbcTypesEnabled() : this.sessionFactory.getSessionFactoryOptions().isPreferJavaTimeJdbcTypesEnabled();
        }
        
        @Override
        public boolean isPreferNativeEnumTypesEnabled() {
            return (this.sessionFactory == null) ? this.metadataBuildingContext.isPreferNativeEnumTypesEnabled() : this.sessionFactory.getSessionFactoryOptions().isPreferNativeEnumTypesEnabled();
        }
        
        @Override
        public TimeZoneStorageStrategy getDefaultTimeZoneStorageStrategy() {
            return (this.sessionFactory == null) ? this.metadataBuildingContext.getBuildingOptions().getDefaultTimeZoneStorage() : this.sessionFactory.getSessionFactoryOptions().getDefaultTimeZoneStorageStrategy();
        }
        
        @Override
        public int getPreferredSqlTypeCodeForBoolean() {
            return (this.sessionFactory == null) ? this.metadataBuildingContext.getPreferredSqlTypeCodeForBoolean() : this.sessionFactory.getSessionFactoryOptions().getPreferredSqlTypeCodeForBoolean();
        }
        
        @Override
        public int getPreferredSqlTypeCodeForDuration() {
            return (this.sessionFactory == null) ? this.metadataBuildingContext.getPreferredSqlTypeCodeForDuration() : this.sessionFactory.getSessionFactoryOptions().getPreferredSqlTypeCodeForDuration();
        }
        
        @Override
        public int getPreferredSqlTypeCodeForUuid() {
            return (this.sessionFactory == null) ? this.metadataBuildingContext.getPreferredSqlTypeCodeForUuid() : this.sessionFactory.getSessionFactoryOptions().getPreferredSqlTypeCodeForUuid();
        }
        
        @Override
        public int getPreferredSqlTypeCodeForInstant() {
            return (this.sessionFactory == null) ? this.metadataBuildingContext.getPreferredSqlTypeCodeForInstant() : this.sessionFactory.getSessionFactoryOptions().getPreferredSqlTypeCodeForInstant();
        }
        
        @Override
        public int getPreferredSqlTypeCodeForArray() {
            return (this.sessionFactory == null) ? this.metadataBuildingContext.getPreferredSqlTypeCodeForArray() : this.sessionFactory.getSessionFactoryOptions().getPreferredSqlTypeCodeForArray();
        }
        
        @Override
        public Dialect getDialect() {
            return (this.sessionFactory == null) ? this.metadataBuildingContext.getMetadataCollector().getDatabase().getDialect() : this.sessionFactory.getJdbcServices().getDialect();
        }
        
        private Scope(final TypeConfiguration typeConfiguration) {
            this.typeConfiguration = typeConfiguration;
        }
        
        private MetadataBuildingContext getMetadataBuildingContext() {
            if (this.metadataBuildingContext == null) {
                throw new HibernateException("TypeConfiguration is not currently scoped to MetadataBuildingContext");
            }
            return this.metadataBuildingContext;
        }
        
        private ServiceRegistry getServiceRegistry() {
            if (this.metadataBuildingContext != null) {
                return this.metadataBuildingContext.getBootstrapContext().getServiceRegistry();
            }
            if (this.sessionFactory != null) {
                return this.sessionFactory.getServiceRegistry();
            }
            return null;
        }
        
        private JpaCompliance getJpaCompliance() {
            if (this.metadataBuildingContext != null) {
                return this.metadataBuildingContext.getBootstrapContext().getJpaCompliance();
            }
            if (this.sessionFactory != null) {
                return this.sessionFactory.getSessionFactoryOptions().getJpaCompliance();
            }
            return null;
        }
        
        private void setMetadataBuildingContext(final MetadataBuildingContext metadataBuildingContext) {
            this.metadataBuildingContext = metadataBuildingContext;
            if (metadataBuildingContext != null) {
                this.allowExtensionsInCdi = metadataBuildingContext.getBuildingOptions().isAllowExtensionsInCdi();
            }
        }
        
        private SessionFactoryImplementor getSessionFactory() {
            if (this.sessionFactory == null) {
                if (this.sessionFactoryName == null && this.sessionFactoryUuid == null) {
                    throw new HibernateException("TypeConfiguration was not yet scoped to SessionFactory");
                }
                this.sessionFactory = SessionFactoryRegistry.INSTANCE.findSessionFactory(this.sessionFactoryUuid, this.sessionFactoryName);
                if (this.sessionFactory == null) {
                    throw new HibernateException("Could not find a SessionFactory [uuid=" + this.sessionFactoryUuid + ",name=" + this.sessionFactoryName);
                }
            }
            return this.sessionFactory;
        }
        
        private void setSessionFactory(final SessionFactoryImplementor factory) {
            if (this.sessionFactory != null) {
                TypeConfiguration.log.scopingTypesToSessionFactoryAfterAlreadyScoped(this.sessionFactory, factory);
            }
            else {
                this.sessionFactoryUuid = factory.getUuid();
                this.sessionFactoryName = getFactoryName(factory);
            }
            this.sessionFactory = factory;
        }
        
        private static String getFactoryName(final SessionFactoryImplementor factory) {
            final String factoryName = factory.getSessionFactoryOptions().getSessionFactoryName();
            if (factoryName == null) {
                final CfgXmlAccessService cfgXmlAccessService = factory.getServiceRegistry().requireService(CfgXmlAccessService.class);
                if (cfgXmlAccessService.getAggregatedConfig() != null) {
                    return cfgXmlAccessService.getAggregatedConfig().getSessionFactoryName();
                }
            }
            return factoryName;
        }
        
        private void unsetSessionFactory(final SessionFactory factory) {
            TypeConfiguration.log.debugf("Un-scoping TypeConfiguration [%s] from SessionFactory [%s]", this, factory);
            this.sessionFactory = null;
        }
        
        private Object readResolve() throws InvalidObjectException {
            if (this.sessionFactory == null && (this.sessionFactoryName != null || this.sessionFactoryUuid != null)) {
                this.sessionFactory = SessionFactoryRegistry.INSTANCE.findSessionFactory(this.sessionFactoryUuid, this.sessionFactoryName);
                if (this.sessionFactory == null) {
                    throw new HibernateException("Could not find a SessionFactory [uuid=" + this.sessionFactoryUuid + ",name=" + this.sessionFactoryName);
                }
            }
            return this;
        }
        
        private Class<?> entityClassForEntityName(final String entityName) {
            return (this.sessionFactory == null) ? this.metadataBuildingContext.getMetadataCollector().getEntityBinding(entityName).getMappedClass() : this.sessionFactory.getMappingMetamodel().findEntityDescriptor(entityName).getMappedClass();
        }
    }
    
    private static class ArrayCacheKey
    {
        final SqmExpressible<?>[] components;
        
        public ArrayCacheKey(final SqmExpressible<?>[] components) {
            this.components = components;
        }
        
        @Override
        public boolean equals(final Object o) {
            return Arrays.equals(this.components, ((ArrayCacheKey)o).components);
        }
        
        @Override
        public int hashCode() {
            return Arrays.hashCode(this.components);
        }
    }
}
