// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.NameSpaceTablesInformation;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.ContributableDatabaseObject;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Namespace;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.ContributableMatcher;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.ExecutionOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.DatabaseInformation;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SchemaFilter;

public class GroupedSchemaValidatorImpl extends AbstractSchemaValidator
{
    public GroupedSchemaValidatorImpl(final HibernateSchemaManagementTool tool, final SchemaFilter validateFilter) {
        super(tool, validateFilter);
    }
    
    @Override
    protected void validateTables(final Metadata metadata, final DatabaseInformation databaseInformation, final ExecutionOptions options, final ContributableMatcher contributableInclusionFilter, final Dialect dialect, final Namespace namespace) {
        final NameSpaceTablesInformation tables = databaseInformation.getTablesInformation(namespace);
        for (final Table table : namespace.getTables()) {
            if (this.schemaFilter.includeTable(table) && table.isPhysicalTable() && contributableInclusionFilter.matches(table)) {
                this.validateTable(table, tables.getTableInformation(table), metadata, options, dialect);
            }
        }
    }
}
