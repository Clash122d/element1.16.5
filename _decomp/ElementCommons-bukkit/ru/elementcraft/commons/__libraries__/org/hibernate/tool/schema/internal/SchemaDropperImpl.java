// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.SqlExceptionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.SqlStatementLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.spi.JdbcConnectionAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.CommandAcceptanceException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.ScriptSourceInput;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.SourceType;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.ExceptionHandler;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.exec.GenerationTargetToDatabase;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.TransactionCoordinatorBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.config.spi.ConfigurationService;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.DelayedDropAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SchemaManagementException;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.ForeignKey;
import java.util.ArrayList;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.UserDefinedType;
import java.util.List;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Exportable;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.ContributableDatabaseObject;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Sequence;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.AuxiliaryDatabaseObject;
import java.util.Iterator;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Namespace;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.SqlStringGenerationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.internal.Formatter;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SqlScriptCommandExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.internal.FormatStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.exec.GenerationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.exec.JdbcContext;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.TargetDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SourceDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.ContributableMatcher;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.ExecutionOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SchemaManagementTool;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SchemaFilter;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SchemaDropper;

public class SchemaDropperImpl implements SchemaDropper
{
    private static final Logger log;
    private final HibernateSchemaManagementTool tool;
    private final SchemaFilter schemaFilter;
    
    public SchemaDropperImpl(final HibernateSchemaManagementTool tool) {
        this(tool, DefaultSchemaFilter.INSTANCE);
    }
    
    public SchemaDropperImpl(final HibernateSchemaManagementTool tool, final SchemaFilter schemaFilter) {
        this.tool = tool;
        this.schemaFilter = schemaFilter;
    }
    
    public SchemaDropperImpl(final ServiceRegistry serviceRegistry) {
        this(serviceRegistry, DefaultSchemaFilter.INSTANCE);
    }
    
    public SchemaDropperImpl(final ServiceRegistry serviceRegistry, final SchemaFilter schemaFilter) {
        SchemaManagementTool smt = serviceRegistry.getService(SchemaManagementTool.class);
        if (!(smt instanceof HibernateSchemaManagementTool)) {
            smt = new HibernateSchemaManagementTool();
            ((HibernateSchemaManagementTool)smt).injectServices((ServiceRegistryImplementor)serviceRegistry);
        }
        this.tool = (HibernateSchemaManagementTool)smt;
        this.schemaFilter = schemaFilter;
    }
    
    @Override
    public void doDrop(final Metadata metadata, final ExecutionOptions options, final ContributableMatcher inclusionFilter, final SourceDescriptor sourceDescriptor, final TargetDescriptor targetDescriptor) {
        if (!targetDescriptor.getTargetTypes().isEmpty()) {
            final Map<String, Object> configuration = options.getConfigurationValues();
            final JdbcContext jdbcContext = this.tool.resolveJdbcContext(configuration);
            this.doDrop(metadata, options, inclusionFilter, jdbcContext.getDialect(), sourceDescriptor, this.tool.buildGenerationTargets(targetDescriptor, jdbcContext, configuration, true));
        }
    }
    
    @Internal
    public void doDrop(final Metadata metadata, final ExecutionOptions options, final Dialect dialect, final SourceDescriptor sourceDescriptor, final GenerationTarget... targets) {
        this.doDrop(metadata, options, contributed -> true, dialect, sourceDescriptor, targets);
    }
    
    @Internal
    public void doDrop(final Metadata metadata, final ExecutionOptions options, final ContributableMatcher inclusionFilter, final Dialect dialect, final SourceDescriptor sourceDescriptor, final GenerationTarget... targets) {
        for (final GenerationTarget target : targets) {
            target.prepare();
        }
        try {
            this.performDrop(metadata, options, inclusionFilter, dialect, sourceDescriptor, targets);
        }
        finally {
            for (final GenerationTarget target2 : targets) {
                try {
                    target2.release();
                }
                catch (final Exception e) {
                    SchemaDropperImpl.log.debugf("Problem releasing GenerationTarget [%s] : %s", target2, e.getMessage());
                }
            }
        }
    }
    
    private void performDrop(final Metadata metadata, final ExecutionOptions options, final ContributableMatcher inclusionFilter, final Dialect dialect, final SourceDescriptor sourceDescriptor, final GenerationTarget... targets) {
        final SqlScriptCommandExtractor commandExtractor = this.getCommandExtractor();
        final boolean format = Helper.interpretFormattingEnabled(options.getConfigurationValues());
        final Formatter formatter = format ? FormatStyle.DDL.getFormatter() : FormatStyle.NONE.getFormatter();
        switch (sourceDescriptor.getSourceType()) {
            case SCRIPT: {
                Helper.applyScript(options, commandExtractor, dialect, sourceDescriptor.getScriptSourceInput(), formatter, targets);
                break;
            }
            case METADATA: {
                this.dropFromMetadata(metadata, options, inclusionFilter, dialect, formatter, targets);
                break;
            }
            case METADATA_THEN_SCRIPT: {
                this.dropFromMetadata(metadata, options, inclusionFilter, dialect, formatter, targets);
                Helper.applyScript(options, commandExtractor, dialect, sourceDescriptor.getScriptSourceInput(), formatter, targets);
                break;
            }
            case SCRIPT_THEN_METADATA: {
                Helper.applyScript(options, commandExtractor, dialect, sourceDescriptor.getScriptSourceInput(), formatter, targets);
                this.dropFromMetadata(metadata, options, inclusionFilter, dialect, formatter, targets);
                break;
            }
        }
    }
    
    private SqlScriptCommandExtractor getCommandExtractor() {
        return this.tool.getServiceRegistry().getService(SqlScriptCommandExtractor.class);
    }
    
    private void dropFromMetadata(final Metadata metadata, final ExecutionOptions options, final ContributableMatcher inclusionFilter, final Dialect dialect, final Formatter formatter, final GenerationTarget... targets) {
        Helper.applySqlString(dialect.getBeforeDropStatement(), formatter, options, targets);
        final SqlStringGenerationContext context = Helper.createSqlStringGenerationContext(options, metadata);
        dropAuxiliaryObjectsBeforeTables(metadata, options, dialect, formatter, context, targets);
        this.dropConstraintsTablesSequences(metadata, options, inclusionFilter, dialect, formatter, context, targets);
        dropAuxiliaryObjectsAfterTables(metadata, options, dialect, formatter, context, targets);
        dropUserDefinedTypes(metadata, options, this.schemaFilter, dialect, formatter, context, targets);
        dropSchemasAndCatalogs(metadata, options, this.schemaFilter, dialect, formatter, context, targets);
    }
    
    private void dropConstraintsTablesSequences(final Metadata metadata, final ExecutionOptions options, final ContributableMatcher inclusionFilter, final Dialect dialect, final Formatter formatter, final SqlStringGenerationContext context, final GenerationTarget[] targets) {
        final Set<String> exportIdentifiers = (Set<String>)CollectionHelper.setOfSize(50);
        for (final Namespace namespace : metadata.getDatabase().getNamespaces()) {
            if (this.schemaFilter.includeNamespace(namespace)) {
                this.applyConstraintDropping(namespace, metadata, formatter, options, context, inclusionFilter, targets);
                dropTables(metadata, options, this.schemaFilter, inclusionFilter, dialect, formatter, exportIdentifiers, context, namespace, targets);
                dropSequences(metadata, options, this.schemaFilter, inclusionFilter, dialect, formatter, exportIdentifiers, context, namespace, targets);
            }
        }
    }
    
    private static void dropAuxiliaryObjectsBeforeTables(final Metadata metadata, final ExecutionOptions options, final Dialect dialect, final Formatter formatter, final SqlStringGenerationContext context, final GenerationTarget[] targets) {
        for (final AuxiliaryDatabaseObject auxiliaryDatabaseObject : reverse(metadata.getDatabase().getAuxiliaryDatabaseObjects())) {
            if (!auxiliaryDatabaseObject.beforeTablesOnCreation() && auxiliaryDatabaseObject.appliesToDialect(dialect)) {
                Helper.applySqlStrings(dialect.getAuxiliaryDatabaseObjectExporter().getSqlDropStrings(auxiliaryDatabaseObject, metadata, context), formatter, options, targets);
            }
        }
    }
    
    private static void dropAuxiliaryObjectsAfterTables(final Metadata metadata, final ExecutionOptions options, final Dialect dialect, final Formatter formatter, final SqlStringGenerationContext context, final GenerationTarget[] targets) {
        for (final AuxiliaryDatabaseObject auxiliaryDatabaseObject : reverse(metadata.getDatabase().getAuxiliaryDatabaseObjects())) {
            if (auxiliaryDatabaseObject.beforeTablesOnCreation() && auxiliaryDatabaseObject.appliesToDialect(dialect)) {
                Helper.applySqlStrings(auxiliaryDatabaseObject.sqlDropStrings(context), formatter, options, targets);
            }
        }
    }
    
    private static void dropSequences(final Metadata metadata, final ExecutionOptions options, final SchemaFilter schemaFilter, final ContributableMatcher inclusionFilter, final Dialect dialect, final Formatter formatter, final Set<String> exportIdentifiers, final SqlStringGenerationContext context, final Namespace namespace, final GenerationTarget[] targets) {
        for (final Sequence sequence : namespace.getSequences()) {
            if (schemaFilter.includeSequence(sequence) && inclusionFilter.matches(sequence)) {
                checkExportIdentifier(sequence, exportIdentifiers);
                Helper.applySqlStrings(dialect.getSequenceExporter().getSqlDropStrings(sequence, metadata, context), formatter, options, targets);
            }
        }
    }
    
    private static void dropTables(final Metadata metadata, final ExecutionOptions options, final SchemaFilter schemaFilter, final ContributableMatcher inclusionFilter, final Dialect dialect, final Formatter formatter, final Set<String> exportIdentifiers, final SqlStringGenerationContext context, final Namespace namespace, final GenerationTarget[] targets) {
        for (final Table table : namespace.getTables()) {
            if (table.isPhysicalTable() && table.isView() && schemaFilter.includeTable(table) && inclusionFilter.matches(table)) {
                checkExportIdentifier(table, exportIdentifiers);
                Helper.applySqlStrings(dialect.getTableExporter().getSqlDropStrings(table, metadata, context), formatter, options, targets);
            }
        }
        for (final Table table : namespace.getTables()) {
            if (table.isPhysicalTable() && !table.isView() && schemaFilter.includeTable(table) && inclusionFilter.matches(table)) {
                checkExportIdentifier(table, exportIdentifiers);
                Helper.applySqlStrings(dialect.getTableExporter().getSqlDropStrings(table, metadata, context), formatter, options, targets);
            }
        }
    }
    
    static void dropUserDefinedTypes(final Metadata metadata, final ExecutionOptions options, final SchemaFilter schemaFilter, final Dialect dialect, final Formatter formatter, final SqlStringGenerationContext context, final GenerationTarget[] targets) {
        for (final Namespace namespace : metadata.getDatabase().getNamespaces()) {
            if (schemaFilter.includeNamespace(namespace)) {
                final List<UserDefinedType> dependencyOrderedUserDefinedTypes = namespace.getDependencyOrderedUserDefinedTypes();
                Collections.reverse(dependencyOrderedUserDefinedTypes);
                for (final UserDefinedType userDefinedType : dependencyOrderedUserDefinedTypes) {
                    Helper.applySqlStrings(dialect.getUserDefinedTypeExporter().getSqlDropStrings(userDefinedType, metadata, context), formatter, options, targets);
                }
            }
        }
    }
    
    private static void dropSchemasAndCatalogs(final Metadata metadata, final ExecutionOptions options, final SchemaFilter schemaFilter, final Dialect dialect, final Formatter formatter, final SqlStringGenerationContext context, final GenerationTarget[] targets) {
        final boolean tryToDropCatalogs = options.shouldManageNamespaces() && dialect.canCreateCatalog();
        final boolean tryToDropSchemas = options.shouldManageNamespaces() && dialect.canCreateSchema();
        if (tryToDropCatalogs || tryToDropSchemas) {
            final Set<Identifier> exportedCatalogs = new HashSet<Identifier>();
            for (final Namespace namespace : metadata.getDatabase().getNamespaces()) {
                if (schemaFilter.includeNamespace(namespace)) {
                    final Namespace.Name logicalName = namespace.getName();
                    final Namespace.Name physicalName = namespace.getPhysicalName();
                    if (tryToDropSchemas) {
                        final Identifier schemaPhysicalName = context.schemaWithDefault(physicalName.getSchema());
                        if (schemaPhysicalName != null) {
                            final String schemaName = schemaPhysicalName.render(dialect);
                            Helper.applySqlStrings(dialect.getDropSchemaCommand(schemaName), formatter, options, targets);
                        }
                    }
                    if (!tryToDropCatalogs) {
                        continue;
                    }
                    final Identifier catalogLogicalName = logicalName.getCatalog();
                    final Identifier catalogPhysicalName = context.catalogWithDefault(physicalName.getCatalog());
                    if (catalogPhysicalName == null || exportedCatalogs.contains(catalogLogicalName)) {
                        continue;
                    }
                    final String catalogName = catalogPhysicalName.render(dialect);
                    Helper.applySqlStrings(dialect.getDropCatalogCommand(catalogName), formatter, options, targets);
                    exportedCatalogs.add(catalogLogicalName);
                }
            }
        }
    }
    
    private static Collection<AuxiliaryDatabaseObject> reverse(final Collection<AuxiliaryDatabaseObject> auxiliaryDatabaseObjects) {
        final List<AuxiliaryDatabaseObject> list = new ArrayList<AuxiliaryDatabaseObject>(auxiliaryDatabaseObjects);
        Collections.reverse(list);
        return list;
    }
    
    private void applyConstraintDropping(final Namespace namespace, final Metadata metadata, final Formatter formatter, final ExecutionOptions options, final SqlStringGenerationContext context, final ContributableMatcher inclusionFilter, final GenerationTarget... targets) {
        final Dialect dialect = metadata.getDatabase().getJdbcEnvironment().getDialect();
        if (dialect.dropConstraints()) {
            for (final Table table : namespace.getTables()) {
                if (table.isPhysicalTable() && this.schemaFilter.includeTable(table) && inclusionFilter.matches(table)) {
                    for (final ForeignKey foreignKey : table.getForeignKeys().values()) {
                        Helper.applySqlStrings(dialect.getForeignKeyExporter().getSqlDropStrings(foreignKey, metadata, context), formatter, options, targets);
                    }
                }
            }
        }
    }
    
    private static void checkExportIdentifier(final Exportable exportable, final Set<String> exportIdentifiers) {
        final String exportIdentifier = exportable.getExportIdentifier();
        if (exportIdentifiers.contains(exportIdentifier)) {
            throw new SchemaManagementException("SQL strings added more than once for: " + exportIdentifier);
        }
        exportIdentifiers.add(exportIdentifier);
    }
    
    @Override
    public DelayedDropAction buildDelayedAction(final Metadata metadata, final ExecutionOptions options, final ContributableMatcher inclusionFilter, final SourceDescriptor sourceDescriptor) {
        final JournalingGenerationTarget target = new JournalingGenerationTarget();
        final Dialect dialect = this.tool.getServiceRegistry().requireService(JdbcEnvironment.class).getDialect();
        this.doDrop(metadata, options, inclusionFilter, dialect, sourceDescriptor, target);
        return new DelayedDropActionImpl(target.commands, this.tool.getCustomDatabaseGenerationTarget());
    }
    
    public void doDrop(final Metadata metadata, final boolean manageNamespaces, final GenerationTarget... targets) {
        final ServiceRegistry serviceRegistry = ((MetadataImplementor)metadata).getMetadataBuildingOptions().getServiceRegistry();
        this.doDrop(metadata, serviceRegistry, serviceRegistry.requireService(ConfigurationService.class).getSettings(), manageNamespaces, targets);
    }
    
    public void doDrop(final Metadata metadata, final ServiceRegistry serviceRegistry, final Map<String, Object> settings, final boolean manageNamespaces, GenerationTarget... targets) {
        if (targets == null || targets.length == 0) {
            final JdbcContext jdbcContext = this.tool.resolveJdbcContext(settings);
            targets = new GenerationTarget[] { new GenerationTargetToDatabase(serviceRegistry.requireService(TransactionCoordinatorBuilder.class).buildDdlTransactionIsolator(jdbcContext), true) };
        }
        this.doDrop(metadata, new ExecutionOptions() {
            @Override
            public boolean shouldManageNamespaces() {
                return manageNamespaces;
            }
            
            @Override
            public Map<String, Object> getConfigurationValues() {
                return settings;
            }
            
            @Override
            public ExceptionHandler getExceptionHandler() {
                return ExceptionHandlerLoggedImpl.INSTANCE;
            }
        }, contributed -> true, serviceRegistry.requireService(JdbcEnvironment.class).getDialect(), new SourceDescriptor() {
            @Override
            public SourceType getSourceType() {
                return SourceType.METADATA;
            }
            
            @Override
            public ScriptSourceInput getScriptSourceInput() {
                return null;
            }
        }, targets);
    }
    
    static {
        log = Logger.getLogger(SchemaDropperImpl.class);
    }
    
    private static class JournalingGenerationTarget implements GenerationTarget
    {
        private final ArrayList<String> commands;
        
        private JournalingGenerationTarget() {
            this.commands = new ArrayList<String>();
        }
        
        @Override
        public void prepare() {
        }
        
        @Override
        public void accept(final String command) {
            this.commands.add(command);
        }
        
        @Override
        public void release() {
        }
    }
    
    private static class DelayedDropActionImpl implements DelayedDropAction, Serializable
    {
        private static final CoreMessageLogger log;
        private final ArrayList<String> commands;
        private GenerationTarget target;
        
        public DelayedDropActionImpl(final ArrayList<String> commands, final GenerationTarget target) {
            this.commands = commands;
            this.target = target;
        }
        
        @Override
        public void perform(final ServiceRegistry serviceRegistry) {
            DelayedDropActionImpl.log.startingDelayedSchemaDrop();
            final JdbcContext jdbcContext = new JdbcContextDelayedDropImpl(serviceRegistry);
            if (this.target == null) {
                this.target = new GenerationTargetToDatabase(serviceRegistry.requireService(TransactionCoordinatorBuilder.class).buildDdlTransactionIsolator(jdbcContext), true);
            }
            this.target.prepare();
            try {
                for (final String command : this.commands) {
                    try {
                        this.target.accept(command);
                    }
                    catch (final CommandAcceptanceException e) {
                        DelayedDropActionImpl.log.unsuccessfulSchemaManagementCommand(command);
                        DelayedDropActionImpl.log.debugf(e, "Error performing delayed DROP command [%s]", command);
                    }
                }
            }
            finally {
                this.target.release();
            }
        }
        
        static {
            log = CoreLogging.messageLogger(DelayedDropActionImpl.class);
        }
        
        private static class JdbcContextDelayedDropImpl implements JdbcContext
        {
            private final ServiceRegistry serviceRegistry;
            private final JdbcServices jdbcServices;
            private final JdbcConnectionAccess jdbcConnectionAccess;
            
            public JdbcContextDelayedDropImpl(final ServiceRegistry serviceRegistry) {
                this.serviceRegistry = serviceRegistry;
                this.jdbcServices = serviceRegistry.requireService(JdbcServices.class);
                this.jdbcConnectionAccess = this.jdbcServices.getBootstrapJdbcConnectionAccess();
                if (this.jdbcConnectionAccess == null) {
                    throw new SchemaManagementException("Could not build JDBC Connection context to drop schema on SessionFactory close");
                }
            }
            
            @Override
            public JdbcConnectionAccess getJdbcConnectionAccess() {
                return this.jdbcConnectionAccess;
            }
            
            @Override
            public Dialect getDialect() {
                return this.jdbcServices.getJdbcEnvironment().getDialect();
            }
            
            @Override
            public SqlStatementLogger getSqlStatementLogger() {
                return this.jdbcServices.getSqlStatementLogger();
            }
            
            @Override
            public SqlExceptionHelper getSqlExceptionHelper() {
                return this.jdbcServices.getSqlExceptionHelper();
            }
            
            @Override
            public ServiceRegistry getServiceRegistry() {
                return this.serviceRegistry;
            }
        }
    }
}
