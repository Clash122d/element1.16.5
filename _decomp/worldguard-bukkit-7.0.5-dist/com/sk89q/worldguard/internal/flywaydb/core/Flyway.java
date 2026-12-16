// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.flywaydb.core;

import com.sk89q.worldguard.internal.flywaydb.core.internal.util.logging.LogFactory;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.jdbc.JdbcUtils;
import java.util.Iterator;
import java.util.Properties;
import com.sk89q.worldguard.internal.flywaydb.core.internal.resolver.CompositeMigrationResolver;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.PlaceholderReplacer;
import com.sk89q.worldguard.internal.flywaydb.core.internal.command.DbRepair;
import com.sk89q.worldguard.internal.flywaydb.core.internal.info.MigrationInfoServiceImpl;
import com.sk89q.worldguard.internal.flywaydb.core.api.MigrationInfoService;
import com.sk89q.worldguard.internal.flywaydb.core.internal.command.DbClean;
import com.sk89q.worldguard.internal.flywaydb.core.internal.command.DbValidate;
import com.sk89q.worldguard.internal.flywaydb.core.internal.metadatatable.MetaDataTable;
import com.sk89q.worldguard.internal.flywaydb.core.internal.command.DbMigrate;
import com.sk89q.worldguard.internal.flywaydb.core.internal.dbsupport.DbSupportFactory;
import java.util.Collection;
import com.sk89q.worldguard.internal.flywaydb.core.internal.command.DbInit;
import java.util.ArrayList;
import com.sk89q.worldguard.internal.flywaydb.core.internal.command.DbSchemas;
import com.sk89q.worldguard.internal.flywaydb.core.internal.metadatatable.MetaDataTableImpl;
import com.sk89q.worldguard.internal.flywaydb.core.internal.dbsupport.Schema;
import com.sk89q.worldguard.internal.flywaydb.core.internal.dbsupport.DbSupport;
import java.sql.Connection;
import java.util.List;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.ClassUtils;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.jdbc.DriverDataSource;
import com.sk89q.worldguard.internal.flywaydb.core.api.FlywayException;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.StringUtils;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.Location;
import java.util.HashMap;
import javax.sql.DataSource;
import com.sk89q.worldguard.internal.flywaydb.core.api.resolver.MigrationResolver;
import com.sk89q.worldguard.internal.flywaydb.core.api.callback.FlywayCallback;
import java.util.Map;
import com.sk89q.worldguard.internal.flywaydb.core.api.MigrationVersion;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.Locations;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.logging.Log;

public class Flyway
{
    private static final Log LOG;
    private static final String PLACEHOLDERS_PROPERTY_PREFIX = "flyway.placeholders.";
    private Locations locations;
    private String encoding;
    private String[] schemaNames;
    private String table;
    private MigrationVersion target;
    private Map<String, String> placeholders;
    private String placeholderPrefix;
    private String placeholderSuffix;
    private String sqlMigrationPrefix;
    private String sqlMigrationSeparator;
    private String sqlMigrationSuffix;
    private boolean ignoreFailedFutureMigration;
    private boolean validateOnMigrate;
    private boolean cleanOnValidationError;
    private MigrationVersion initVersion;
    private String initDescription;
    private boolean initOnMigrate;
    private boolean outOfOrder;
    private FlywayCallback[] callbacks;
    private MigrationResolver[] resolvers;
    private boolean createdDataSource;
    private DataSource dataSource;
    private ClassLoader classLoader;
    private boolean dbConnectionInfoPrinted;
    
    public Flyway() {
        this.locations = new Locations(new String[] { "db/migration" });
        this.encoding = "UTF-8";
        this.schemaNames = new String[0];
        this.table = "schema_version";
        this.target = MigrationVersion.LATEST;
        this.placeholders = new HashMap<String, String>();
        this.placeholderPrefix = "${";
        this.placeholderSuffix = "}";
        this.sqlMigrationPrefix = "V";
        this.sqlMigrationSeparator = "__";
        this.sqlMigrationSuffix = ".sql";
        this.validateOnMigrate = true;
        this.initVersion = MigrationVersion.fromVersion("1");
        this.initDescription = "<< Flyway Init >>";
        this.callbacks = new FlywayCallback[0];
        this.resolvers = new MigrationResolver[0];
        this.classLoader = Thread.currentThread().getContextClassLoader();
    }
    
    public String[] getLocations() {
        final String[] result = new String[this.locations.getLocations().size()];
        for (int i = 0; i < this.locations.getLocations().size(); ++i) {
            result[i] = this.locations.getLocations().get(i).toString();
        }
        return result;
    }
    
    public String getEncoding() {
        return this.encoding;
    }
    
    public String[] getSchemas() {
        return this.schemaNames;
    }
    
    public String getTable() {
        return this.table;
    }
    
    public MigrationVersion getTarget() {
        return this.target;
    }
    
    public Map<String, String> getPlaceholders() {
        return this.placeholders;
    }
    
    public String getPlaceholderPrefix() {
        return this.placeholderPrefix;
    }
    
    public String getPlaceholderSuffix() {
        return this.placeholderSuffix;
    }
    
    public String getSqlMigrationPrefix() {
        return this.sqlMigrationPrefix;
    }
    
    public String getSqlMigrationSeparator() {
        return this.sqlMigrationSeparator;
    }
    
    public String getSqlMigrationSuffix() {
        return this.sqlMigrationSuffix;
    }
    
    public boolean isIgnoreFailedFutureMigration() {
        return this.ignoreFailedFutureMigration;
    }
    
    public boolean isValidateOnMigrate() {
        return this.validateOnMigrate;
    }
    
    public boolean isCleanOnValidationError() {
        return this.cleanOnValidationError;
    }
    
    public MigrationVersion getInitVersion() {
        return this.initVersion;
    }
    
    public String getInitDescription() {
        return this.initDescription;
    }
    
    public boolean isInitOnMigrate() {
        return this.initOnMigrate;
    }
    
    public boolean isOutOfOrder() {
        return this.outOfOrder;
    }
    
    public MigrationResolver[] getResolvers() {
        return this.resolvers;
    }
    
    public DataSource getDataSource() {
        return this.dataSource;
    }
    
    public ClassLoader getClassLoader() {
        return this.classLoader;
    }
    
    public void setIgnoreFailedFutureMigration(final boolean ignoreFailedFutureMigration) {
        this.ignoreFailedFutureMigration = ignoreFailedFutureMigration;
    }
    
    public void setValidateOnMigrate(final boolean validateOnMigrate) {
        this.validateOnMigrate = validateOnMigrate;
    }
    
    public void setCleanOnValidationError(final boolean cleanOnValidationError) {
        this.cleanOnValidationError = cleanOnValidationError;
    }
    
    public void setLocations(final String... locations) {
        this.locations = new Locations(locations);
    }
    
    public void setEncoding(final String encoding) {
        this.encoding = encoding;
    }
    
    public void setSchemas(final String... schemas) {
        this.schemaNames = schemas;
    }
    
    public void setTable(final String table) {
        this.table = table;
    }
    
    public void setTarget(final MigrationVersion target) {
        this.target = target;
    }
    
    public void setTarget(final String target) {
        this.target = MigrationVersion.fromVersion(target);
    }
    
    public void setPlaceholders(final Map<String, String> placeholders) {
        this.placeholders = placeholders;
    }
    
    public void setPlaceholderPrefix(final String placeholderPrefix) {
        this.placeholderPrefix = placeholderPrefix;
    }
    
    public void setPlaceholderSuffix(final String placeholderSuffix) {
        this.placeholderSuffix = placeholderSuffix;
    }
    
    public void setSqlMigrationPrefix(final String sqlMigrationPrefix) {
        this.sqlMigrationPrefix = sqlMigrationPrefix;
    }
    
    public void setSqlMigrationSeparator(final String sqlMigrationSeparator) {
        if (!StringUtils.hasLength(sqlMigrationSeparator)) {
            throw new FlywayException("sqlMigrationSeparator cannot be empty!");
        }
        this.sqlMigrationSeparator = sqlMigrationSeparator;
    }
    
    public void setSqlMigrationSuffix(final String sqlMigrationSuffix) {
        this.sqlMigrationSuffix = sqlMigrationSuffix;
    }
    
    public void setDataSource(final DataSource dataSource) {
        this.dataSource = dataSource;
        this.createdDataSource = false;
    }
    
    public void setDataSource(final String url, final String user, final String password, final String... initSqls) {
        this.dataSource = new DriverDataSource(this.classLoader, null, url, user, password, initSqls);
        this.createdDataSource = true;
    }
    
    public void setClassLoader(final ClassLoader classLoader) {
        this.classLoader = classLoader;
    }
    
    public void setInitVersion(final MigrationVersion initVersion) {
        this.initVersion = initVersion;
    }
    
    public void setInitVersion(final String initVersion) {
        this.initVersion = MigrationVersion.fromVersion(initVersion);
    }
    
    public void setInitDescription(final String initDescription) {
        this.initDescription = initDescription;
    }
    
    public void setInitOnMigrate(final boolean initOnMigrate) {
        this.initOnMigrate = initOnMigrate;
    }
    
    public void setOutOfOrder(final boolean outOfOrder) {
        this.outOfOrder = outOfOrder;
    }
    
    public FlywayCallback[] getCallbacks() {
        return this.callbacks;
    }
    
    public void setCallbacks(final FlywayCallback... callbacks) {
        this.callbacks = callbacks;
    }
    
    public void setCallbacks(final String... callbacks) {
        final List<FlywayCallback> callbackList = ClassUtils.instantiateAll(callbacks, this.classLoader);
        this.callbacks = callbackList.toArray(new FlywayCallback[callbacks.length]);
    }
    
    public void setResolvers(final MigrationResolver... resolvers) {
        this.resolvers = resolvers;
    }
    
    public void setResolvers(final String... resolvers) {
        final List<MigrationResolver> resolverList = ClassUtils.instantiateAll(resolvers, this.classLoader);
        this.resolvers = resolverList.toArray(new MigrationResolver[resolvers.length]);
    }
    
    public int migrate() throws FlywayException {
        return this.execute((Command<Integer>)new Command<Integer>() {
            @Override
            public Integer execute(final Connection connectionMetaDataTable, final Connection connectionUserObjects, final DbSupport dbSupport, final Schema[] schemas) {
                final MetaDataTable metaDataTable = new MetaDataTableImpl(dbSupport, schemas[0].getTable(Flyway.this.table), Flyway.this.classLoader);
                final MigrationResolver migrationResolver = Flyway.this.createMigrationResolver(dbSupport);
                if (Flyway.this.validateOnMigrate) {
                    Flyway.this.doValidate(connectionMetaDataTable, connectionUserObjects, migrationResolver, metaDataTable, schemas, true);
                }
                new DbSchemas(connectionMetaDataTable, schemas, metaDataTable).create();
                if (!metaDataTable.hasSchemasMarker() && !metaDataTable.hasInitMarker() && !metaDataTable.hasAppliedMigrations()) {
                    final List<Schema> nonEmptySchemas = new ArrayList<Schema>();
                    for (final Schema schema : schemas) {
                        if (!schema.empty()) {
                            nonEmptySchemas.add(schema);
                        }
                    }
                    if (Flyway.this.initOnMigrate || nonEmptySchemas.isEmpty()) {
                        if (Flyway.this.initOnMigrate && !nonEmptySchemas.isEmpty()) {
                            new DbInit(connectionMetaDataTable, metaDataTable, Flyway.this.initVersion, Flyway.this.initDescription, Flyway.this.callbacks).init();
                        }
                    }
                    else {
                        if (nonEmptySchemas.size() != 1) {
                            throw new FlywayException("Found non-empty schemas " + StringUtils.collectionToCommaDelimitedString(nonEmptySchemas) + " without metadata table! Use init()" + " or set initOnMigrate to true to initialize the metadata table.");
                        }
                        final Schema schema2 = nonEmptySchemas.get(0);
                        if (schema2.allTables().length != 1 || !schema2.getTable(Flyway.this.table).exists()) {
                            throw new FlywayException("Found non-empty schema " + schema2 + " without metadata table! Use init()" + " or set initOnMigrate to true to initialize the metadata table.");
                        }
                    }
                }
                final DbSupport dbSupportUserObjects = DbSupportFactory.createDbSupport(connectionUserObjects, false);
                final Schema originalSchemaUserObjects = dbSupportUserObjects.getCurrentSchema();
                final boolean schemaChange = !schemas[0].equals(originalSchemaUserObjects);
                if (schemaChange) {
                    dbSupportUserObjects.setCurrentSchema(schemas[0]);
                }
                final DbMigrate dbMigrate = new DbMigrate(connectionMetaDataTable, connectionUserObjects, dbSupport, metaDataTable, schemas[0], migrationResolver, Flyway.this.target, Flyway.this.ignoreFailedFutureMigration, Flyway.this.outOfOrder, Flyway.this.callbacks);
                try {
                    return dbMigrate.migrate();
                }
                finally {
                    if (schemaChange) {
                        dbSupportUserObjects.setCurrentSchema(originalSchemaUserObjects);
                    }
                }
            }
        });
    }
    
    public void validate() throws FlywayException {
        this.execute((Command<Object>)new Command<Void>() {
            @Override
            public Void execute(final Connection connectionMetaDataTable, final Connection connectionUserObjects, final DbSupport dbSupport, final Schema[] schemas) {
                final MetaDataTable metaDataTable = new MetaDataTableImpl(dbSupport, schemas[0].getTable(Flyway.this.table), Flyway.this.classLoader);
                final MigrationResolver migrationResolver = Flyway.this.createMigrationResolver(dbSupport);
                Flyway.this.doValidate(connectionMetaDataTable, connectionUserObjects, migrationResolver, metaDataTable, schemas, false);
                return null;
            }
        });
    }
    
    private void doValidate(final Connection connectionMetaDataTable, final Connection connectionUserObjects, final MigrationResolver migrationResolver, final MetaDataTable metaDataTable, final Schema[] schemas, final boolean pending) {
        final String validationError = new DbValidate(connectionMetaDataTable, connectionUserObjects, metaDataTable, migrationResolver, this.target, this.outOfOrder, pending, this.callbacks).validate();
        if (validationError != null) {
            if (!this.cleanOnValidationError) {
                throw new FlywayException("Validate failed. Found differences between applied migrations and available migrations: " + validationError);
            }
            new DbClean(connectionMetaDataTable, metaDataTable, schemas, this.callbacks).clean();
        }
    }
    
    public void clean() {
        this.execute((Command<Object>)new Command<Void>() {
            @Override
            public Void execute(final Connection connectionMetaDataTable, final Connection connectionUserObjects, final DbSupport dbSupport, final Schema[] schemas) {
                final MetaDataTableImpl metaDataTable = new MetaDataTableImpl(dbSupport, schemas[0].getTable(Flyway.this.table), Flyway.this.classLoader);
                new DbClean(connectionMetaDataTable, metaDataTable, schemas, Flyway.this.callbacks).clean();
                return null;
            }
        });
    }
    
    public MigrationInfoService info() {
        return this.execute((Command<MigrationInfoService>)new Command<MigrationInfoService>() {
            @Override
            public MigrationInfoService execute(final Connection connectionMetaDataTable, final Connection connectionUserObjects, final DbSupport dbSupport, final Schema[] schemas) {
                for (final FlywayCallback callback : Flyway.this.getCallbacks()) {
                    callback.beforeInfo(connectionUserObjects);
                }
                final MigrationResolver migrationResolver = Flyway.this.createMigrationResolver(dbSupport);
                final MetaDataTable metaDataTable = new MetaDataTableImpl(dbSupport, schemas[0].getTable(Flyway.this.table), Flyway.this.classLoader);
                final MigrationInfoServiceImpl migrationInfoService = new MigrationInfoServiceImpl(migrationResolver, metaDataTable, Flyway.this.target, Flyway.this.outOfOrder, true);
                migrationInfoService.refresh();
                for (final FlywayCallback callback2 : Flyway.this.getCallbacks()) {
                    callback2.afterInfo(connectionUserObjects);
                }
                return migrationInfoService;
            }
        });
    }
    
    public void init() throws FlywayException {
        this.execute((Command<Object>)new Command<Void>() {
            @Override
            public Void execute(final Connection connectionMetaDataTable, final Connection connectionUserObjects, final DbSupport dbSupport, final Schema[] schemas) {
                final MetaDataTable metaDataTable = new MetaDataTableImpl(dbSupport, schemas[0].getTable(Flyway.this.table), Flyway.this.classLoader);
                new DbSchemas(connectionMetaDataTable, schemas, metaDataTable).create();
                new DbInit(connectionMetaDataTable, metaDataTable, Flyway.this.initVersion, Flyway.this.initDescription, Flyway.this.callbacks).init();
                return null;
            }
        });
    }
    
    public void repair() throws FlywayException {
        this.execute((Command<Object>)new Command<Void>() {
            @Override
            public Void execute(final Connection connectionMetaDataTable, final Connection connectionUserObjects, final DbSupport dbSupport, final Schema[] schemas) {
                final MigrationResolver migrationResolver = Flyway.this.createMigrationResolver(dbSupport);
                final MetaDataTable metaDataTable = new MetaDataTableImpl(dbSupport, schemas[0].getTable(Flyway.this.table), Flyway.this.classLoader);
                new DbRepair(connectionMetaDataTable, migrationResolver, metaDataTable, Flyway.this.callbacks).repair();
                return null;
            }
        });
    }
    
    private MigrationResolver createMigrationResolver(final DbSupport dbSupport) {
        final PlaceholderReplacer placeholderReplacer = new PlaceholderReplacer(this.placeholders, this.placeholderPrefix, this.placeholderSuffix);
        return new CompositeMigrationResolver(dbSupport, this.classLoader, this.locations, this.encoding, this.sqlMigrationPrefix, this.sqlMigrationSeparator, this.sqlMigrationSuffix, placeholderReplacer, this.resolvers);
    }
    
    public void configure(final Properties properties) {
        final String driverProp = properties.getProperty("flyway.driver");
        final String urlProp = properties.getProperty("flyway.url");
        final String userProp = properties.getProperty("flyway.user");
        final String passwordProp = properties.getProperty("flyway.password");
        if (StringUtils.hasText(urlProp)) {
            this.setDataSource(new DriverDataSource(this.classLoader, driverProp, urlProp, userProp, passwordProp, new String[0]));
        }
        else if (!StringUtils.hasText(urlProp) && (StringUtils.hasText(driverProp) || StringUtils.hasText(userProp) || StringUtils.hasText(passwordProp))) {
            Flyway.LOG.warn("Discarding INCOMPLETE dataSource configuration! flyway.url must be set.");
        }
        final String locationsProp = properties.getProperty("flyway.locations");
        if (locationsProp != null) {
            this.setLocations(StringUtils.tokenizeToStringArray(locationsProp, ","));
        }
        final String placeholderPrefixProp = properties.getProperty("flyway.placeholderPrefix");
        if (placeholderPrefixProp != null) {
            this.setPlaceholderPrefix(placeholderPrefixProp);
        }
        final String placeholderSuffixProp = properties.getProperty("flyway.placeholderSuffix");
        if (placeholderSuffixProp != null) {
            this.setPlaceholderSuffix(placeholderSuffixProp);
        }
        final String sqlMigrationPrefixProp = properties.getProperty("flyway.sqlMigrationPrefix");
        if (sqlMigrationPrefixProp != null) {
            this.setSqlMigrationPrefix(sqlMigrationPrefixProp);
        }
        final String sqlMigrationSeparatorProp = properties.getProperty("flyway.sqlMigrationSeparator");
        if (sqlMigrationSeparatorProp != null) {
            this.setSqlMigrationSeparator(sqlMigrationSeparatorProp);
        }
        final String sqlMigrationSuffixProp = properties.getProperty("flyway.sqlMigrationSuffix");
        if (sqlMigrationSuffixProp != null) {
            this.setSqlMigrationSuffix(sqlMigrationSuffixProp);
        }
        final String encodingProp = properties.getProperty("flyway.encoding");
        if (encodingProp != null) {
            this.setEncoding(encodingProp);
        }
        final String schemasProp = properties.getProperty("flyway.schemas");
        if (schemasProp != null) {
            this.setSchemas(StringUtils.tokenizeToStringArray(schemasProp, ","));
        }
        final String tableProp = properties.getProperty("flyway.table");
        if (tableProp != null) {
            this.setTable(tableProp);
        }
        final String cleanOnValidationErrorProp = properties.getProperty("flyway.cleanOnValidationError");
        if (cleanOnValidationErrorProp != null) {
            this.setCleanOnValidationError(Boolean.parseBoolean(cleanOnValidationErrorProp));
        }
        final String validateOnMigrateProp = properties.getProperty("flyway.validateOnMigrate");
        if (validateOnMigrateProp != null) {
            this.setValidateOnMigrate(Boolean.parseBoolean(validateOnMigrateProp));
        }
        final String initVersionProp = properties.getProperty("flyway.initVersion");
        if (initVersionProp != null) {
            this.setInitVersion(MigrationVersion.fromVersion(initVersionProp));
        }
        final String initDescriptionProp = properties.getProperty("flyway.initDescription");
        if (initDescriptionProp != null) {
            this.setInitDescription(initDescriptionProp);
        }
        final String initOnMigrateProp = properties.getProperty("flyway.initOnMigrate");
        if (initOnMigrateProp != null) {
            this.setInitOnMigrate(Boolean.parseBoolean(initOnMigrateProp));
        }
        final String ignoreFailedFutureMigrationProp = properties.getProperty("flyway.ignoreFailedFutureMigration");
        if (ignoreFailedFutureMigrationProp != null) {
            this.setIgnoreFailedFutureMigration(Boolean.parseBoolean(ignoreFailedFutureMigrationProp));
        }
        final String targetProp = properties.getProperty("flyway.target");
        if (targetProp != null) {
            this.setTarget(MigrationVersion.fromVersion(targetProp));
        }
        final String outOfOrderProp = properties.getProperty("flyway.outOfOrder");
        if (outOfOrderProp != null) {
            this.setOutOfOrder(Boolean.parseBoolean(outOfOrderProp));
        }
        final String resolversProp = properties.getProperty("flyway.resolvers");
        if (StringUtils.hasLength(resolversProp)) {
            this.setResolvers(StringUtils.tokenizeToStringArray(resolversProp, ","));
        }
        final String callbacksProp = properties.getProperty("flyway.callbacks");
        if (StringUtils.hasLength(callbacksProp)) {
            this.setCallbacks(StringUtils.tokenizeToStringArray(callbacksProp, ","));
        }
        final Map<String, String> placeholdersFromProps = new HashMap<String, String>(this.placeholders);
        for (final Object property : properties.keySet()) {
            final String propertyName = (String)property;
            if (propertyName.startsWith("flyway.placeholders.") && propertyName.length() > "flyway.placeholders.".length()) {
                final String placeholderName = propertyName.substring("flyway.placeholders.".length());
                final String placeholderValue = properties.getProperty(propertyName);
                placeholdersFromProps.put(placeholderName, placeholderValue);
            }
        }
        this.setPlaceholders(placeholdersFromProps);
    }
    
     <T> T execute(final Command<T> command) {
        Connection connectionMetaDataTable = null;
        Connection connectionUserObjects = null;
        T result;
        try {
            if (this.dataSource == null) {
                throw new FlywayException("DataSource not set! Check your configuration!");
            }
            connectionMetaDataTable = JdbcUtils.openConnection(this.dataSource);
            connectionUserObjects = JdbcUtils.openConnection(this.dataSource);
            final DbSupport dbSupport = DbSupportFactory.createDbSupport(connectionMetaDataTable, !this.dbConnectionInfoPrinted);
            this.dbConnectionInfoPrinted = true;
            Flyway.LOG.debug("DDL Transactions Supported: " + dbSupport.supportsDdlTransactions());
            if (this.schemaNames.length == 0) {
                final Schema currentSchema = dbSupport.getCurrentSchema();
                if (currentSchema == null) {
                    throw new FlywayException("Unable to determine schema for the metadata table. Set a default schema for the connection or specify one using the schemas property!");
                }
                this.setSchemas(currentSchema.getName());
            }
            if (this.schemaNames.length == 1) {
                Flyway.LOG.debug("Schema: " + this.schemaNames[0]);
            }
            else {
                Flyway.LOG.debug("Schemas: " + StringUtils.arrayToCommaDelimitedString(this.schemaNames));
            }
            final Schema[] schemas = new Schema[this.schemaNames.length];
            for (int i = 0; i < this.schemaNames.length; ++i) {
                schemas[i] = dbSupport.getSchema(this.schemaNames[i]);
            }
            result = command.execute(connectionMetaDataTable, connectionUserObjects, dbSupport, schemas);
        }
        finally {
            JdbcUtils.closeConnection(connectionUserObjects);
            JdbcUtils.closeConnection(connectionMetaDataTable);
            if (this.dataSource instanceof DriverDataSource && this.createdDataSource) {
                ((DriverDataSource)this.dataSource).close();
            }
        }
        return result;
    }
    
    static {
        LOG = LogFactory.getLog(Flyway.class);
    }
    
    interface Command<T>
    {
        T execute(final Connection p0, final Connection p1, final DbSupport p2, final Schema[] p3);
    }
}
