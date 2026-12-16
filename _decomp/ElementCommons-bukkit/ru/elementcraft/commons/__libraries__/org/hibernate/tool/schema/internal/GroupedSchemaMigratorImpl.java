// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.TableInformation;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Exportable;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.ContributableDatabaseObject;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.NameSpaceTablesInformation;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.exec.GenerationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.SqlStringGenerationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Namespace;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.internal.Formatter;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.ContributableMatcher;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.ExecutionOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.DatabaseInformation;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SchemaFilter;

public class GroupedSchemaMigratorImpl extends AbstractSchemaMigrator
{
    public GroupedSchemaMigratorImpl(final HibernateSchemaManagementTool tool, final SchemaFilter schemaFilter) {
        super(tool, schemaFilter);
    }
    
    @Override
    protected NameSpaceTablesInformation performTablesMigration(final Metadata metadata, final DatabaseInformation existingDatabase, final ExecutionOptions options, final ContributableMatcher contributableInclusionFilter, final Dialect dialect, final Formatter formatter, final Set<String> exportIdentifiers, final boolean tryToCreateCatalogs, final boolean tryToCreateSchemas, final Set<Identifier> exportedCatalogs, final Namespace namespace, final SqlStringGenerationContext context, final GenerationTarget[] targets) {
        final NameSpaceTablesInformation tablesInformation = new NameSpaceTablesInformation(metadata.getDatabase().getJdbcEnvironment().getIdentifierHelper());
        if (this.schemaFilter.includeNamespace(namespace)) {
            this.createSchemaAndCatalog(existingDatabase, options, dialect, formatter, tryToCreateCatalogs, tryToCreateSchemas, exportedCatalogs, namespace, context, targets);
            final NameSpaceTablesInformation tables = existingDatabase.getTablesInformation(namespace);
            for (final Table table : namespace.getTables()) {
                if (this.schemaFilter.includeTable(table) && table.isPhysicalTable() && contributableInclusionFilter.matches(table)) {
                    this.checkExportIdentifier(table, exportIdentifiers);
                    final TableInformation tableInformation = tables.getTableInformation(table);
                    if (tableInformation == null) {
                        this.createTable(table, dialect, metadata, formatter, options, context, targets);
                    }
                    else {
                        if (!tableInformation.isPhysicalTable()) {
                            continue;
                        }
                        tablesInformation.addTableInformation(tableInformation);
                        this.migrateTable(table, tableInformation, dialect, metadata, formatter, options, context, targets);
                    }
                }
            }
            for (final Table table : namespace.getTables()) {
                if (this.schemaFilter.includeTable(table) && table.isPhysicalTable() && contributableInclusionFilter.matches(table)) {
                    final TableInformation tableInformation = tablesInformation.getTableInformation(table);
                    if (tableInformation != null && !tableInformation.isPhysicalTable()) {
                        continue;
                    }
                    this.applyIndexes(table, tableInformation, dialect, metadata, formatter, options, context, targets);
                    this.applyUniqueKeys(table, tableInformation, dialect, metadata, formatter, options, context, targets);
                }
            }
        }
        return tablesInformation;
    }
}
