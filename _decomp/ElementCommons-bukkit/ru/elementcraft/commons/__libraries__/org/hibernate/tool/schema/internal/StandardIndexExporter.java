// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Exportable;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import java.util.Iterator;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Selectable;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedTableName;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedName;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedNameImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.SqlStringGenerationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Index;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.Exporter;

public class StandardIndexExporter implements Exporter<Index>
{
    private final Dialect dialect;
    
    public StandardIndexExporter(final Dialect dialect) {
        this.dialect = dialect;
    }
    
    protected Dialect getDialect() {
        return this.dialect;
    }
    
    @Override
    public String[] getSqlCreateStrings(final Index index, final Metadata metadata, final SqlStringGenerationContext context) {
        final StringBuilder createIndex = new StringBuilder().append(this.dialect.getCreateIndexString(index.isUnique())).append(" ").append(this.indexName(index, context, metadata)).append(" on ").append(context.format(index.getTable().getQualifiedTableName())).append(" (");
        this.appendColumnList(index, createIndex);
        createIndex.append(")");
        return new String[] { createIndex.toString() };
    }
    
    private String indexName(final Index index, final SqlStringGenerationContext context, final Metadata metadata) {
        if (this.dialect.qualifyIndexName()) {
            final QualifiedTableName qualifiedTableName = index.getTable().getQualifiedTableName();
            return context.format(new QualifiedNameImpl(qualifiedTableName.getCatalogName(), qualifiedTableName.getSchemaName(), metadata.getDatabase().getJdbcEnvironment().getIdentifierHelper().toIdentifier(index.getQuotedName(this.dialect))));
        }
        return index.getName();
    }
    
    private void appendColumnList(final Index index, final StringBuilder createIndex) {
        boolean first = true;
        final Map<Selectable, String> columnOrderMap = index.getSelectableOrderMap();
        for (final Selectable column : index.getSelectables()) {
            if (first) {
                first = false;
            }
            else {
                createIndex.append(", ");
            }
            createIndex.append(column.getText(this.dialect));
            if (columnOrderMap.containsKey(column)) {
                createIndex.append(" ").append(columnOrderMap.get(column));
            }
        }
    }
    
    @Override
    public String[] getSqlDropStrings(final Index index, final Metadata metadata, final SqlStringGenerationContext context) {
        if (!this.dialect.dropConstraints()) {
            return StandardIndexExporter.NO_COMMANDS;
        }
        final String tableName = context.format(index.getTable().getQualifiedTableName());
        final String indexNameForCreation = this.dialect.qualifyIndexName() ? StringHelper.qualify(tableName, index.getName()) : index.getName();
        return new String[] { "drop index " + indexNameForCreation };
    }
}
