// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.LobCreatorBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.spi.SQLExceptionConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.internal.StandardSQLExceptionConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.internal.SQLStateConversionDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.spi.ConversionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.internal.SQLExceptionTypeDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.spi.SQLExceptionConversionDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.selector.spi.StrategySelector;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.SchemaNameResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.StandardSqlAstTranslatorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.config.spi.StandardConverters;
import java.sql.SQLException;
import java.sql.DatabaseMetaData;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.spi.JdbcConnectionAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.IdentifierHelperBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.config.spi.ConfigurationService;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.spi.MultiTenantConnectionProvider;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.NameQualifierSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.QualifiedObjectNameFormatter;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.IdentifierHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.ExtractedDatabaseMetaData;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.SqlExceptionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslatorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;

public class JdbcEnvironmentImpl implements JdbcEnvironment
{
    private static final Logger log;
    private final Dialect dialect;
    private final SqlAstTranslatorFactory sqlAstTranslatorFactory;
    private final SqlExceptionHelper sqlExceptionHelper;
    private final ExtractedDatabaseMetaData extractedMetaDataSupport;
    private final Identifier currentCatalog;
    private final Identifier currentSchema;
    private final IdentifierHelper identifierHelper;
    private final QualifiedObjectNameFormatter qualifiedObjectNameFormatter;
    private final LobCreatorBuilderImpl lobCreatorBuilder;
    private final NameQualifierSupport nameQualifierSupport;
    public static final String SCHEMA_NAME_RESOLVER = "hibernate.schema_name_resolver";
    
    public static boolean isMultiTenancyEnabled(final ServiceRegistry serviceRegistry) {
        return serviceRegistry.getService(MultiTenantConnectionProvider.class) != null;
    }
    
    public JdbcEnvironmentImpl(final ServiceRegistryImplementor serviceRegistry, final Dialect dialect) {
        this.dialect = dialect;
        this.sqlAstTranslatorFactory = resolveSqlAstTranslatorFactory(dialect);
        final ConfigurationService cfgService = serviceRegistry.requireService(ConfigurationService.class);
        NameQualifierSupport nameQualifierSupport = dialect.getNameQualifierSupport();
        if (nameQualifierSupport == null) {
            nameQualifierSupport = NameQualifierSupport.BOTH;
        }
        this.nameQualifierSupport = nameQualifierSupport;
        this.sqlExceptionHelper = this.buildSqlExceptionHelper(dialect, logWarnings(cfgService, dialect));
        final IdentifierHelperBuilder identifierHelperBuilder = IdentifierHelperBuilder.from(this);
        identifierHelperBuilder.setGloballyQuoteIdentifiers(globalQuoting(cfgService));
        identifierHelperBuilder.setSkipGlobalQuotingForColumnDefinitions(this.globalQuotingSkippedForColumnDefinitions(cfgService));
        identifierHelperBuilder.setAutoQuoteKeywords(autoKeywordQuoting(cfgService));
        identifierHelperBuilder.setNameQualifierSupport(nameQualifierSupport);
        IdentifierHelper identifierHelper = null;
        final ExtractedDatabaseMetaDataImpl.Builder dbMetaDataBuilder = new ExtractedDatabaseMetaDataImpl.Builder(this, false, null);
        try {
            identifierHelper = dialect.buildIdentifierHelper(identifierHelperBuilder, null);
            dbMetaDataBuilder.setSupportsNamedParameters(dialect.supportsNamedParameters(null));
        }
        catch (final SQLException sqle) {
            JdbcEnvironmentImpl.log.debug("There was a problem accessing DatabaseMetaData in building the JdbcEnvironment", sqle);
        }
        if (identifierHelper == null) {
            identifierHelper = identifierHelperBuilder.build();
        }
        this.identifierHelper = identifierHelper;
        this.extractedMetaDataSupport = dbMetaDataBuilder.build();
        this.currentCatalog = identifierHelper.toIdentifier(cfgService.getSetting("hibernate.default_catalog", StandardConverters.STRING));
        this.currentSchema = Identifier.toIdentifier(cfgService.getSetting("hibernate.default_schema", StandardConverters.STRING));
        this.qualifiedObjectNameFormatter = new QualifiedObjectNameFormatterStandardImpl(nameQualifierSupport);
        this.lobCreatorBuilder = LobCreatorBuilderImpl.makeLobCreatorBuilder();
    }
    
    private static SqlAstTranslatorFactory resolveSqlAstTranslatorFactory(final Dialect dialect) {
        if (dialect.getSqlAstTranslatorFactory() != null) {
            return dialect.getSqlAstTranslatorFactory();
        }
        return new StandardSqlAstTranslatorFactory();
    }
    
    private static boolean logWarnings(final ConfigurationService cfgService, final Dialect dialect) {
        return cfgService.getSetting("hibernate.jdbc.log.warnings", StandardConverters.BOOLEAN, dialect.isJdbcLogWarningsEnabledByDefault());
    }
    
    private static boolean globalQuoting(final ConfigurationService cfgService) {
        return cfgService.getSetting("hibernate.globally_quoted_identifiers", StandardConverters.BOOLEAN, false);
    }
    
    private boolean globalQuotingSkippedForColumnDefinitions(final ConfigurationService cfgService) {
        return cfgService.getSetting("hibernate.globally_quoted_identifiers_skip_column_definitions", StandardConverters.BOOLEAN, false);
    }
    
    private static boolean autoKeywordQuoting(final ConfigurationService cfgService) {
        return cfgService.getSetting("hibernate.auto_quote_keyword", StandardConverters.BOOLEAN, false);
    }
    
    public JdbcEnvironmentImpl(final DatabaseMetaData databaseMetaData, final Dialect dialect, final JdbcConnectionAccess jdbcConnectionAccess) throws SQLException {
        this.dialect = dialect;
        this.sqlAstTranslatorFactory = resolveSqlAstTranslatorFactory(dialect);
        this.sqlExceptionHelper = this.buildSqlExceptionHelper(dialect, false);
        NameQualifierSupport nameQualifierSupport = dialect.getNameQualifierSupport();
        if (nameQualifierSupport == null) {
            nameQualifierSupport = this.determineNameQualifierSupport(databaseMetaData);
        }
        this.nameQualifierSupport = nameQualifierSupport;
        final IdentifierHelperBuilder identifierHelperBuilder = IdentifierHelperBuilder.from(this);
        identifierHelperBuilder.setNameQualifierSupport(nameQualifierSupport);
        IdentifierHelper identifierHelper = null;
        try {
            identifierHelper = dialect.buildIdentifierHelper(identifierHelperBuilder, databaseMetaData);
        }
        catch (final SQLException sqle) {
            JdbcEnvironmentImpl.log.debug("There was a problem accessing DatabaseMetaData in building the JdbcEnvironment", sqle);
        }
        if (identifierHelper == null) {
            identifierHelper = identifierHelperBuilder.build();
        }
        this.identifierHelper = identifierHelper;
        this.extractedMetaDataSupport = new ExtractedDatabaseMetaDataImpl.Builder(this, true, jdbcConnectionAccess).apply(databaseMetaData).setSupportsNamedParameters(databaseMetaData.supportsNamedParameters()).build();
        this.currentCatalog = null;
        this.currentSchema = null;
        this.qualifiedObjectNameFormatter = new QualifiedObjectNameFormatterStandardImpl(nameQualifierSupport, databaseMetaData);
        this.lobCreatorBuilder = LobCreatorBuilderImpl.makeLobCreatorBuilder();
    }
    
    private NameQualifierSupport determineNameQualifierSupport(final DatabaseMetaData databaseMetaData) throws SQLException {
        final boolean supportsCatalogs = databaseMetaData.supportsCatalogsInTableDefinitions();
        final boolean supportsSchemas = databaseMetaData.supportsSchemasInTableDefinitions();
        if (supportsCatalogs && supportsSchemas) {
            return NameQualifierSupport.BOTH;
        }
        if (supportsCatalogs) {
            return NameQualifierSupport.CATALOG;
        }
        if (supportsSchemas) {
            return NameQualifierSupport.SCHEMA;
        }
        return NameQualifierSupport.NONE;
    }
    
    @Deprecated
    public JdbcEnvironmentImpl(final ServiceRegistryImplementor serviceRegistry, final Dialect dialect, final DatabaseMetaData databaseMetaData) throws SQLException {
        this(serviceRegistry, dialect);
    }
    
    public JdbcEnvironmentImpl(final ServiceRegistryImplementor serviceRegistry, final Dialect dialect, final DatabaseMetaData databaseMetaData, final JdbcConnectionAccess jdbcConnectionAccess) throws SQLException {
        this.dialect = dialect;
        this.sqlAstTranslatorFactory = resolveSqlAstTranslatorFactory(dialect);
        final ConfigurationService cfgService = serviceRegistry.requireService(ConfigurationService.class);
        this.sqlExceptionHelper = this.buildSqlExceptionHelper(dialect, logWarnings(cfgService, dialect));
        NameQualifierSupport nameQualifierSupport = dialect.getNameQualifierSupport();
        if (nameQualifierSupport == null) {
            nameQualifierSupport = this.determineNameQualifierSupport(databaseMetaData);
        }
        this.nameQualifierSupport = nameQualifierSupport;
        final IdentifierHelperBuilder identifierHelperBuilder = IdentifierHelperBuilder.from(this);
        identifierHelperBuilder.setGloballyQuoteIdentifiers(globalQuoting(cfgService));
        identifierHelperBuilder.setSkipGlobalQuotingForColumnDefinitions(this.globalQuotingSkippedForColumnDefinitions(cfgService));
        identifierHelperBuilder.setAutoQuoteKeywords(autoKeywordQuoting(cfgService));
        identifierHelperBuilder.setNameQualifierSupport(nameQualifierSupport);
        IdentifierHelper identifierHelper = null;
        try {
            identifierHelper = dialect.buildIdentifierHelper(identifierHelperBuilder, databaseMetaData);
        }
        catch (final SQLException sqle) {
            JdbcEnvironmentImpl.log.debug("There was a problem accessing DatabaseMetaData in building the JdbcEnvironment", sqle);
        }
        if (identifierHelper == null) {
            identifierHelper = identifierHelperBuilder.build();
        }
        this.identifierHelper = identifierHelper;
        this.extractedMetaDataSupport = new ExtractedDatabaseMetaDataImpl.Builder(this, true, jdbcConnectionAccess).apply(databaseMetaData).setConnectionSchemaName(this.determineCurrentSchemaName(databaseMetaData, serviceRegistry, dialect)).setSupportsNamedParameters(dialect.supportsNamedParameters(databaseMetaData)).build();
        this.currentCatalog = identifierHelper.toIdentifier(this.extractedMetaDataSupport.getConnectionCatalogName());
        this.currentSchema = identifierHelper.toIdentifier(this.extractedMetaDataSupport.getConnectionSchemaName());
        this.qualifiedObjectNameFormatter = new QualifiedObjectNameFormatterStandardImpl(nameQualifierSupport, databaseMetaData);
        this.lobCreatorBuilder = LobCreatorBuilderImpl.makeLobCreatorBuilder(dialect, cfgService.getSettings(), databaseMetaData.getConnection());
    }
    
    private String determineCurrentSchemaName(final DatabaseMetaData databaseMetaData, final ServiceRegistry serviceRegistry, final Dialect dialect) {
        final Object setting = serviceRegistry.requireService(ConfigurationService.class).getSettings().get("hibernate.schema_name_resolver");
        SchemaNameResolver schemaNameResolver;
        if (setting == null) {
            schemaNameResolver = dialect.getSchemaNameResolver();
        }
        else {
            schemaNameResolver = serviceRegistry.requireService(StrategySelector.class).resolveDefaultableStrategy(SchemaNameResolver.class, setting, dialect.getSchemaNameResolver());
        }
        try {
            return schemaNameResolver.resolveSchemaName(databaseMetaData.getConnection(), dialect);
        }
        catch (final Exception e) {
            JdbcEnvironmentImpl.log.debug("Unable to resolve connection default schema", e);
            return null;
        }
    }
    
    private SqlExceptionHelper buildSqlExceptionHelper(final Dialect dialect, final boolean logWarnings) {
        final SQLExceptionConversionDelegate dialectDelegate = dialect.buildSQLExceptionConversionDelegate();
        final SQLExceptionConversionDelegate[] delegates = (dialectDelegate == null) ? new SQLExceptionConversionDelegate[] { new SQLExceptionTypeDelegate(dialect), new SQLStateConversionDelegate(dialect) } : new SQLExceptionConversionDelegate[] { dialectDelegate, new SQLExceptionTypeDelegate(dialect), new SQLStateConversionDelegate(dialect) };
        return new SqlExceptionHelper(new StandardSQLExceptionConverter(delegates), logWarnings);
    }
    
    @Override
    public Dialect getDialect() {
        return this.dialect;
    }
    
    @Override
    public SqlAstTranslatorFactory getSqlAstTranslatorFactory() {
        return this.sqlAstTranslatorFactory;
    }
    
    @Override
    public ExtractedDatabaseMetaData getExtractedDatabaseMetaData() {
        return this.extractedMetaDataSupport;
    }
    
    @Override
    public Identifier getCurrentCatalog() {
        return this.currentCatalog;
    }
    
    @Override
    public Identifier getCurrentSchema() {
        return this.currentSchema;
    }
    
    @Override
    public QualifiedObjectNameFormatter getQualifiedObjectNameFormatter() {
        return this.qualifiedObjectNameFormatter;
    }
    
    @Override
    public IdentifierHelper getIdentifierHelper() {
        return this.identifierHelper;
    }
    
    @Override
    public NameQualifierSupport getNameQualifierSupport() {
        return this.nameQualifierSupport;
    }
    
    @Override
    public SqlExceptionHelper getSqlExceptionHelper() {
        return this.sqlExceptionHelper;
    }
    
    @Override
    public LobCreatorBuilder getLobCreatorBuilder() {
        return this.lobCreatorBuilder;
    }
    
    static {
        log = Logger.getLogger(JdbcEnvironmentImpl.class);
    }
}
