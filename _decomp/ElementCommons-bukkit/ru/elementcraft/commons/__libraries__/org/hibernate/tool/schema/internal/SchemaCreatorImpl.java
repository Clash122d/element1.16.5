// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal;

import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.SourceType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.config.spi.ConfigurationService;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.ExceptionHandler;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataImplementor;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.exec.ScriptSourceInputFromUrl;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.exec.ScriptSourceInputNonExistentImpl;
import java.net.URL;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.config.ConfigurationHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SchemaManagementException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.UserDefinedType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Sequence;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.UniqueKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Index;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.ForeignKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.ContributableDatabaseObject;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Namespace;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Exportable;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.AuxiliaryDatabaseObject;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.InitCommand;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.SqlStringGenerationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.ScriptSourceInput;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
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
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SchemaCreator;

public class SchemaCreatorImpl implements SchemaCreator
{
    private static final CoreMessageLogger log;
    public static final String DEFAULT_IMPORT_FILE = "/import.sql";
    private final HibernateSchemaManagementTool tool;
    private final SchemaFilter schemaFilter;
    
    public SchemaCreatorImpl(final HibernateSchemaManagementTool tool) {
        this(tool, DefaultSchemaFilter.INSTANCE);
    }
    
    public SchemaCreatorImpl(final HibernateSchemaManagementTool tool, final SchemaFilter schemaFilter) {
        this.tool = tool;
        this.schemaFilter = schemaFilter;
    }
    
    public SchemaCreatorImpl(final ServiceRegistry serviceRegistry) {
        this(serviceRegistry, DefaultSchemaFilter.INSTANCE);
    }
    
    public SchemaCreatorImpl(final ServiceRegistry serviceRegistry, final SchemaFilter schemaFilter) {
        SchemaManagementTool smt = serviceRegistry.getService(SchemaManagementTool.class);
        if (!(smt instanceof HibernateSchemaManagementTool)) {
            smt = new HibernateSchemaManagementTool();
            ((HibernateSchemaManagementTool)smt).injectServices((ServiceRegistryImplementor)serviceRegistry);
        }
        this.tool = (HibernateSchemaManagementTool)smt;
        this.schemaFilter = schemaFilter;
    }
    
    @Override
    public void doCreation(final Metadata metadata, final ExecutionOptions options, final ContributableMatcher contributableInclusionFilter, final SourceDescriptor sourceDescriptor, final TargetDescriptor targetDescriptor) {
        if (!targetDescriptor.getTargetTypes().isEmpty()) {
            final Map<String, Object> configuration = options.getConfigurationValues();
            final JdbcContext jdbcContext = this.tool.resolveJdbcContext(configuration);
            this.doCreation(metadata, jdbcContext.getDialect(), options, contributableInclusionFilter, sourceDescriptor, this.tool.buildGenerationTargets(targetDescriptor, jdbcContext, configuration, true));
        }
    }
    
    @Internal
    public void doCreation(final Metadata metadata, final Dialect dialect, final ExecutionOptions options, final ContributableMatcher contributableInclusionFilter, final SourceDescriptor sourceDescriptor, final GenerationTarget... targets) {
        for (final GenerationTarget target : targets) {
            target.prepare();
        }
        try {
            this.performCreation(metadata, dialect, options, contributableInclusionFilter, sourceDescriptor, targets);
        }
        finally {
            for (final GenerationTarget target2 : targets) {
                try {
                    target2.release();
                }
                catch (final Exception e) {
                    SchemaCreatorImpl.log.debugf("Problem releasing GenerationTarget [%s] : %s", target2, e.getMessage());
                }
            }
        }
    }
    
    private void performCreation(final Metadata metadata, final Dialect dialect, final ExecutionOptions options, final ContributableMatcher contributableInclusionFilter, final SourceDescriptor sourceDescriptor, final GenerationTarget... targets) {
        final SqlScriptCommandExtractor commandExtractor = this.getCommandExtractor();
        final boolean format = Helper.interpretFormattingEnabled(options.getConfigurationValues());
        final Formatter formatter = format ? FormatStyle.DDL.getFormatter() : FormatStyle.NONE.getFormatter();
        switch (sourceDescriptor.getSourceType()) {
            case SCRIPT: {
                this.createFromScript(sourceDescriptor.getScriptSourceInput(), commandExtractor, formatter, dialect, options, targets);
                break;
            }
            case METADATA: {
                this.createFromMetadata(metadata, options, contributableInclusionFilter, dialect, formatter, targets);
                break;
            }
            case METADATA_THEN_SCRIPT: {
                this.createFromMetadata(metadata, options, contributableInclusionFilter, dialect, formatter, targets);
                this.createFromScript(sourceDescriptor.getScriptSourceInput(), commandExtractor, formatter, dialect, options, targets);
                break;
            }
            case SCRIPT_THEN_METADATA: {
                this.createFromScript(sourceDescriptor.getScriptSourceInput(), commandExtractor, formatter, dialect, options, targets);
                this.createFromMetadata(metadata, options, contributableInclusionFilter, dialect, formatter, targets);
                break;
            }
        }
        this.applyImportSources(options, commandExtractor, format, dialect, targets);
    }
    
    private SqlScriptCommandExtractor getCommandExtractor() {
        return this.tool.getServiceRegistry().getService(SqlScriptCommandExtractor.class);
    }
    
    private ClassLoaderService getClassLoaderService() {
        return this.tool.getServiceRegistry().getService(ClassLoaderService.class);
    }
    
    public void createFromScript(final ScriptSourceInput scriptSourceInput, final SqlScriptCommandExtractor commandExtractor, final Formatter formatter, final Dialect dialect, final ExecutionOptions options, final GenerationTarget... targets) {
        Helper.applyScript(options, commandExtractor, dialect, scriptSourceInput, formatter, targets);
    }
    
    @Internal
    public void createFromMetadata(final Metadata metadata, final ExecutionOptions options, final Dialect dialect, final Formatter formatter, final GenerationTarget... targets) {
        this.createFromMetadata(metadata, options, contributed -> true, dialect, formatter, targets);
    }
    
    @Internal
    public void createFromMetadata(final Metadata metadata, final ExecutionOptions options, final ContributableMatcher contributableInclusionMatcher, final Dialect dialect, final Formatter formatter, final GenerationTarget... targets) {
        final SqlStringGenerationContext context = Helper.createSqlStringGenerationContext(options, metadata);
        final Set<String> exportIdentifiers = (Set<String>)CollectionHelper.setOfSize(50);
        createSchemasAndCatalogs(metadata, options, this.schemaFilter, dialect, formatter, context, targets);
        createAuxiliaryObjectsBeforeTables(metadata, options, dialect, formatter, context, exportIdentifiers, targets);
        createUserDefinedTypes(metadata, options, this.schemaFilter, dialect, formatter, context, targets);
        createSequencesTablesConstraints(metadata, options, this.schemaFilter, contributableInclusionMatcher, dialect, formatter, context, exportIdentifiers, targets);
        createForeignKeys(metadata, options, this.schemaFilter, contributableInclusionMatcher, dialect, formatter, context, targets);
        createAuxiliaryObjectsAfterTables(metadata, options, dialect, formatter, context, exportIdentifiers, targets);
        executeInitCommands(metadata, options, formatter, targets);
    }
    
    private static void executeInitCommands(final Metadata metadata, final ExecutionOptions options, final Formatter formatter, final GenerationTarget[] targets) {
        for (final InitCommand initCommand : metadata.getDatabase().getInitCommands()) {
            Helper.applySqlStrings(initCommand.getInitCommands(), formatter, options, targets);
        }
    }
    
    private static void createAuxiliaryObjectsAfterTables(final Metadata metadata, final ExecutionOptions options, final Dialect dialect, final Formatter formatter, final SqlStringGenerationContext context, final Set<String> exportIdentifiers, final GenerationTarget[] targets) {
        for (final AuxiliaryDatabaseObject auxiliaryDatabaseObject : metadata.getDatabase().getAuxiliaryDatabaseObjects()) {
            if (auxiliaryDatabaseObject.appliesToDialect(dialect) && !auxiliaryDatabaseObject.beforeTablesOnCreation()) {
                checkExportIdentifier(auxiliaryDatabaseObject, exportIdentifiers);
                Helper.applySqlStrings(dialect.getAuxiliaryDatabaseObjectExporter().getSqlCreateStrings(auxiliaryDatabaseObject, metadata, context), formatter, options, targets);
            }
        }
    }
    
    private static void createForeignKeys(final Metadata metadata, final ExecutionOptions options, final SchemaFilter schemaFilter, final ContributableMatcher contributableInclusionMatcher, final Dialect dialect, final Formatter formatter, final SqlStringGenerationContext context, final GenerationTarget[] targets) {
        for (final Namespace namespace : metadata.getDatabase().getNamespaces()) {
            if (schemaFilter.includeNamespace(namespace)) {
                for (final Table table : namespace.getTables()) {
                    if (schemaFilter.includeTable(table) && contributableInclusionMatcher.matches(table)) {
                        for (final ForeignKey foreignKey : table.getForeignKeys().values()) {
                            Helper.applySqlStrings(dialect.getForeignKeyExporter().getSqlCreateStrings(foreignKey, metadata, context), formatter, options, targets);
                        }
                    }
                }
            }
        }
    }
    
    private static void createSequencesTablesConstraints(final Metadata metadata, final ExecutionOptions options, final SchemaFilter schemaFilter, final ContributableMatcher contributableInclusionMatcher, final Dialect dialect, final Formatter formatter, final SqlStringGenerationContext context, final Set<String> exportIdentifiers, final GenerationTarget[] targets) {
        for (final Namespace namespace : metadata.getDatabase().getNamespaces()) {
            if (schemaFilter.includeNamespace(namespace)) {
                createSequences(metadata, options, schemaFilter, contributableInclusionMatcher, dialect, formatter, context, exportIdentifiers, targets, namespace);
                createTables(metadata, options, schemaFilter, contributableInclusionMatcher, dialect, formatter, context, exportIdentifiers, targets, namespace);
                createTableConstraints(metadata, options, schemaFilter, contributableInclusionMatcher, dialect, formatter, context, exportIdentifiers, targets, namespace);
            }
        }
    }
    
    private static void createTableConstraints(final Metadata metadata, final ExecutionOptions options, final SchemaFilter schemaFilter, final ContributableMatcher contributableInclusionMatcher, final Dialect dialect, final Formatter formatter, final SqlStringGenerationContext context, final Set<String> exportIdentifiers, final GenerationTarget[] targets, final Namespace namespace) {
        for (final Table table : namespace.getTables()) {
            if (table.isPhysicalTable() && schemaFilter.includeTable(table) && contributableInclusionMatcher.matches(table)) {
                for (final Index index : table.getIndexes().values()) {
                    checkExportIdentifier(index, exportIdentifiers);
                    Helper.applySqlStrings(dialect.getIndexExporter().getSqlCreateStrings(index, metadata, context), formatter, options, targets);
                }
                for (final UniqueKey uniqueKey : table.getUniqueKeys().values()) {
                    checkExportIdentifier(uniqueKey, exportIdentifiers);
                    Helper.applySqlStrings(dialect.getUniqueKeyExporter().getSqlCreateStrings(uniqueKey, metadata, context), formatter, options, targets);
                }
            }
        }
    }
    
    private static void createTables(final Metadata metadata, final ExecutionOptions options, final SchemaFilter schemaFilter, final ContributableMatcher contributableInclusionMatcher, final Dialect dialect, final Formatter formatter, final SqlStringGenerationContext context, final Set<String> exportIdentifiers, final GenerationTarget[] targets, final Namespace namespace) {
        for (final Table table : namespace.getTables()) {
            if (table.isPhysicalTable() && !table.isView() && schemaFilter.includeTable(table) && contributableInclusionMatcher.matches(table)) {
                checkExportIdentifier(table, exportIdentifiers);
                Helper.applySqlStrings(dialect.getTableExporter().getSqlCreateStrings(table, metadata, context), formatter, options, targets);
            }
        }
        for (final Table table : namespace.getTables()) {
            if (table.isPhysicalTable() && table.isView() && schemaFilter.includeTable(table) && contributableInclusionMatcher.matches(table)) {
                checkExportIdentifier(table, exportIdentifiers);
                Helper.applySqlStrings(dialect.getTableExporter().getSqlCreateStrings(table, metadata, context), formatter, options, targets);
            }
        }
    }
    
    private static void createSequences(final Metadata metadata, final ExecutionOptions options, final SchemaFilter schemaFilter, final ContributableMatcher contributableInclusionMatcher, final Dialect dialect, final Formatter formatter, final SqlStringGenerationContext context, final Set<String> exportIdentifiers, final GenerationTarget[] targets, final Namespace namespace) {
        for (final Sequence sequence : namespace.getSequences()) {
            if (schemaFilter.includeSequence(sequence) && contributableInclusionMatcher.matches(sequence)) {
                checkExportIdentifier(sequence, exportIdentifiers);
                Helper.applySqlStrings(dialect.getSequenceExporter().getSqlCreateStrings(sequence, metadata, context), formatter, options, targets);
            }
        }
    }
    
    private static void createAuxiliaryObjectsBeforeTables(final Metadata metadata, final ExecutionOptions options, final Dialect dialect, final Formatter formatter, final SqlStringGenerationContext context, final Set<String> exportIdentifiers, final GenerationTarget[] targets) {
        for (final AuxiliaryDatabaseObject auxiliaryDatabaseObject : metadata.getDatabase().getAuxiliaryDatabaseObjects()) {
            if (auxiliaryDatabaseObject.beforeTablesOnCreation() && auxiliaryDatabaseObject.appliesToDialect(dialect)) {
                checkExportIdentifier(auxiliaryDatabaseObject, exportIdentifiers);
                Helper.applySqlStrings(dialect.getAuxiliaryDatabaseObjectExporter().getSqlCreateStrings(auxiliaryDatabaseObject, metadata, context), formatter, options, targets);
            }
        }
    }
    
    static void createUserDefinedTypes(final Metadata metadata, final ExecutionOptions options, final SchemaFilter schemaFilter, final Dialect dialect, final Formatter formatter, final SqlStringGenerationContext context, final GenerationTarget[] targets) {
        for (final Namespace namespace : metadata.getDatabase().getNamespaces()) {
            if (schemaFilter.includeNamespace(namespace)) {
                for (final UserDefinedType userDefinedType : namespace.getDependencyOrderedUserDefinedTypes()) {
                    Helper.applySqlStrings(dialect.getUserDefinedTypeExporter().getSqlCreateStrings(userDefinedType, metadata, context), formatter, options, targets);
                }
            }
        }
    }
    
    private static void createSchemasAndCatalogs(final Metadata metadata, final ExecutionOptions options, final SchemaFilter schemaFilter, final Dialect dialect, final Formatter formatter, final SqlStringGenerationContext context, final GenerationTarget[] targets) {
        final boolean tryToCreateCatalogs = options.shouldManageNamespaces() && dialect.canCreateCatalog();
        final boolean tryToCreateSchemas = options.shouldManageNamespaces() && dialect.canCreateSchema();
        if (tryToCreateCatalogs || tryToCreateSchemas) {
            final Set<Identifier> exportedCatalogs = new HashSet<Identifier>();
            for (final Namespace namespace : metadata.getDatabase().getNamespaces()) {
                if (schemaFilter.includeNamespace(namespace)) {
                    final Namespace.Name logicalName = namespace.getName();
                    final Namespace.Name physicalName = namespace.getPhysicalName();
                    if (tryToCreateCatalogs) {
                        final Identifier catalogLogicalName = logicalName.getCatalog();
                        final Identifier catalogPhysicalName = context.catalogWithDefault(physicalName.getCatalog());
                        if (catalogPhysicalName != null && !exportedCatalogs.contains(catalogLogicalName)) {
                            Helper.applySqlStrings(dialect.getCreateCatalogCommand(catalogPhysicalName.render(dialect)), formatter, options, targets);
                            exportedCatalogs.add(catalogLogicalName);
                        }
                    }
                    if (!tryToCreateSchemas) {
                        continue;
                    }
                    final Identifier schemaPhysicalName = context.schemaWithDefault(physicalName.getSchema());
                    if (schemaPhysicalName == null) {
                        continue;
                    }
                    Helper.applySqlStrings(dialect.getCreateSchemaCommand(schemaPhysicalName.render(dialect)), formatter, options, targets);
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
    
    private void applyImportSources(final ExecutionOptions options, final SqlScriptCommandExtractor commandExtractor, final boolean format, final Dialect dialect, final GenerationTarget... targets) {
        final Formatter formatter = getImportScriptFormatter(format);
        final boolean hasDefaultImportFileScriptBeenExecuted = this.applyImportScript(options, commandExtractor, dialect, formatter, targets);
        this.applyImportFiles(options, commandExtractor, dialect, formatter, hasDefaultImportFileScriptBeenExecuted ? "" : this.getDefaultImportFile(options), targets);
    }
    
    private String getDefaultImportFile(final ExecutionOptions options) {
        if (skipDefaultFileImport(options)) {
            return "";
        }
        return "/import.sql";
    }
    
    private static boolean skipDefaultFileImport(final ExecutionOptions options) {
        return ConfigurationHelper.getBoolean("hibernate.hbm2ddl.skip_default_import_file", options.getConfigurationValues(), false);
    }
    
    private static Formatter getImportScriptFormatter(final boolean format) {
        return FormatStyle.NONE.getFormatter();
    }
    
    private boolean applyImportScript(final ExecutionOptions options, final SqlScriptCommandExtractor commandExtractor, final Dialect dialect, final Formatter formatter, final GenerationTarget[] targets) {
        final Object importScriptSetting = getImportScriptSetting(options);
        if (importScriptSetting != null) {
            final ScriptSourceInput importScriptInput = Helper.interpretScriptSourceSetting(importScriptSetting, this.getClassLoaderService(), getCharsetName(options));
            Helper.applyScript(options, commandExtractor, dialect, importScriptInput, formatter, targets);
            return this.containsDefaultImportFile(importScriptInput, options);
        }
        return false;
    }
    
    private boolean containsDefaultImportFile(final ScriptSourceInput importScriptInput, final ExecutionOptions options) {
        if (skipDefaultFileImport(options)) {
            return false;
        }
        final URL defaultImportFileUrl = this.getClassLoaderService().locateResource("/import.sql");
        return defaultImportFileUrl != null && importScriptInput.containsScript(defaultImportFileUrl);
    }
    
    private void applyImportFiles(final ExecutionOptions options, final SqlScriptCommandExtractor commandExtractor, final Dialect dialect, final Formatter formatter, final String defaultImportFile, final GenerationTarget[] targets) {
        final String[] importFiles = ConfigurationHelper.getString("hibernate.hbm2ddl.import_files", options.getConfigurationValues(), defaultImportFile).split(",");
        final String charsetName = getCharsetName(options);
        final ClassLoaderService classLoaderService = this.getClassLoaderService();
        for (final String currentFile : importFiles) {
            final String resourceName = currentFile.trim();
            if (!resourceName.isEmpty()) {
                Helper.applyScript(options, commandExtractor, dialect, this.interpretLegacyImportScriptSetting(resourceName, classLoaderService, charsetName), formatter, targets);
            }
        }
    }
    
    private ScriptSourceInput interpretLegacyImportScriptSetting(final String resourceName, final ClassLoaderService classLoaderService, final String charsetName) {
        try {
            final URL resourceUrl = classLoaderService.locateResource(resourceName);
            return (resourceUrl == null) ? ScriptSourceInputNonExistentImpl.INSTANCE : new ScriptSourceInputFromUrl(resourceUrl, charsetName);
        }
        catch (final Exception e) {
            throw new SchemaManagementException("Error resolving legacy import resource : " + resourceName, (Throwable)e);
        }
    }
    
    private static String getCharsetName(final ExecutionOptions options) {
        return options.getConfigurationValues().get("hibernate.hbm2ddl.charset_name");
    }
    
    private static Object getImportScriptSetting(final ExecutionOptions options) {
        final Map<String, Object> configuration = options.getConfigurationValues();
        final Object importScriptSetting = configuration.get("javax.persistence.sql-load-script-source");
        return (importScriptSetting == null) ? configuration.get("ru.elementcraft.commons.__libraries__.jakarta.persistence.sql-load-script-source") : importScriptSetting;
    }
    
    public List<String> generateCreationCommands(final Metadata metadata, final boolean manageNamespaces) {
        final JournalingGenerationTarget target = new JournalingGenerationTarget();
        final MetadataImplementor metadataImplementor = (MetadataImplementor)metadata;
        final Dialect dialect = metadataImplementor.getMetadataBuildingOptions().getServiceRegistry().requireService(JdbcEnvironment.class).getDialect();
        final ExecutionOptions options = new ExecutionOptions() {
            @Override
            public boolean shouldManageNamespaces() {
                return manageNamespaces;
            }
            
            @Override
            public Map<String, Object> getConfigurationValues() {
                return Collections.emptyMap();
            }
            
            @Override
            public ExceptionHandler getExceptionHandler() {
                return ExceptionHandlerHaltImpl.INSTANCE;
            }
        };
        this.createFromMetadata(metadata, options, dialect, FormatStyle.NONE.getFormatter(), target);
        return target.commands;
    }
    
    @Internal
    public void doCreation(final Metadata metadata, final boolean manageNamespaces, final GenerationTarget... targets) {
        final ServiceRegistry serviceRegistry = ((MetadataImplementor)metadata).getMetadataBuildingOptions().getServiceRegistry();
        this.doCreation(metadata, serviceRegistry, serviceRegistry.requireService(ConfigurationService.class).getSettings(), manageNamespaces, targets);
    }
    
    @Internal
    public void doCreation(final Metadata metadata, final ServiceRegistry serviceRegistry, final Map<String, Object> settings, final boolean manageNamespaces, final GenerationTarget... targets) {
        this.doCreation(metadata, serviceRegistry.requireService(JdbcEnvironment.class).getDialect(), new ExecutionOptions() {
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
        }, contributed -> true, new SourceDescriptor() {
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
        log = CoreLogging.messageLogger(SchemaCreatorImpl.class);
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
}
