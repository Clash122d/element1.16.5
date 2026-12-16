// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.internal.InformationExtractorJdbcDatabaseMetaDataImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.InformationExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.exec.ImprovedExtractionContextImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.ExtractionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.SqlStringGenerationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.spi.JdbcConnectionAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.SqlExceptionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.SqlStatementLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.dialect.spi.DialectResolutionInfo;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.dialect.spi.DialectResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.NullnessHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.DeprecationLogger;
import java.util.function.Supplier;
import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.TransactionCoordinatorBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.exec.JdbcConnectionAccessProvidedConnectionImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.DdlTransactionIsolator;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.exec.GenerationTargetToDatabase;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.exec.GenerationTargetToScript;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.exec.GenerationTargetToStdout;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SchemaManagementException;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.TargetType;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.config.ConfigurationHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.exec.JdbcContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.TargetDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.ExtractionTool;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.selector.spi.StrategySelector;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SchemaFilterProvider;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SchemaValidator;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.JdbcMetadaAccessStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SchemaMigrator;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SchemaTruncator;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SchemaDropper;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SchemaCreator;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.exec.GenerationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryAwareService;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SchemaManagementTool;

public class HibernateSchemaManagementTool implements SchemaManagementTool, ServiceRegistryAwareService
{
    private static final Logger log;
    private ServiceRegistry serviceRegistry;
    private GenerationTarget customTarget;
    
    @Override
    public void injectServices(final ServiceRegistryImplementor serviceRegistry) {
        this.serviceRegistry = serviceRegistry;
    }
    
    @Override
    public SchemaCreator getSchemaCreator(final Map<String, Object> options) {
        return new SchemaCreatorImpl(this, this.getSchemaFilterProvider(options).getCreateFilter());
    }
    
    @Override
    public SchemaDropper getSchemaDropper(final Map<String, Object> options) {
        return new SchemaDropperImpl(this, this.getSchemaFilterProvider(options).getDropFilter());
    }
    
    @Override
    public SchemaTruncator getSchemaTruncator(final Map<String, Object> options) {
        return new SchemaTruncatorImpl(this, this.getSchemaFilterProvider(options).getTruncatorFilter());
    }
    
    @Override
    public SchemaMigrator getSchemaMigrator(final Map<String, Object> options) {
        if (this.determineJdbcMetadaAccessStrategy(options) == JdbcMetadaAccessStrategy.GROUPED) {
            return new GroupedSchemaMigratorImpl(this, this.getSchemaFilterProvider(options).getMigrateFilter());
        }
        return new IndividuallySchemaMigratorImpl(this, this.getSchemaFilterProvider(options).getMigrateFilter());
    }
    
    @Override
    public SchemaValidator getSchemaValidator(final Map<String, Object> options) {
        if (this.determineJdbcMetadaAccessStrategy(options) == JdbcMetadaAccessStrategy.GROUPED) {
            return new GroupedSchemaValidatorImpl(this, this.getSchemaFilterProvider(options).getValidateFilter());
        }
        return new IndividuallySchemaValidatorImpl(this, this.getSchemaFilterProvider(options).getValidateFilter());
    }
    
    private SchemaFilterProvider getSchemaFilterProvider(final Map<String, Object> options) {
        final Object configuredOption = (options == null) ? null : options.get("hibernate.hbm2ddl.schema_filter_provider");
        return this.serviceRegistry.requireService(StrategySelector.class).resolveDefaultableStrategy(SchemaFilterProvider.class, configuredOption, DefaultSchemaFilterProvider.INSTANCE);
    }
    
    private JdbcMetadaAccessStrategy determineJdbcMetadaAccessStrategy(final Map<String, Object> options) {
        return JdbcMetadaAccessStrategy.interpretSetting(options);
    }
    
    @Override
    public void setCustomDatabaseGenerationTarget(final GenerationTarget generationTarget) {
        this.customTarget = generationTarget;
    }
    
    @Override
    public ExtractionTool getExtractionTool() {
        return HibernateExtractionTool.INSTANCE;
    }
    
    GenerationTarget getCustomDatabaseGenerationTarget() {
        return this.customTarget;
    }
    
    @Override
    public GenerationTarget[] buildGenerationTargets(final TargetDescriptor targetDescriptor, final JdbcContext jdbcContext, final Map<String, Object> options, final boolean needsAutoCommit) {
        final String scriptDelimiter = ConfigurationHelper.getString("hibernate.hbm2ddl.delimiter", options, ";");
        final GenerationTarget[] targets = new GenerationTarget[targetDescriptor.getTargetTypes().size()];
        int index = 0;
        if (targetDescriptor.getTargetTypes().contains(TargetType.STDOUT)) {
            targets[index] = this.buildStdoutTarget(scriptDelimiter);
            ++index;
        }
        if (targetDescriptor.getTargetTypes().contains(TargetType.SCRIPT)) {
            if (targetDescriptor.getScriptTargetOutput() == null) {
                throw new SchemaManagementException("Writing to script was requested, but no script file was specified");
            }
            targets[index] = this.buildScriptTarget(targetDescriptor, scriptDelimiter);
            ++index;
        }
        if (targetDescriptor.getTargetTypes().contains(TargetType.DATABASE)) {
            targets[index] = ((this.customTarget == null) ? this.buildDatabaseTarget(jdbcContext, needsAutoCommit) : this.customTarget);
            ++index;
        }
        return targets;
    }
    
    protected GenerationTarget buildStdoutTarget(final String scriptDelimiter) {
        return new GenerationTargetToStdout(scriptDelimiter);
    }
    
    protected GenerationTarget buildScriptTarget(final TargetDescriptor targetDescriptor, final String scriptDelimiter) {
        return new GenerationTargetToScript(targetDescriptor.getScriptTargetOutput(), scriptDelimiter);
    }
    
    protected GenerationTarget buildDatabaseTarget(final JdbcContext jdbcContext, final boolean needsAutoCommit) {
        return new GenerationTargetToDatabase(this.getDdlTransactionIsolator(jdbcContext), true, needsAutoCommit);
    }
    
    GenerationTarget[] buildGenerationTargets(final TargetDescriptor targetDescriptor, final DdlTransactionIsolator ddlTransactionIsolator, final Map<String, Object> options) {
        final String scriptDelimiter = ConfigurationHelper.getString("hibernate.hbm2ddl.delimiter", options, ";");
        final GenerationTarget[] targets = new GenerationTarget[targetDescriptor.getTargetTypes().size()];
        int index = 0;
        if (targetDescriptor.getTargetTypes().contains(TargetType.STDOUT)) {
            targets[index] = this.buildStdoutTarget(scriptDelimiter);
            ++index;
        }
        if (targetDescriptor.getTargetTypes().contains(TargetType.SCRIPT)) {
            if (targetDescriptor.getScriptTargetOutput() == null) {
                throw new SchemaManagementException("Writing to script was requested, but no script file was specified");
            }
            targets[index] = this.buildScriptTarget(targetDescriptor, scriptDelimiter);
            ++index;
        }
        if (targetDescriptor.getTargetTypes().contains(TargetType.DATABASE)) {
            targets[index] = ((this.customTarget == null) ? new GenerationTargetToDatabase(ddlTransactionIsolator, false) : this.customTarget);
            ++index;
        }
        return targets;
    }
    
    public DdlTransactionIsolator getDdlTransactionIsolator(final JdbcContext jdbcContext) {
        if (jdbcContext.getJdbcConnectionAccess() instanceof JdbcConnectionAccessProvidedConnectionImpl) {
            return new DdlTransactionIsolatorProvidedConnectionImpl(jdbcContext);
        }
        return this.serviceRegistry.requireService(TransactionCoordinatorBuilder.class).buildDdlTransactionIsolator(jdbcContext);
    }
    
    public JdbcContext resolveJdbcContext(final Map<String, Object> configurationValues) {
        final JdbcContextBuilder jdbcContextBuilder = new JdbcContextBuilder(this.serviceRegistry);
        final Connection providedConnection = NullnessHelper.coalesceSuppliedValues(() -> configurationValues.get("ru.elementcraft.commons.__libraries__.jakarta.persistence.schema-generation-connection"), () -> {
            final Object value = configurationValues.get("javax.persistence.schema-generation-connection");
            if (value != null) {
                DeprecationLogger.DEPRECATION_LOGGER.deprecatedSetting("javax.persistence.schema-generation-connection", "ru.elementcraft.commons.__libraries__.jakarta.persistence.schema-generation-connection");
            }
            return value;
        });
        if (providedConnection != null) {
            jdbcContextBuilder.jdbcConnectionAccess = new JdbcConnectionAccessProvidedConnectionImpl(providedConnection);
        }
        final String dbName = NullnessHelper.coalesceSuppliedValues(() -> configurationValues.get("ru.elementcraft.commons.__libraries__.jakarta.persistence.database-product-name"), () -> {
            final String name = configurationValues.get("javax.persistence.database-product-name");
            if (StringHelper.isNotEmpty(name)) {
                DeprecationLogger.DEPRECATION_LOGGER.deprecatedSetting("javax.persistence.database-product-name", "ru.elementcraft.commons.__libraries__.jakarta.persistence.database-product-name");
            }
            return name;
        });
        if (dbName != null) {
            final String dbVersion = NullnessHelper.coalesceSuppliedValues(() -> configurationValues.get("ru.elementcraft.commons.__libraries__.jakarta.persistence.database-product-version"), () -> {
                final String name2 = configurationValues.get("javax.persistence.database-product-version");
                if (StringHelper.isNotEmpty(name2)) {
                    DeprecationLogger.DEPRECATION_LOGGER.deprecatedSetting("javax.persistence.database-product-version", "ru.elementcraft.commons.__libraries__.jakarta.persistence.database-product-version");
                }
                return name2;
            });
            final String dbMajor = NullnessHelper.coalesceSuppliedValues(() -> configurationValues.get("ru.elementcraft.commons.__libraries__.jakarta.persistence.database-major-version"), () -> {
                final String name3 = configurationValues.get("javax.persistence.database-major-version");
                if (StringHelper.isNotEmpty(name3)) {
                    DeprecationLogger.DEPRECATION_LOGGER.deprecatedSetting("javax.persistence.database-major-version", "ru.elementcraft.commons.__libraries__.jakarta.persistence.database-major-version");
                }
                return name3;
            });
            final String dbMinor = NullnessHelper.coalesceSuppliedValues(() -> configurationValues.get("ru.elementcraft.commons.__libraries__.jakarta.persistence.database-minor-version"), () -> {
                final String name4 = configurationValues.get("javax.persistence.database-minor-version");
                if (StringHelper.isNotEmpty(name4)) {
                    DeprecationLogger.DEPRECATION_LOGGER.deprecatedSetting("javax.persistence.database-minor-version", "ru.elementcraft.commons.__libraries__.jakarta.persistence.database-minor-version");
                }
                return name4;
            });
            final Dialect indicatedDialect = this.serviceRegistry.requireService(DialectResolver.class).resolveDialect(new DialectResolutionInfo() {
                @Override
                public String getDatabaseName() {
                    return dbName;
                }
                
                @Override
                public String getDatabaseVersion() {
                    return (dbVersion == null) ? String.valueOf(-9999) : dbVersion;
                }
                
                @Override
                public int getDatabaseMajorVersion() {
                    return StringHelper.isEmpty(dbMajor) ? -9999 : Integer.parseInt(dbMajor);
                }
                
                @Override
                public int getDatabaseMinorVersion() {
                    return StringHelper.isEmpty(dbMinor) ? -9999 : Integer.parseInt(dbMinor);
                }
                
                @Override
                public String getDriverName() {
                    return null;
                }
                
                @Override
                public int getDriverMajorVersion() {
                    return -9999;
                }
                
                @Override
                public int getDriverMinorVersion() {
                    return -9999;
                }
                
                @Override
                public String getSQLKeywords() {
                    return "";
                }
                
                @Override
                public Map<String, Object> getConfigurationValues() {
                    return configurationValues;
                }
            });
            if (indicatedDialect == null) {
                HibernateSchemaManagementTool.log.debugf("Unable to resolve indicated Dialect resolution info (%s, %s, %s)", dbName, dbMajor, dbMinor);
            }
            else {
                jdbcContextBuilder.dialect = indicatedDialect;
            }
        }
        return jdbcContextBuilder.buildJdbcContext();
    }
    
    public ServiceRegistry getServiceRegistry() {
        return this.serviceRegistry;
    }
    
    static {
        log = Logger.getLogger(HibernateSchemaManagementTool.class);
    }
    
    private static class JdbcContextBuilder
    {
        private final ServiceRegistry serviceRegistry;
        private final SqlStatementLogger sqlStatementLogger;
        private final SqlExceptionHelper sqlExceptionHelper;
        private JdbcConnectionAccess jdbcConnectionAccess;
        private Dialect dialect;
        
        public JdbcContextBuilder(final ServiceRegistry serviceRegistry) {
            this.serviceRegistry = serviceRegistry;
            final JdbcServices jdbcServices = serviceRegistry.requireService(JdbcServices.class);
            this.sqlStatementLogger = jdbcServices.getSqlStatementLogger();
            this.sqlExceptionHelper = jdbcServices.getSqlExceptionHelper();
            this.dialect = jdbcServices.getJdbcEnvironment().getDialect();
            this.jdbcConnectionAccess = jdbcServices.getBootstrapJdbcConnectionAccess();
        }
        
        public JdbcContext buildJdbcContext() {
            return new JdbcContextImpl(this.jdbcConnectionAccess, this.dialect, this.sqlStatementLogger, this.sqlExceptionHelper, this.serviceRegistry);
        }
    }
    
    public static class JdbcContextImpl implements JdbcContext
    {
        private final JdbcConnectionAccess jdbcConnectionAccess;
        private final Dialect dialect;
        private final SqlStatementLogger sqlStatementLogger;
        private final SqlExceptionHelper sqlExceptionHelper;
        private final ServiceRegistry serviceRegistry;
        
        private JdbcContextImpl(final JdbcConnectionAccess jdbcConnectionAccess, final Dialect dialect, final SqlStatementLogger sqlStatementLogger, final SqlExceptionHelper sqlExceptionHelper, final ServiceRegistry serviceRegistry) {
            this.jdbcConnectionAccess = jdbcConnectionAccess;
            this.dialect = dialect;
            this.sqlStatementLogger = sqlStatementLogger;
            this.sqlExceptionHelper = sqlExceptionHelper;
            this.serviceRegistry = serviceRegistry;
        }
        
        @Override
        public JdbcConnectionAccess getJdbcConnectionAccess() {
            return this.jdbcConnectionAccess;
        }
        
        @Override
        public Dialect getDialect() {
            return this.dialect;
        }
        
        @Override
        public SqlStatementLogger getSqlStatementLogger() {
            return this.sqlStatementLogger;
        }
        
        @Override
        public SqlExceptionHelper getSqlExceptionHelper() {
            return this.sqlExceptionHelper;
        }
        
        @Override
        public ServiceRegistry getServiceRegistry() {
            return this.serviceRegistry;
        }
    }
    
    private static class HibernateExtractionTool implements ExtractionTool
    {
        private static final HibernateExtractionTool INSTANCE;
        
        @Override
        public ExtractionContext createExtractionContext(final ServiceRegistry serviceRegistry, final JdbcEnvironment jdbcEnvironment, final SqlStringGenerationContext context, final DdlTransactionIsolator ddlTransactionIsolator, final ExtractionContext.DatabaseObjectAccess databaseObjectAccess) {
            return new ImprovedExtractionContextImpl(serviceRegistry, jdbcEnvironment, context, ddlTransactionIsolator, databaseObjectAccess);
        }
        
        @Override
        public InformationExtractor createInformationExtractor(final ExtractionContext extractionContext) {
            return new InformationExtractorJdbcDatabaseMetaDataImpl(extractionContext);
        }
        
        static {
            INSTANCE = new HibernateExtractionTool();
        }
    }
}
