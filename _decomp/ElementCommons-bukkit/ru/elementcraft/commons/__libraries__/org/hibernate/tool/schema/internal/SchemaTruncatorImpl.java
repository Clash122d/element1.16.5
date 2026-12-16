// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal;

import java.net.URL;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.exec.ScriptSourceInputFromUrl;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.exec.ScriptSourceInputNonExistentImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.ScriptSourceInput;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.config.ConfigurationHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SchemaManagementException;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.ForeignKey;
import java.util.List;
import java.util.Iterator;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.SqlStringGenerationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Database;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SqlScriptCommandExtractor;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Exportable;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.ContributableDatabaseObject;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Namespace;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.internal.Formatter;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.internal.FormatStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.exec.GenerationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.exec.JdbcContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.TargetDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.ContributableMatcher;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.ExecutionOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SchemaFilter;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SchemaTruncator;

public class SchemaTruncatorImpl implements SchemaTruncator
{
    private static final Logger log;
    private final HibernateSchemaManagementTool tool;
    private final SchemaFilter schemaFilter;
    
    public SchemaTruncatorImpl(final HibernateSchemaManagementTool tool, final SchemaFilter truncatorFilter) {
        this.tool = tool;
        this.schemaFilter = truncatorFilter;
    }
    
    @Override
    public void doTruncate(final Metadata metadata, final ExecutionOptions options, final ContributableMatcher contributableInclusionFilter, final TargetDescriptor targetDescriptor) {
        final JdbcContext jdbcContext = this.tool.resolveJdbcContext(options.getConfigurationValues());
        final GenerationTarget[] targets = this.tool.buildGenerationTargets(targetDescriptor, jdbcContext, options.getConfigurationValues(), true);
        this.doTruncate(metadata, options, contributableInclusionFilter, jdbcContext.getDialect(), targets);
    }
    
    private void doTruncate(final Metadata metadata, final ExecutionOptions options, final ContributableMatcher contributableInclusionFilter, final Dialect dialect, final GenerationTarget... targets) {
        for (final GenerationTarget target : targets) {
            target.prepare();
        }
        try {
            this.performTruncate(metadata, options, contributableInclusionFilter, dialect, targets);
        }
        finally {
            for (final GenerationTarget target2 : targets) {
                try {
                    target2.release();
                }
                catch (final Exception e) {
                    SchemaTruncatorImpl.log.debugf("Problem releasing GenerationTarget [%s] : %s", target2, e.getMessage());
                }
            }
        }
    }
    
    private void performTruncate(final Metadata metadata, final ExecutionOptions options, final ContributableMatcher contributableInclusionFilter, final Dialect dialect, final GenerationTarget... targets) {
        final boolean format = Helper.interpretFormattingEnabled(options.getConfigurationValues());
        final Formatter formatter = format ? FormatStyle.DDL.getFormatter() : FormatStyle.NONE.getFormatter();
        this.truncateFromMetadata(metadata, options, this.schemaFilter, contributableInclusionFilter, dialect, formatter, targets);
    }
    
    private void truncateFromMetadata(final Metadata metadata, final ExecutionOptions options, final SchemaFilter schemaFilter, final ContributableMatcher contributableInclusionFilter, final Dialect dialect, final Formatter formatter, final GenerationTarget... targets) {
        final Database database = metadata.getDatabase();
        final SqlStringGenerationContext context = Helper.createSqlStringGenerationContext(options, metadata);
        final Set<String> exportIdentifiers = (Set<String>)CollectionHelper.setOfSize(50);
        for (final Namespace namespace : database.getNamespaces()) {
            if (!schemaFilter.includeNamespace(namespace)) {
                continue;
            }
            this.disableConstraints(namespace, metadata, formatter, options, schemaFilter, context, contributableInclusionFilter, targets);
            Helper.applySqlString(dialect.getTableCleaner().getSqlBeforeString(), formatter, options, targets);
            final List<Table> list = new ArrayList<Table>(namespace.getTables().size());
            for (final Table table : namespace.getTables()) {
                if (!table.isPhysicalTable()) {
                    continue;
                }
                if (!schemaFilter.includeTable(table)) {
                    continue;
                }
                if (!contributableInclusionFilter.matches(table)) {
                    continue;
                }
                checkExportIdentifier(table, exportIdentifiers);
                list.add(table);
            }
            Helper.applySqlStrings(dialect.getTableCleaner().getSqlTruncateStrings(list, metadata, context), formatter, options, targets);
            Helper.applySqlString(dialect.getTableCleaner().getSqlAfterString(), formatter, options, targets);
            this.enableConstraints(namespace, metadata, formatter, options, schemaFilter, context, contributableInclusionFilter, targets);
        }
        final SqlScriptCommandExtractor commandExtractor = this.tool.getServiceRegistry().getService(SqlScriptCommandExtractor.class);
        final boolean format = Helper.interpretFormattingEnabled(options.getConfigurationValues());
        this.applyImportSources(options, commandExtractor, format, dialect, targets);
    }
    
    private void disableConstraints(final Namespace namespace, final Metadata metadata, final Formatter formatter, final ExecutionOptions options, final SchemaFilter schemaFilter, final SqlStringGenerationContext context, final ContributableMatcher contributableInclusionFilter, final GenerationTarget... targets) {
        final Dialect dialect = metadata.getDatabase().getJdbcEnvironment().getDialect();
        for (final Table table : namespace.getTables()) {
            if (!table.isPhysicalTable()) {
                continue;
            }
            if (!schemaFilter.includeTable(table)) {
                continue;
            }
            if (!contributableInclusionFilter.matches(table)) {
                continue;
            }
            for (final ForeignKey foreignKey : table.getForeignKeys().values()) {
                if (dialect.canDisableConstraints()) {
                    Helper.applySqlString(dialect.getTableCleaner().getSqlDisableConstraintString(foreignKey, metadata, context), formatter, options, targets);
                }
                else {
                    if (dialect.canBatchTruncate()) {
                        continue;
                    }
                    Helper.applySqlStrings(dialect.getForeignKeyExporter().getSqlDropStrings(foreignKey, metadata, context), formatter, options, targets);
                }
            }
        }
    }
    
    private void enableConstraints(final Namespace namespace, final Metadata metadata, final Formatter formatter, final ExecutionOptions options, final SchemaFilter schemaFilter, final SqlStringGenerationContext context, final ContributableMatcher contributableInclusionFilter, final GenerationTarget... targets) {
        final Dialect dialect = metadata.getDatabase().getJdbcEnvironment().getDialect();
        for (final Table table : namespace.getTables()) {
            if (!table.isPhysicalTable()) {
                continue;
            }
            if (!schemaFilter.includeTable(table)) {
                continue;
            }
            if (!contributableInclusionFilter.matches(table)) {
                continue;
            }
            for (final ForeignKey foreignKey : table.getForeignKeys().values()) {
                if (dialect.canDisableConstraints()) {
                    Helper.applySqlString(dialect.getTableCleaner().getSqlEnableConstraintString(foreignKey, metadata, context), formatter, options, targets);
                }
                else {
                    if (dialect.canBatchTruncate()) {
                        continue;
                    }
                    Helper.applySqlStrings(dialect.getForeignKeyExporter().getSqlCreateStrings(foreignKey, metadata, context), formatter, options, targets);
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
        final ServiceRegistry serviceRegistry = this.tool.getServiceRegistry();
        final ClassLoaderService classLoaderService = serviceRegistry.getService(ClassLoaderService.class);
        final Formatter formatter = FormatStyle.NONE.getFormatter();
        Object importScriptSetting = options.getConfigurationValues().get("javax.persistence.sql-load-script-source");
        if (importScriptSetting == null) {
            importScriptSetting = options.getConfigurationValues().get("ru.elementcraft.commons.__libraries__.jakarta.persistence.sql-load-script-source");
        }
        final String charsetName = options.getConfigurationValues().get("hibernate.hbm2ddl.charset_name");
        if (importScriptSetting != null) {
            final ScriptSourceInput importScriptInput = Helper.interpretScriptSourceSetting(importScriptSetting, classLoaderService, charsetName);
            Helper.applyScript(options, commandExtractor, dialect, importScriptInput, formatter, targets);
        }
        final String importFiles = ConfigurationHelper.getString("hibernate.hbm2ddl.import_files", options.getConfigurationValues(), "/import.sql");
        for (final String currentFile : importFiles.split(",")) {
            final String resourceName = currentFile.trim();
            if (!resourceName.isEmpty()) {
                final ScriptSourceInput importScriptInput2 = this.interpretLegacyImportScriptSetting(resourceName, classLoaderService, charsetName);
                Helper.applyScript(options, commandExtractor, dialect, importScriptInput2, formatter, targets);
            }
        }
    }
    
    private ScriptSourceInput interpretLegacyImportScriptSetting(final String resourceName, final ClassLoaderService classLoaderService, final String charsetName) {
        try {
            final URL resourceUrl = classLoaderService.locateResource(resourceName);
            if (resourceUrl == null) {
                return ScriptSourceInputNonExistentImpl.INSTANCE;
            }
            return new ScriptSourceInputFromUrl(resourceUrl, charsetName);
        }
        catch (final Exception e) {
            throw new SchemaManagementException("Error resolving legacy import resource : " + resourceName, (Throwable)e);
        }
    }
    
    static {
        log = Logger.getLogger(SchemaTruncatorImpl.class);
    }
}
