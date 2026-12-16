// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Exportable;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Index;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.StringJoiner;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.stream.StreamSupport;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.SqlStringGenerationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.Exporter;

class SpannerDialectTableExporter implements Exporter<Table>
{
    private final SpannerDialect spannerDialect;
    private final String createTableTemplate;
    
    public SpannerDialectTableExporter(final SpannerDialect spannerDialect) {
        this.spannerDialect = spannerDialect;
        this.createTableTemplate = this.spannerDialect.getCreateTableString() + " {0} ({1}) PRIMARY KEY ({2})";
    }
    
    @Override
    public String[] getSqlCreateStrings(final Table table, final Metadata metadata, final SqlStringGenerationContext context) {
        Collection<Column> keyColumns;
        if (table.hasPrimaryKey()) {
            keyColumns = table.getPrimaryKey().getColumns();
        }
        else if (!table.getForeignKeys().isEmpty()) {
            keyColumns = table.getColumns();
        }
        else {
            keyColumns = (Collection<Column>)Collections.emptyList();
        }
        return this.getTableString(table, metadata, keyColumns, context);
    }
    
    private String[] getTableString(final Table table, final Metadata metadata, final Iterable<Column> keyColumns, final SqlStringGenerationContext context) {
        final String primaryKeyColNames = StreamSupport.stream(keyColumns.spliterator(), false).map((Function<? super Column, ?>)Column::getName).collect((Collector<? super Object, ?, String>)Collectors.joining(","));
        final StringJoiner colsAndTypes = new StringJoiner(",");
        for (Column column : table.getColumns()) {
            final String sqlType = column.getSqlType(metadata);
            final String columnDeclaration = column.getName() + " " + sqlType + (column.isNullable() ? this.spannerDialect.getNullColumnString(sqlType) : " not null");
            colsAndTypes.add(columnDeclaration);
        }
        final ArrayList<String> statements = new ArrayList<String>();
        statements.add(MessageFormat.format(this.createTableTemplate, context.format(table.getQualifiedTableName()), colsAndTypes.toString(), primaryKeyColNames));
        return statements.toArray(ArrayHelper.EMPTY_STRING_ARRAY);
    }
    
    @Override
    public String[] getSqlDropStrings(final Table table, final Metadata metadata, final SqlStringGenerationContext context) {
        final ArrayList<String> dropStrings = new ArrayList<String>();
        for (Index index : table.getIndexes().values()) {
            dropStrings.add("drop index " + index.getName());
        }
        dropStrings.add(this.spannerDialect.getDropTableString(context.format(table.getQualifiedTableName())));
        return dropStrings.toArray(new String[0]);
    }
}
