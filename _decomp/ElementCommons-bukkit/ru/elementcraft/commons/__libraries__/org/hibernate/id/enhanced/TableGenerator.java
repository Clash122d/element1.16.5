// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id.enhanced;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Namespace;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PrimaryKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.ExportableColumn;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.Size;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.StandardBasicTypes;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Database;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.HibernateMonitoringEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.internal.FormatStyle;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.WorkExecutorVisitable;
import java.sql.SQLException;
import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.AbstractReturningWork;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionEventListenerManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.SqlStatementLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.IdentifierGeneratorHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.IntegralDataTypeHolder;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.InitCommand;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.SqlStringGenerationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedNameParser;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.NullnessHelper;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.IncubationLogger;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.selector.spi.StrategySelector;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.config.ConfigurationHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.config.spi.StandardConverters;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.config.spi.ConfigurationService;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import java.util.Properties;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedName;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.PersistentIdentifierGenerator;

public class TableGenerator implements PersistentIdentifierGenerator
{
    private static final CoreMessageLogger LOG;
    public static final String CONFIG_PREFER_SEGMENT_PER_ENTITY = "prefer_entity_table_as_segment_value";
    public static final String TABLE_PARAM = "table_name";
    public static final String DEF_TABLE = "hibernate_sequences";
    public static final String VALUE_COLUMN_PARAM = "value_column_name";
    public static final String DEF_VALUE_COLUMN = "next_val";
    public static final String SEGMENT_COLUMN_PARAM = "segment_column_name";
    public static final String DEF_SEGMENT_COLUMN = "sequence_name";
    public static final String SEGMENT_VALUE_PARAM = "segment_value";
    public static final String DEF_SEGMENT_VALUE = "default";
    public static final String SEGMENT_LENGTH_PARAM = "segment_value_length";
    public static final int DEF_SEGMENT_LENGTH = 255;
    private boolean storeLastUsedValue;
    private Type identifierType;
    private QualifiedName qualifiedTableName;
    private QualifiedName physicalTableName;
    private String segmentColumnName;
    private String segmentValue;
    private int segmentValueLength;
    private String valueColumnName;
    private int initialValue;
    private int incrementSize;
    private String selectQuery;
    private String insertQuery;
    private String updateQuery;
    private Optimizer optimizer;
    private long accessCount;
    private String contributor;
    
    public final Type getIdentifierType() {
        return this.identifierType;
    }
    
    public final String getTableName() {
        return this.qualifiedTableName.render();
    }
    
    public final String getSegmentColumnName() {
        return this.segmentColumnName;
    }
    
    public final String getSegmentValue() {
        return this.segmentValue;
    }
    
    public final int getSegmentValueLength() {
        return this.segmentValueLength;
    }
    
    public final String getValueColumnName() {
        return this.valueColumnName;
    }
    
    public final int getInitialValue() {
        return this.initialValue;
    }
    
    public final int getIncrementSize() {
        return this.incrementSize;
    }
    
    @Override
    public final Optimizer getOptimizer() {
        return this.optimizer;
    }
    
    public final long getTableAccessCount() {
        return this.accessCount;
    }
    
    @Deprecated
    public String[] getAllSqlForTests() {
        return new String[] { this.selectQuery, this.insertQuery, this.updateQuery };
    }
    
    @Override
    public void configure(final Type type, final Properties parameters, final ServiceRegistry serviceRegistry) throws MappingException {
        this.storeLastUsedValue = serviceRegistry.requireService(ConfigurationService.class).getSetting("hibernate.id.generator.stored_last_used", StandardConverters.BOOLEAN, true);
        this.identifierType = type;
        final JdbcEnvironment jdbcEnvironment = serviceRegistry.requireService(JdbcEnvironment.class);
        this.qualifiedTableName = this.determineGeneratorTableName(parameters, jdbcEnvironment, serviceRegistry);
        this.segmentColumnName = this.determineSegmentColumnName(parameters, jdbcEnvironment);
        this.valueColumnName = this.determineValueColumnName(parameters, jdbcEnvironment);
        this.segmentValue = this.determineSegmentValue(parameters);
        this.segmentValueLength = this.determineSegmentColumnSize(parameters);
        this.initialValue = this.determineInitialValue(parameters);
        this.incrementSize = this.determineIncrementSize(parameters);
        this.optimizer = OptimizerFactory.buildOptimizer(determineOptimizationStrategy(parameters, this.incrementSize), this.identifierType.getReturnedClass(), this.incrementSize, ConfigurationHelper.getInt("initial_value", parameters, -1));
        this.contributor = parameters.getProperty("CONTRIBUTOR");
        if (this.contributor == null) {
            this.contributor = "orm";
        }
    }
    
    private static OptimizerDescriptor determineOptimizationStrategy(final Properties parameters, final int incrementSize) {
        return StandardOptimizerDescriptor.fromExternalName(ConfigurationHelper.getString("optimizer", parameters, OptimizerFactory.determineImplicitOptimizerName(incrementSize, parameters)));
    }
    
    protected QualifiedName determineGeneratorTableName(final Properties params, final JdbcEnvironment jdbcEnvironment, final ServiceRegistry serviceRegistry) {
        final String explicitTableName = ConfigurationHelper.getString("table_name", params);
        if (!StringHelper.isNotEmpty(explicitTableName)) {
            final StrategySelector strategySelector = serviceRegistry.requireService(StrategySelector.class);
            final Supplier[] valueSuppliers = { () -> {
                    final String localSetting = ConfigurationHelper.getString("hibernate.id.db_structure_naming_strategy", params);
                    if (localSetting != null) {
                        IncubationLogger.INCUBATION_LOGGER.incubatingSetting("hibernate.id.db_structure_naming_strategy");
                    }
                    return localSetting;
                }, () -> {
                    final ConfigurationService configurationService = serviceRegistry.requireService(ConfigurationService.class);
                    final String globalSetting = ConfigurationHelper.getString("hibernate.id.db_structure_naming_strategy", configurationService.getSettings());
                    if (globalSetting != null) {
                        IncubationLogger.INCUBATION_LOGGER.incubatingSetting("hibernate.id.db_structure_naming_strategy");
                    }
                    return globalSetting;
                }, null };
            final int n = 2;
            final Class<StandardNamingStrategy> obj = StandardNamingStrategy.class;
            Objects.requireNonNull(obj);
            valueSuppliers[n] = obj::getName;
            final String namingStrategySetting = NullnessHelper.coalesceSuppliedValues((Supplier<String>[])valueSuppliers);
            final ImplicitDatabaseObjectNamingStrategy namingStrategy = strategySelector.resolveStrategy(ImplicitDatabaseObjectNamingStrategy.class, namingStrategySetting);
            final Identifier catalog = jdbcEnvironment.getIdentifierHelper().toIdentifier(ConfigurationHelper.getString("catalog", params));
            final Identifier schema = jdbcEnvironment.getIdentifierHelper().toIdentifier(ConfigurationHelper.getString("schema", params));
            return namingStrategy.determineTableName(catalog, schema, params, serviceRegistry);
        }
        if (explicitTableName.contains(".")) {
            return QualifiedNameParser.INSTANCE.parse(explicitTableName);
        }
        final Identifier catalog2 = jdbcEnvironment.getIdentifierHelper().toIdentifier(ConfigurationHelper.getString("catalog", params));
        final Identifier schema2 = jdbcEnvironment.getIdentifierHelper().toIdentifier(ConfigurationHelper.getString("schema", params));
        return new QualifiedNameParser.NameParts(catalog2, schema2, jdbcEnvironment.getIdentifierHelper().toIdentifier(explicitTableName));
    }
    
    protected String determineSegmentColumnName(final Properties params, final JdbcEnvironment jdbcEnvironment) {
        final String name = ConfigurationHelper.getString("segment_column_name", params, "sequence_name");
        return jdbcEnvironment.getIdentifierHelper().toIdentifier(name).render(jdbcEnvironment.getDialect());
    }
    
    protected String determineValueColumnName(final Properties params, final JdbcEnvironment jdbcEnvironment) {
        final String name = ConfigurationHelper.getString("value_column_name", params, "next_val");
        return jdbcEnvironment.getIdentifierHelper().toIdentifier(name).render(jdbcEnvironment.getDialect());
    }
    
    protected String determineSegmentValue(final Properties params) {
        String segmentValue = params.getProperty("segment_value");
        if (StringHelper.isEmpty(segmentValue)) {
            segmentValue = this.determineDefaultSegmentValue(params);
        }
        return segmentValue;
    }
    
    protected String determineDefaultSegmentValue(final Properties params) {
        final boolean preferSegmentPerEntity = ConfigurationHelper.getBoolean("prefer_entity_table_as_segment_value", params);
        final String defaultToUse = preferSegmentPerEntity ? params.getProperty("target_table") : "default";
        TableGenerator.LOG.usingDefaultIdGeneratorSegmentValue(this.qualifiedTableName.render(), this.segmentColumnName, defaultToUse);
        return defaultToUse;
    }
    
    protected int determineSegmentColumnSize(final Properties params) {
        return ConfigurationHelper.getInt("segment_value_length", params, 255);
    }
    
    protected int determineInitialValue(final Properties params) {
        return ConfigurationHelper.getInt("initial_value", params, 1);
    }
    
    protected int determineIncrementSize(final Properties params) {
        return ConfigurationHelper.getInt("increment_size", params, 50);
    }
    
    protected String buildSelectQuery(final String formattedPhysicalTableName, final SqlStringGenerationContext context) {
        final String alias = "tbl";
        final String query = "select " + StringHelper.qualify("tbl", this.valueColumnName) + " from " + formattedPhysicalTableName + " tbl where " + StringHelper.qualify("tbl", this.segmentColumnName) + "=?";
        final LockOptions lockOptions = new LockOptions(LockMode.PESSIMISTIC_WRITE);
        lockOptions.setAliasSpecificLockMode("tbl", LockMode.PESSIMISTIC_WRITE);
        final Map<String, String[]> updateTargetColumnsMap = Collections.singletonMap("tbl", new String[] { this.valueColumnName });
        return context.getDialect().applyLocksToSql(query, lockOptions, updateTargetColumnsMap);
    }
    
    protected String buildUpdateQuery(final String formattedPhysicalTableName, final SqlStringGenerationContext context) {
        return "update " + formattedPhysicalTableName + " set " + this.valueColumnName + "=?  where " + this.valueColumnName + "=? and " + this.segmentColumnName + "=?";
    }
    
    protected String buildInsertQuery(final String formattedPhysicalTableName, final SqlStringGenerationContext context) {
        return "insert into " + formattedPhysicalTableName + " (" + this.segmentColumnName + ", " + this.valueColumnName + ")  values (?,?)";
    }
    
    protected InitCommand generateInsertInitCommand(final SqlStringGenerationContext context) {
        final String renderedTableName = context.format(this.physicalTableName);
        int value = this.initialValue;
        if (this.storeLastUsedValue) {
            value = this.initialValue - 1;
        }
        return new InitCommand(new String[] { "insert into " + renderedTableName + "(" + this.segmentColumnName + ", " + this.valueColumnName + ") values ('" + this.segmentValue + "'," + value });
    }
    
    private IntegralDataTypeHolder makeValue() {
        return IdentifierGeneratorHelper.getIntegralDataTypeHolder(this.identifierType.getReturnedClass());
    }
    
    @Override
    public Object generate(final SharedSessionContractImplementor session, final Object obj) {
        final SqlStatementLogger statementLogger = session.getFactory().getJdbcServices().getSqlStatementLogger();
        final SessionEventListenerManager statsCollector = session.getEventListenerManager();
        return this.optimizer.generate(new AccessCallback() {
            @Override
            public IntegralDataTypeHolder getNextValue() {
                return session.getTransactionCoordinator().createIsolationDelegate().delegateWork((WorkExecutorVisitable<IntegralDataTypeHolder>)new AbstractReturningWork<IntegralDataTypeHolder>() {
                    @Override
                    public IntegralDataTypeHolder execute(final Connection connection) throws SQLException {
                        return TableGenerator.this.nextValue(connection, statementLogger, statsCollector, session);
                    }
                }, true);
            }
            
            @Override
            public String getTenantIdentifier() {
                return session.getTenantIdentifier();
            }
        });
    }
    
    private IntegralDataTypeHolder nextValue(final Connection connection, final SqlStatementLogger logger, final SessionEventListenerManager listener, final SharedSessionContractImplementor session) throws SQLException {
        final IntegralDataTypeHolder value = this.makeValue();
        int rows;
        do {
            try (final PreparedStatement selectPS = this.prepareStatement(connection, this.selectQuery, logger, listener, session)) {
                selectPS.setString(1, this.segmentValue);
                final ResultSet selectRS = this.executeQuery(selectPS, listener, this.selectQuery, session);
                if (!selectRS.next()) {
                    long initializationValue;
                    if (this.storeLastUsedValue) {
                        initializationValue = this.initialValue - 1;
                    }
                    else {
                        initializationValue = this.initialValue;
                    }
                    value.initialize(initializationValue);
                    try (final PreparedStatement statement = this.prepareStatement(connection, this.insertQuery, logger, listener, session)) {
                        TableGenerator.LOG.tracef("binding parameter [%s] - [%s]", 1, this.segmentValue);
                        statement.setString(1, this.segmentValue);
                        value.bind(statement, 2);
                        this.executeUpdate(statement, listener, this.insertQuery, session);
                    }
                }
                else {
                    int defaultValue;
                    if (this.storeLastUsedValue) {
                        defaultValue = 0;
                    }
                    else {
                        defaultValue = 1;
                    }
                    value.initialize(selectRS, defaultValue);
                }
                selectRS.close();
            }
            catch (final SQLException e) {
                TableGenerator.LOG.unableToReadOrInitHiValue(e);
                throw e;
            }
            try (final PreparedStatement statement2 = this.prepareStatement(connection, this.updateQuery, logger, listener, session)) {
                final IntegralDataTypeHolder updateValue = value.copy();
                if (this.optimizer.applyIncrementSizeToSourceValues()) {
                    updateValue.add(this.incrementSize);
                }
                else {
                    updateValue.increment();
                }
                updateValue.bind(statement2, 1);
                value.bind(statement2, 2);
                statement2.setString(3, this.segmentValue);
                rows = this.executeUpdate(statement2, listener, this.updateQuery, session);
            }
            catch (final SQLException e) {
                TableGenerator.LOG.unableToUpdateQueryHiValue(this.physicalTableName.render(), e);
                throw e;
            }
        } while (rows == 0);
        ++this.accessCount;
        if (this.storeLastUsedValue) {
            return value.increment();
        }
        return value;
    }
    
    private PreparedStatement prepareStatement(final Connection connection, final String sql, final SqlStatementLogger logger, final SessionEventListenerManager listener, final SharedSessionContractImplementor session) throws SQLException {
        logger.logStatement(sql, FormatStyle.BASIC.getFormatter());
        final EventManager eventManager = session.getEventManager();
        final HibernateMonitoringEvent jdbcPreparedStatementCreation = eventManager.beginJdbcPreparedStatementCreationEvent();
        try {
            listener.jdbcPrepareStatementStart();
            return connection.prepareStatement(sql);
        }
        finally {
            eventManager.completeJdbcPreparedStatementCreationEvent(jdbcPreparedStatementCreation, sql);
            listener.jdbcPrepareStatementEnd();
        }
    }
    
    private int executeUpdate(final PreparedStatement ps, final SessionEventListenerManager listener, final String sql, final SharedSessionContractImplementor session) throws SQLException {
        final EventManager eventManager = session.getEventManager();
        final HibernateMonitoringEvent jdbcPreparedStatementExecutionEvent = eventManager.beginJdbcPreparedStatementExecutionEvent();
        try {
            listener.jdbcExecuteStatementStart();
            return ps.executeUpdate();
        }
        finally {
            eventManager.completeJdbcPreparedStatementExecutionEvent(jdbcPreparedStatementExecutionEvent, sql);
            listener.jdbcExecuteStatementEnd();
        }
    }
    
    private ResultSet executeQuery(final PreparedStatement ps, final SessionEventListenerManager listener, final String sql, final SharedSessionContractImplementor session) throws SQLException {
        final EventManager eventManager = session.getEventManager();
        final HibernateMonitoringEvent jdbcPreparedStatementExecutionEvent = eventManager.beginJdbcPreparedStatementExecutionEvent();
        try {
            listener.jdbcExecuteStatementStart();
            return ps.executeQuery();
        }
        finally {
            eventManager.completeJdbcPreparedStatementExecutionEvent(jdbcPreparedStatementExecutionEvent, sql);
            listener.jdbcExecuteStatementEnd();
        }
    }
    
    @Override
    public void registerExportables(final Database database) {
        final Namespace namespace = database.locateNamespace(this.qualifiedTableName.getCatalogName(), this.qualifiedTableName.getSchemaName());
        Table table = namespace.locateTable(this.qualifiedTableName.getObjectName());
        if (table == null) {
            table = namespace.createTable(this.qualifiedTableName.getObjectName(), identifier -> new Table(this.contributor, namespace, identifier, false));
            final BasicTypeRegistry basicTypeRegistry = database.getTypeConfiguration().getBasicTypeRegistry();
            final Column segmentColumn = new ExportableColumn(database, table, this.segmentColumnName, basicTypeRegistry.resolve(StandardBasicTypes.STRING), database.getTypeConfiguration().getDdlTypeRegistry().getTypeName(12, Size.length(this.segmentValueLength)));
            segmentColumn.setNullable(false);
            table.addColumn(segmentColumn);
            table.setPrimaryKey(new PrimaryKey(table));
            table.getPrimaryKey().addColumn(segmentColumn);
            final Column valueColumn = new ExportableColumn(database, table, this.valueColumnName, basicTypeRegistry.resolve(StandardBasicTypes.LONG));
            table.addColumn(valueColumn);
        }
        this.physicalTableName = table.getQualifiedTableName();
        table.addInitCommand(this::generateInsertInitCommand);
    }
    
    @Override
    public void initialize(final SqlStringGenerationContext context) {
        final String formattedPhysicalTableName = context.format(this.physicalTableName);
        this.selectQuery = this.buildSelectQuery(formattedPhysicalTableName, context);
        this.updateQuery = this.buildUpdateQuery(formattedPhysicalTableName, context);
        this.insertQuery = this.buildInsertQuery(formattedPhysicalTableName, context);
    }
    
    static {
        LOG = Logger.getMessageLogger(CoreMessageLogger.class, TableGenerator.class.getName());
    }
}
