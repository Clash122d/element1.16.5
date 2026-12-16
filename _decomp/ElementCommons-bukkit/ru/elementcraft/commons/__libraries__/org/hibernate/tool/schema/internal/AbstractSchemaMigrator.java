// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal;

import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.ForeignKeyInformation;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.CommandAcceptanceException;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SchemaManagementException;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.ColumnInformation;
import java.util.stream.StreamSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.ForeignKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.config.spi.StandardConverters;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.config.spi.ConfigurationService;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Constraint;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.UniqueKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.IndexInformation;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Index;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.TableInformation;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.SequenceInformation;
import java.util.Map;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.Exporter;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Database;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Exportable;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.ContributableDatabaseObject;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Sequence;
import java.util.HashSet;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.AuxiliaryDatabaseObject;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.internal.FormatStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.NameSpaceTablesInformation;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Namespace;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.internal.Formatter;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.internal.SqlStringGenerationContextImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.exec.GenerationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.DatabaseInformation;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.DdlTransactionIsolator;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.exec.JdbcContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.SqlStringGenerationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SchemaManagementTool;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.TargetDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.ContributableMatcher;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.ExecutionOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.UniqueConstraintSchemaUpdateStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SchemaFilter;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SchemaMigrator;

public abstract class AbstractSchemaMigrator implements SchemaMigrator
{
    private static final Logger log;
    protected HibernateSchemaManagementTool tool;
    protected SchemaFilter schemaFilter;
    private UniqueConstraintSchemaUpdateStrategy uniqueConstraintStrategy;
    
    public AbstractSchemaMigrator(final HibernateSchemaManagementTool tool, final SchemaFilter schemaFilter) {
        this.tool = tool;
        this.schemaFilter = ((schemaFilter == null) ? DefaultSchemaFilter.INSTANCE : schemaFilter);
    }
    
    @Override
    public void doMigration(final Metadata metadata, final ExecutionOptions options, final ContributableMatcher contributableInclusionFilter, final TargetDescriptor targetDescriptor) {
        final SqlStringGenerationContext sqlGenerationContext = this.sqlGenerationContext(metadata, options);
        if (!targetDescriptor.getTargetTypes().isEmpty()) {
            final JdbcContext jdbcContext = this.tool.resolveJdbcContext(options.getConfigurationValues());
            final DdlTransactionIsolator ddlTransactionIsolator = this.tool.getDdlTransactionIsolator(jdbcContext);
            try {
                final DatabaseInformation databaseInformation = Helper.buildDatabaseInformation(this.tool.getServiceRegistry(), ddlTransactionIsolator, sqlGenerationContext, this.tool);
                final GenerationTarget[] targets = this.tool.buildGenerationTargets(targetDescriptor, ddlTransactionIsolator, options.getConfigurationValues());
                try {
                    for (final GenerationTarget target : targets) {
                        target.prepare();
                    }
                    try {
                        this.performMigration(metadata, databaseInformation, options, contributableInclusionFilter, jdbcContext.getDialect(), sqlGenerationContext, targets);
                    }
                    finally {
                        for (final GenerationTarget target2 : targets) {
                            try {
                                target2.release();
                            }
                            catch (final Exception e) {
                                AbstractSchemaMigrator.log.debugf("Problem releasing GenerationTarget [%s] : %s", target2, e.getMessage());
                            }
                        }
                    }
                }
                finally {
                    try {
                        databaseInformation.cleanup();
                    }
                    catch (final Exception e2) {
                        AbstractSchemaMigrator.log.debug("Problem releasing DatabaseInformation : " + e2.getMessage());
                    }
                }
            }
            finally {
                ddlTransactionIsolator.release();
            }
        }
    }
    
    private SqlStringGenerationContext sqlGenerationContext(final Metadata metadata, final ExecutionOptions options) {
        return SqlStringGenerationContextImpl.fromConfigurationMapForMigration(this.tool.getServiceRegistry().requireService(JdbcEnvironment.class), metadata.getDatabase(), options.getConfigurationValues());
    }
    
    protected abstract NameSpaceTablesInformation performTablesMigration(final Metadata p0, final DatabaseInformation p1, final ExecutionOptions p2, final ContributableMatcher p3, final Dialect p4, final Formatter p5, final Set<String> p6, final boolean p7, final boolean p8, final Set<Identifier> p9, final Namespace p10, final SqlStringGenerationContext p11, final GenerationTarget[] p12);
    
    private void performMigration(final Metadata metadata, final DatabaseInformation existingDatabase, final ExecutionOptions options, final ContributableMatcher contributableInclusionFilter, final Dialect dialect, final SqlStringGenerationContext sqlGenerationContext, final GenerationTarget... targets) {
        final boolean format = Helper.interpretFormattingEnabled(options.getConfigurationValues());
        final Formatter formatter = format ? FormatStyle.DDL.getFormatter() : FormatStyle.NONE.getFormatter();
        final Set<String> exportIdentifiers = (Set<String>)CollectionHelper.setOfSize(50);
        final Database database = metadata.getDatabase();
        final Exporter<AuxiliaryDatabaseObject> auxiliaryExporter = dialect.getAuxiliaryDatabaseObjectExporter();
        for (final AuxiliaryDatabaseObject auxiliaryDatabaseObject : database.getAuxiliaryDatabaseObjects()) {
            if (auxiliaryDatabaseObject.appliesToDialect(dialect)) {
                applySqlStrings(true, auxiliaryExporter.getSqlDropStrings(auxiliaryDatabaseObject, metadata, sqlGenerationContext), formatter, options, targets);
            }
        }
        SchemaDropperImpl.dropUserDefinedTypes(metadata, options, this.schemaFilter, dialect, formatter, sqlGenerationContext, targets);
        for (final AuxiliaryDatabaseObject auxiliaryDatabaseObject : database.getAuxiliaryDatabaseObjects()) {
            if (auxiliaryDatabaseObject.beforeTablesOnCreation() && auxiliaryDatabaseObject.appliesToDialect(dialect)) {
                applySqlStrings(true, auxiliaryExporter.getSqlCreateStrings(auxiliaryDatabaseObject, metadata, sqlGenerationContext), formatter, options, targets);
            }
        }
        SchemaCreatorImpl.createUserDefinedTypes(metadata, options, this.schemaFilter, dialect, formatter, sqlGenerationContext, targets);
        boolean tryToCreateCatalogs = false;
        boolean tryToCreateSchemas = false;
        if (options.shouldManageNamespaces()) {
            if (dialect.canCreateSchema()) {
                tryToCreateSchemas = true;
            }
            if (dialect.canCreateCatalog()) {
                tryToCreateCatalogs = true;
            }
        }
        final Map<Namespace, NameSpaceTablesInformation> tablesInformation = new HashMap<Namespace, NameSpaceTablesInformation>();
        final Set<Identifier> exportedCatalogs = new HashSet<Identifier>();
        for (final Namespace namespace : database.getNamespaces()) {
            final NameSpaceTablesInformation nameSpaceTablesInformation = this.performTablesMigration(metadata, existingDatabase, options, contributableInclusionFilter, dialect, formatter, exportIdentifiers, tryToCreateCatalogs, tryToCreateSchemas, exportedCatalogs, namespace, sqlGenerationContext, targets);
            tablesInformation.put(namespace, nameSpaceTablesInformation);
            if (this.schemaFilter.includeNamespace(namespace)) {
                for (final Sequence sequence : namespace.getSequences()) {
                    if (contributableInclusionFilter.matches(sequence)) {
                        this.checkExportIdentifier(sequence, exportIdentifiers);
                        final SequenceInformation sequenceInformation = existingDatabase.getSequenceInformation(sequence.getName());
                        if (sequenceInformation != null) {
                            continue;
                        }
                        applySequence(sequence, dialect, metadata, formatter, options, sqlGenerationContext, targets);
                    }
                }
            }
        }
        for (final Namespace namespace : database.getNamespaces()) {
            if (this.schemaFilter.includeNamespace(namespace)) {
                final NameSpaceTablesInformation nameSpaceTablesInformation = tablesInformation.get(namespace);
                for (final Table table : namespace.getTables()) {
                    if (this.schemaFilter.includeTable(table) && contributableInclusionFilter.matches(table)) {
                        final TableInformation tableInformation = nameSpaceTablesInformation.getTableInformation(table);
                        if (tableInformation != null && !tableInformation.isPhysicalTable()) {
                            continue;
                        }
                        this.applyForeignKeys(table, tableInformation, dialect, metadata, formatter, options, sqlGenerationContext, targets);
                    }
                }
            }
        }
        for (final AuxiliaryDatabaseObject auxiliaryDatabaseObject2 : database.getAuxiliaryDatabaseObjects()) {
            if (!auxiliaryDatabaseObject2.beforeTablesOnCreation() && auxiliaryDatabaseObject2.appliesToDialect(dialect)) {
                applySqlStrings(true, auxiliaryExporter.getSqlCreateStrings(auxiliaryDatabaseObject2, metadata, sqlGenerationContext), formatter, options, targets);
            }
        }
    }
    
    private static void applySequence(final Sequence sequence, final Dialect dialect, final Metadata metadata, final Formatter formatter, final ExecutionOptions options, final SqlStringGenerationContext sqlGenerationContext, final GenerationTarget... targets) {
        applySqlStrings(false, dialect.getSequenceExporter().getSqlCreateStrings(sequence, metadata, sqlGenerationContext), formatter, options, targets);
    }
    
    protected void createTable(final Table table, final Dialect dialect, final Metadata metadata, final Formatter formatter, final ExecutionOptions options, final SqlStringGenerationContext sqlGenerationContext, final GenerationTarget... targets) {
        applySqlStrings(false, dialect.getTableExporter().getSqlCreateStrings(table, metadata, sqlGenerationContext), formatter, options, targets);
    }
    
    protected void migrateTable(final Table table, final TableInformation tableInformation, final Dialect dialect, final Metadata metadata, final Formatter formatter, final ExecutionOptions options, final SqlStringGenerationContext sqlGenerationContext, final GenerationTarget... targets) {
        applySqlStrings(false, dialect.getTableMigrator().getSqlAlterStrings(table, metadata, tableInformation, sqlGenerationContext), formatter, options, targets);
    }
    
    protected void applyIndexes(final Table table, final TableInformation tableInformation, final Dialect dialect, final Metadata metadata, final Formatter formatter, final ExecutionOptions options, final SqlStringGenerationContext sqlGenerationContext, final GenerationTarget... targets) {
        final Exporter<Index> exporter = dialect.getIndexExporter();
        for (final Index index : table.getIndexes().values()) {
            if (!StringHelper.isEmpty(index.getName())) {
                IndexInformation existingIndex = null;
                if (tableInformation != null) {
                    existingIndex = this.findMatchingIndex(index, tableInformation);
                }
                if (existingIndex != null) {
                    continue;
                }
                applySqlStrings(false, exporter.getSqlCreateStrings(index, metadata, sqlGenerationContext), formatter, options, targets);
            }
        }
    }
    
    private IndexInformation findMatchingIndex(final Index index, final TableInformation tableInformation) {
        return tableInformation.getIndex(Identifier.toIdentifier(index.getName()));
    }
    
    protected void applyUniqueKeys(final Table table, final TableInformation tableInfo, final Dialect dialect, final Metadata metadata, final Formatter formatter, final ExecutionOptions options, final SqlStringGenerationContext sqlGenerationContext, final GenerationTarget... targets) {
        if (this.uniqueConstraintStrategy == null) {
            this.uniqueConstraintStrategy = this.determineUniqueConstraintSchemaUpdateStrategy();
        }
        if (this.uniqueConstraintStrategy != UniqueConstraintSchemaUpdateStrategy.SKIP) {
            final Exporter<Constraint> exporter = dialect.getUniqueKeyExporter();
            for (final UniqueKey uniqueKey : table.getUniqueKeys().values()) {
                IndexInformation indexInfo = null;
                if (tableInfo != null && StringHelper.isNotEmpty(uniqueKey.getName())) {
                    indexInfo = tableInfo.getIndex(Identifier.toIdentifier(uniqueKey.getName()));
                }
                if (indexInfo == null) {
                    if (this.uniqueConstraintStrategy == UniqueConstraintSchemaUpdateStrategy.DROP_RECREATE_QUIETLY) {
                        applySqlStrings(true, exporter.getSqlDropStrings(uniqueKey, metadata, sqlGenerationContext), formatter, options, targets);
                    }
                    applySqlStrings(true, exporter.getSqlCreateStrings(uniqueKey, metadata, sqlGenerationContext), formatter, options, targets);
                }
            }
        }
    }
    
    private UniqueConstraintSchemaUpdateStrategy determineUniqueConstraintSchemaUpdateStrategy() {
        final String updateStrategy = this.tool.getServiceRegistry().requireService(ConfigurationService.class).getSetting("hibernate.schema_update.unique_constraint_strategy", StandardConverters.STRING);
        return UniqueConstraintSchemaUpdateStrategy.interpret(updateStrategy);
    }
    
    protected void applyForeignKeys(final Table table, final TableInformation tableInformation, final Dialect dialect, final Metadata metadata, final Formatter formatter, final ExecutionOptions options, final SqlStringGenerationContext sqlGenerationContext, final GenerationTarget... targets) {
        if (dialect.hasAlterTable()) {
            final Exporter<ForeignKey> exporter = dialect.getForeignKeyExporter();
            for (final ForeignKey foreignKey : table.getForeignKeys().values()) {
                if (foreignKey.isPhysicalConstraint() && foreignKey.isCreationEnabled() && (tableInformation == null || !this.checkForExistingForeignKey(foreignKey, tableInformation))) {
                    applySqlStrings(false, exporter.getSqlCreateStrings(foreignKey, metadata, sqlGenerationContext), formatter, options, targets);
                }
            }
        }
    }
    
    private boolean checkForExistingForeignKey(final ForeignKey foreignKey, final TableInformation tableInformation) {
        if (foreignKey.getName() == null || tableInformation == null) {
            return false;
        }
        final String referencingColumn = foreignKey.getColumn(0).getName();
        final String referencedTable = foreignKey.getReferencedTable().getName();
        return this.equivalentForeignKeyExistsInDatabase(tableInformation, referencingColumn, referencedTable) || tableInformation.getForeignKey(Identifier.toIdentifier(foreignKey.getName())) != null;
    }
    
    boolean equivalentForeignKeyExistsInDatabase(final TableInformation tableInformation, final String referencingColumn, final String referencedTable) {
        return StreamSupport.stream(tableInformation.getForeignKeys().spliterator(), false).flatMap(foreignKeyInformation -> StreamSupport.stream(foreignKeyInformation.getColumnReferenceMappings().spliterator(), false)).anyMatch(columnReferenceMapping -> {
            final ColumnInformation referencingColumnMetadata = columnReferenceMapping.getReferencingColumnMetadata();
            final ColumnInformation referencedColumnMetadata = columnReferenceMapping.getReferencedColumnMetadata();
            final String existingReferencingColumn = referencingColumnMetadata.getColumnIdentifier().getText();
            final String existingReferencedTable = referencedColumnMetadata.getContainingTableInformation().getName().getTableName().getCanonicalName();
            return referencingColumn.equalsIgnoreCase(existingReferencingColumn) && referencedTable.equalsIgnoreCase(existingReferencedTable);
        });
    }
    
    protected void checkExportIdentifier(final Exportable exportable, final Set<String> exportIdentifiers) {
        final String exportIdentifier = exportable.getExportIdentifier();
        if (exportIdentifiers.contains(exportIdentifier)) {
            throw new SchemaManagementException(String.format("Export identifier [%s] encountered more than once", exportIdentifier));
        }
        exportIdentifiers.add(exportIdentifier);
    }
    
    protected static void applySqlStrings(final boolean quiet, final String[] sqlStrings, final Formatter formatter, final ExecutionOptions options, final GenerationTarget... targets) {
        if (sqlStrings != null) {
            for (final String sql : sqlStrings) {
                applySqlString(quiet, sql, formatter, options, targets);
            }
        }
    }
    
    protected void createSchemaAndCatalog(final DatabaseInformation existingDatabase, final ExecutionOptions options, final Dialect dialect, final Formatter formatter, final boolean tryToCreateCatalogs, final boolean tryToCreateSchemas, final Set<Identifier> exportedCatalogs, final Namespace namespace, final SqlStringGenerationContext context, final GenerationTarget[] targets) {
        if (tryToCreateCatalogs || tryToCreateSchemas) {
            final Namespace.Name logicalName = namespace.getName();
            final Namespace.Name physicalName = namespace.getPhysicalName();
            if (tryToCreateCatalogs) {
                final Identifier catalogLogicalName = logicalName.getCatalog();
                final Identifier catalogPhysicalName = context.catalogWithDefault(physicalName.getCatalog());
                if (catalogPhysicalName != null && !exportedCatalogs.contains(catalogLogicalName) && !existingDatabase.catalogExists(catalogPhysicalName)) {
                    applySqlStrings(false, dialect.getCreateCatalogCommand(catalogPhysicalName.render(dialect)), formatter, options, targets);
                    exportedCatalogs.add(catalogLogicalName);
                }
            }
            if (tryToCreateSchemas) {
                final Identifier schemaPhysicalName = context.schemaWithDefault(physicalName.getSchema());
                if (schemaPhysicalName != null && !existingDatabase.schemaExists(physicalName)) {
                    applySqlStrings(false, dialect.getCreateSchemaCommand(schemaPhysicalName.render(dialect)), formatter, options, targets);
                }
            }
        }
    }
    
    private static void applySqlString(final boolean quiet, final String sql, final Formatter formatter, final ExecutionOptions options, final GenerationTarget... targets) {
        if (!StringHelper.isEmpty(sql)) {
            final String formattedSql = formatter.format(sql);
            for (final GenerationTarget target : targets) {
                try {
                    target.accept(formattedSql);
                }
                catch (final CommandAcceptanceException e) {
                    if (!quiet) {
                        options.getExceptionHandler().handleException(e);
                    }
                }
            }
        }
    }
    
    static {
        log = Logger.getLogger(IndividuallySchemaMigratorImpl.class);
    }
}
