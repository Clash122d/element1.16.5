// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.unique;

import java.util.Iterator;
import java.util.Map;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.SqlStringGenerationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.UniqueKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;

public class AlterTableUniqueIndexDelegate extends AlterTableUniqueDelegate
{
    public AlterTableUniqueIndexDelegate(final Dialect dialect) {
        super(dialect);
    }
    
    @Override
    public String getAlterTableToAddUniqueKeyCommand(final UniqueKey uniqueKey, final Metadata metadata, final SqlStringGenerationContext context) {
        if (uniqueKey.hasNullableColumn()) {
            final Dialect dialect = context.getDialect();
            final String name = uniqueKey.getName();
            final String tableName = context.format(uniqueKey.getTable().getQualifiedTableName());
            final List<Column> columns = uniqueKey.getColumns();
            final Map<Column, String> columnOrderMap = uniqueKey.getColumnOrderMap();
            final StringBuilder statement = new StringBuilder(dialect.getCreateIndexString(true)).append(" ").append(dialect.qualifyIndexName() ? name : StringHelper.unqualify(name)).append(" on ").append(tableName).append(" (");
            boolean first = true;
            for (final Column column : columns) {
                if (first) {
                    first = false;
                }
                else {
                    statement.append(", ");
                }
                statement.append(column.getQuotedName(dialect));
                if (columnOrderMap.containsKey(column)) {
                    statement.append(" ").append(columnOrderMap.get(column));
                }
            }
            statement.append(")");
            statement.append(dialect.getCreateIndexTail(true, columns));
            return statement.toString();
        }
        return super.getAlterTableToAddUniqueKeyCommand(uniqueKey, metadata, context);
    }
    
    @Override
    public String getAlterTableToDropUniqueKeyCommand(final UniqueKey uniqueKey, final Metadata metadata, final SqlStringGenerationContext context) {
        if (uniqueKey.hasNullableColumn()) {
            final String tableName = context.format(uniqueKey.getTable().getQualifiedTableName());
            return "drop index " + StringHelper.qualify(tableName, uniqueKey.getName());
        }
        return super.getAlterTableToDropUniqueKeyCommand(uniqueKey, metadata, context);
    }
}
