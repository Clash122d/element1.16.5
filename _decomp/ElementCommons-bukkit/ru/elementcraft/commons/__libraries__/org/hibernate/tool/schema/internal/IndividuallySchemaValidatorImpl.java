// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.TableInformation;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.ContributableDatabaseObject;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Namespace;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.ContributableMatcher;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.ExecutionOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.DatabaseInformation;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SchemaFilter;

public class IndividuallySchemaValidatorImpl extends AbstractSchemaValidator
{
    public IndividuallySchemaValidatorImpl(final HibernateSchemaManagementTool tool, final SchemaFilter validateFilter) {
        super(tool, validateFilter);
    }
    
    @Override
    protected void validateTables(final Metadata metadata, final DatabaseInformation databaseInformation, final ExecutionOptions options, final ContributableMatcher contributableInclusionFilter, final Dialect dialect, final Namespace namespace) {
        for (final Table table : namespace.getTables()) {
            if (this.schemaFilter.includeTable(table) && table.isPhysicalTable() && contributableInclusionFilter.matches(table)) {
                final TableInformation tableInformation = databaseInformation.getTableInformation(table.getQualifiedTableName());
                this.validateTable(table, tableInformation, metadata, options, dialect);
            }
        }
    }
}
