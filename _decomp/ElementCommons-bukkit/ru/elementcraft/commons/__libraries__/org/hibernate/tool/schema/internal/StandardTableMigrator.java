// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.ColumnInformation;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedTableName;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.SqlStringGenerationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.TableInformation;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public class StandardTableMigrator implements TableMigrator
{
    private static final Logger log;
    protected final Dialect dialect;
    
    public StandardTableMigrator(final Dialect dialect) {
        this.dialect = dialect;
    }
    
    @Override
    public String[] getSqlAlterStrings(final Table table, final Metadata metadata, final TableInformation tableInfo, final SqlStringGenerationContext context) {
        if (table.isView()) {
            return ArrayHelper.EMPTY_STRING_ARRAY;
        }
        return sqlAlterStrings(table, this.dialect, metadata, tableInfo, context).toArray(ArrayHelper.EMPTY_STRING_ARRAY);
    }
    
    @Internal
    public static List<String> sqlAlterStrings(final Table table, final Dialect dialect, final Metadata metadata, final TableInformation tableInformation, final SqlStringGenerationContext context) throws HibernateException {
        final String tableName = context.format(new QualifiedTableName(Identifier.toIdentifier(table.getCatalog(), table.isCatalogQuoted()), Identifier.toIdentifier(table.getSchema(), table.isSchemaQuoted()), table.getNameIdentifier()));
        final String alterTable = dialect.getAlterTableString(tableName);
        final List<String> results = new ArrayList<String>();
        for (Column column : table.getColumns()) {
            final ColumnInformation columnInformation = tableInformation.getColumn(Identifier.toIdentifier(column.getName(), column.isQuoted()));
            if (columnInformation == null) {
                final String addColumn = dialect.getAddColumnString() + " " + ColumnDefinitions.getFullColumnDeclaration(column, table, metadata, dialect, context) + dialect.getAddColumnSuffixString();
                results.add(alterTable + addColumn);
            }
            else {
                if (!dialect.supportsAlterColumnType() || (ColumnDefinitions.hasMatchingType(column, columnInformation, metadata, dialect) && ColumnDefinitions.hasMatchingLength(column, columnInformation, metadata, dialect))) {
                    continue;
                }
                final String alterColumn = dialect.getAlterColumnTypeString(column.getQuotedName(dialect), column.getSqlType(metadata), ColumnDefinitions.getColumnDefinition(column, metadata, dialect));
                results.add(alterTable + alterColumn);
            }
        }
        if (results.isEmpty()) {
            StandardTableMigrator.log.debugf("No alter strings for table : %s", table.getQuotedName());
        }
        return results;
    }
    
    static {
        log = Logger.getLogger(Table.class);
    }
}
