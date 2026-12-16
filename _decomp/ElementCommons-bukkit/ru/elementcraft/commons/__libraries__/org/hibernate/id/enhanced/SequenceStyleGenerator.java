// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id.enhanced;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedSequenceName;
import java.util.function.Predicate;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.SequenceInformation;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.NullnessHelper;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.IncubationLogger;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.selector.spi.StrategySelector;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedNameParser;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.SqlStringGenerationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Database;
import java.util.Iterator;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.Action;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SchemaManagementToolCoordinator;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.SequenceMismatchStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.config.spi.ConfigurationService;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedName;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.config.ConfigurationHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import java.util.Properties;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.GeneratorCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.PhysicalNamingStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.BulkInsertionCapableIdentifierGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.PersistentIdentifierGenerator;

public class SequenceStyleGenerator implements PersistentIdentifierGenerator, BulkInsertionCapableIdentifierGenerator
{
    private static final CoreMessageLogger LOG;
    public static final String SEQUENCE_PARAM = "sequence_name";
    public static final String ALT_SEQUENCE_PARAM = "sequence";
    public static final String CONFIG_SEQUENCE_PER_ENTITY_SUFFIX = "sequence_per_entity_suffix";
    public static final String DEF_SEQUENCE_SUFFIX = "_SEQ";
    public static final String FORCE_TBL_PARAM = "force_table_use";
    public static final String VALUE_COLUMN_PARAM = "value_column";
    public static final String DEF_VALUE_COLUMN = "next_val";
    private DatabaseStructure databaseStructure;
    private Optimizer optimizer;
    private Type identifierType;
    private PhysicalNamingStrategy physicalNamingStrategy;
    
    public DatabaseStructure getDatabaseStructure() {
        return this.databaseStructure;
    }
    
    @Override
    public Optimizer getOptimizer() {
        return this.optimizer;
    }
    
    public Type getIdentifierType() {
        return this.identifierType;
    }
    
    @Override
    public void create(final GeneratorCreationContext creationContext) throws MappingException {
        this.physicalNamingStrategy = creationContext.getDatabase().getPhysicalNamingStrategy();
    }
    
    @Override
    public void configure(final Type type, final Properties parameters, final ServiceRegistry serviceRegistry) throws MappingException {
        final JdbcEnvironment jdbcEnvironment = serviceRegistry.requireService(JdbcEnvironment.class);
        final Dialect dialect = jdbcEnvironment.getDialect();
        this.identifierType = type;
        final QualifiedName sequenceName = this.determineSequenceName(parameters, dialect, jdbcEnvironment, serviceRegistry);
        final int initialValue = this.determineInitialValue(parameters);
        int incrementSize = this.determineIncrementSize(parameters);
        final OptimizerDescriptor optimizationStrategy = this.determineOptimizationStrategy(parameters, incrementSize);
        boolean forceTableUse = ConfigurationHelper.getBoolean("force_table_use", parameters);
        final boolean physicalSequence = this.isPhysicalSequence(jdbcEnvironment, forceTableUse);
        incrementSize = this.adjustIncrementSize(jdbcEnvironment, sequenceName, incrementSize, physicalSequence, optimizationStrategy, serviceRegistry, this.determineContributor(parameters));
        if (physicalSequence && optimizationStrategy.isPooled() && !dialect.getSequenceSupport().supportsPooledSequences()) {
            forceTableUse = true;
            SequenceStyleGenerator.LOG.forcingTableUse();
        }
        this.databaseStructure = this.buildDatabaseStructure(type, parameters, jdbcEnvironment, forceTableUse, sequenceName, initialValue, incrementSize);
        this.optimizer = OptimizerFactory.buildOptimizer(optimizationStrategy, this.identifierType.getReturnedClass(), incrementSize, ConfigurationHelper.getInt("initial_value", parameters, -1));
        this.databaseStructure.configure(this.optimizer);
        this.physicalNamingStrategy = null;
    }
    
    private int adjustIncrementSize(final JdbcEnvironment jdbcEnvironment, final QualifiedName sequenceName, int incrementSize, final boolean physicalSequence, final OptimizerDescriptor optimizationStrategy, final ServiceRegistry serviceRegistry, final String contributor) {
        final ConfigurationService configurationService = serviceRegistry.requireService(ConfigurationService.class);
        final SequenceMismatchStrategy sequenceMismatchStrategy = configurationService.getSetting("hibernate.id.sequence.increment_size_mismatch_strategy", SequenceMismatchStrategy::interpret, SequenceMismatchStrategy.EXCEPTION);
        if (sequenceMismatchStrategy != SequenceMismatchStrategy.NONE && optimizationStrategy.isPooled() && physicalSequence) {
            final String databaseSequenceName = (this.physicalNamingStrategy != null) ? this.physicalNamingStrategy.toPhysicalSequenceName(sequenceName.getObjectName(), jdbcEnvironment).getText() : sequenceName.getObjectName().getText();
            final Number databaseIncrementValue = this.isSchemaToBeRecreated(contributor, configurationService) ? null : this.getSequenceIncrementValue(jdbcEnvironment, databaseSequenceName);
            if (databaseIncrementValue != null && databaseIncrementValue.intValue() != incrementSize) {
                final int dbIncrementValue = databaseIncrementValue.intValue();
                switch (sequenceMismatchStrategy) {
                    case EXCEPTION: {
                        throw new MappingException(String.format("The increment size of the [%s] sequence is set to [%d] in the entity mapping while the associated database sequence increment size is [%d].", databaseSequenceName, incrementSize, dbIncrementValue));
                    }
                    case FIX: {
                        incrementSize = dbIncrementValue;
                    }
                    case LOG: {
                        SequenceStyleGenerator.LOG.sequenceIncrementSizeMismatch(databaseSequenceName, incrementSize, dbIncrementValue);
                        break;
                    }
                }
            }
        }
        return this.determineAdjustedIncrementSize(optimizationStrategy, incrementSize);
    }
    
    private boolean isSchemaToBeRecreated(final String contributor, final ConfigurationService configurationService) {
        final Set<SchemaManagementToolCoordinator.ActionGrouping> actions = SchemaManagementToolCoordinator.ActionGrouping.interpret(Collections.singleton(contributor), configurationService.getSettings());
        final Iterator<SchemaManagementToolCoordinator.ActionGrouping> it = actions.iterator();
        final Action dbAction = it.hasNext() ? it.next().getDatabaseAction() : null;
        return dbAction == Action.CREATE || dbAction == Action.CREATE_DROP;
    }
    
    @Override
    public void registerExportables(final Database database) {
        this.databaseStructure.registerExportables(database);
    }
    
    @Override
    public void initialize(final SqlStringGenerationContext context) {
        this.databaseStructure.initialize(context);
    }
    
    protected QualifiedName determineSequenceName(final Properties params, final Dialect dialect, final JdbcEnvironment jdbcEnv, final ServiceRegistry serviceRegistry) {
        final Identifier catalog = jdbcEnv.getIdentifierHelper().toIdentifier(ConfigurationHelper.getString("catalog", params));
        final Identifier schema = jdbcEnv.getIdentifierHelper().toIdentifier(ConfigurationHelper.getString("schema", params));
        final String sequenceName = ConfigurationHelper.getString("sequence_name", params, () -> ConfigurationHelper.getString("sequence", params));
        if (!StringHelper.isNotEmpty(sequenceName)) {
            return this.determineImplicitName(catalog, schema, params, serviceRegistry);
        }
        if (sequenceName.contains(".")) {
            return QualifiedNameParser.INSTANCE.parse(sequenceName);
        }
        return new QualifiedNameParser.NameParts(catalog, schema, jdbcEnv.getIdentifierHelper().toIdentifier(sequenceName));
    }
    
    private QualifiedName determineImplicitName(final Identifier catalog, final Identifier schema, final Properties params, final ServiceRegistry serviceRegistry) {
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
        return namingStrategy.determineSequenceName(catalog, schema, params, serviceRegistry);
    }
    
    protected Identifier determineValueColumnName(final Properties params, final JdbcEnvironment jdbcEnvironment) {
        final String name = ConfigurationHelper.getString("value_column", params, "next_val");
        return jdbcEnvironment.getIdentifierHelper().toIdentifier(name);
    }
    
    protected int determineInitialValue(final Properties params) {
        return ConfigurationHelper.getInt("initial_value", params, 1);
    }
    
    protected int determineIncrementSize(final Properties params) {
        return ConfigurationHelper.getInt("increment_size", params, 50);
    }
    
    protected OptimizerDescriptor determineOptimizationStrategy(final Properties params, final int incrementSize) {
        return StandardOptimizerDescriptor.fromExternalName(ConfigurationHelper.getString("optimizer", params, OptimizerFactory.determineImplicitOptimizerName(incrementSize, params)));
    }
    
    protected int determineAdjustedIncrementSize(final OptimizerDescriptor optimizationStrategy, final int incrementSize) {
        if (optimizationStrategy != StandardOptimizerDescriptor.NONE) {
            return incrementSize;
        }
        if (incrementSize < -1) {
            SequenceStyleGenerator.LOG.honoringOptimizerSetting(StandardOptimizerDescriptor.NONE.getExternalName(), "increment_size", incrementSize, "negative", -1);
            return -1;
        }
        if (incrementSize > 1) {
            SequenceStyleGenerator.LOG.honoringOptimizerSetting(StandardOptimizerDescriptor.NONE.getExternalName(), "increment_size", incrementSize, "positive", 1);
            return 1;
        }
        return incrementSize;
    }
    
    protected DatabaseStructure buildDatabaseStructure(final Type type, final Properties params, final JdbcEnvironment jdbcEnvironment, final boolean forceTableUse, final QualifiedName sequenceName, final int initialValue, final int incrementSize) {
        if (this.isPhysicalSequence(jdbcEnvironment, forceTableUse)) {
            return this.buildSequenceStructure(type, params, jdbcEnvironment, sequenceName, initialValue, incrementSize);
        }
        return this.buildTableStructure(type, params, jdbcEnvironment, sequenceName, initialValue, incrementSize);
    }
    
    protected boolean isPhysicalSequence(final JdbcEnvironment jdbcEnvironment, final boolean forceTableUse) {
        return jdbcEnvironment.getDialect().getSequenceSupport().supportsSequences() && !forceTableUse;
    }
    
    protected DatabaseStructure buildSequenceStructure(final Type type, final Properties params, final JdbcEnvironment jdbcEnvironment, final QualifiedName sequenceName, final int initialValue, final int incrementSize) {
        return new SequenceStructure(jdbcEnvironment, this.determineContributor(params), sequenceName, initialValue, incrementSize, type.getReturnedClass());
    }
    
    protected DatabaseStructure buildTableStructure(final Type type, final Properties params, final JdbcEnvironment jdbcEnvironment, final QualifiedName sequenceName, final int initialValue, final int incrementSize) {
        final Identifier valueColumnName = this.determineValueColumnName(params, jdbcEnvironment);
        final String contributor = this.determineContributor(params);
        return new TableStructure(jdbcEnvironment, contributor, sequenceName, valueColumnName, initialValue, incrementSize, type.getReturnedClass());
    }
    
    private String determineContributor(final Properties params) {
        final String contributor = params.getProperty("CONTRIBUTOR");
        return (contributor == null) ? "orm" : contributor;
    }
    
    @Override
    public Object generate(final SharedSessionContractImplementor session, final Object object) throws HibernateException {
        return this.optimizer.generate(this.databaseStructure.buildCallback(session));
    }
    
    @Override
    public boolean supportsBulkInsertionIdentifierGeneration() {
        return this.getDatabaseStructure().isPhysicalSequence();
    }
    
    @Override
    public String determineBulkInsertionIdentifierGenerationSelectFragment(final SqlStringGenerationContext context) {
        return context.getDialect().getSequenceSupport().getSelectSequenceNextValString(context.format(this.getDatabaseStructure().getPhysicalName()));
    }
    
    private Number getSequenceIncrementValue(final JdbcEnvironment jdbcEnvironment, final String sequenceName) {
        return jdbcEnvironment.getExtractedDatabaseMetaData().getSequenceInformationList().stream().filter(sequenceInformation -> {
            final QualifiedSequenceName name = sequenceInformation.getSequenceName();
            final Identifier catalog = name.getCatalogName();
            final Identifier schema = name.getSchemaName();
            return sequenceName.equalsIgnoreCase(name.getSequenceName().getText()) && (catalog == null || catalog.equals(jdbcEnvironment.getCurrentCatalog())) && (schema == null || schema.equals(jdbcEnvironment.getCurrentSchema()));
        }).map((Function<? super Object, ? extends Number>)SequenceInformation::getIncrementValue).filter(Objects::nonNull).findFirst().orElse(null);
    }
    
    static {
        LOG = Logger.getMessageLogger(CoreMessageLogger.class, SequenceStyleGenerator.class.getName());
    }
}
