// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Exportable;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import java.util.Locale;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.OnDeleteAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.SqlStringGenerationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.ForeignKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.Exporter;

public class StandardForeignKeyExporter implements Exporter<ForeignKey>
{
    private static final String COLUMN_MISMATCH_MSG = "Number of referencing columns [%s] did not match number of referenced columns [%s] in foreign-key [%s] from [%s] to [%s]";
    private final Dialect dialect;
    
    public StandardForeignKeyExporter(final Dialect dialect) {
        this.dialect = dialect;
    }
    
    @Override
    public String[] getSqlCreateStrings(final ForeignKey foreignKey, final Metadata metadata, final SqlStringGenerationContext context) {
        if (!this.dialect.hasAlterTable()) {
            return StandardForeignKeyExporter.NO_COMMANDS;
        }
        if (!foreignKey.isCreationEnabled()) {
            return StandardForeignKeyExporter.NO_COMMANDS;
        }
        if (!foreignKey.isPhysicalConstraint()) {
            return StandardForeignKeyExporter.NO_COMMANDS;
        }
        final int numberOfColumns = foreignKey.getColumnSpan();
        final String[] columnNames = new String[numberOfColumns];
        final String[] targetColumnNames = new String[numberOfColumns];
        final List<Column> targetColumns = getTargetColumns(foreignKey, numberOfColumns);
        final List<Column> columns = foreignKey.getColumns();
        for (int i = 0; i < columns.size() && i < targetColumns.size(); ++i) {
            columnNames[i] = columns.get(i).getQuotedName(this.dialect);
            targetColumnNames[i] = targetColumns.get(i).getQuotedName(this.dialect);
        }
        final String sourceTableName = context.format(foreignKey.getTable().getQualifiedTableName());
        final String targetTableName = context.format(foreignKey.getReferencedTable().getQualifiedTableName());
        final StringBuilder buffer = new StringBuilder(this.dialect.getAlterTableString(sourceTableName)).append((foreignKey.getKeyDefinition() != null) ? this.dialect.getAddForeignKeyConstraintString(foreignKey.getName(), foreignKey.getKeyDefinition()) : this.dialect.getAddForeignKeyConstraintString(foreignKey.getName(), columnNames, targetTableName, targetColumnNames, foreignKey.isReferenceToPrimaryKey()));
        if (this.dialect.supportsCascadeDelete()) {
            final OnDeleteAction onDeleteAction = foreignKey.getOnDeleteAction();
            if (onDeleteAction != null && onDeleteAction != OnDeleteAction.NO_ACTION) {
                buffer.append(" on delete ").append(onDeleteAction.toSqlString());
            }
        }
        return new String[] { buffer.toString() };
    }
    
    private static List<Column> getTargetColumns(final ForeignKey foreignKey, final int numberOfColumns) {
        if (foreignKey.isReferenceToPrimaryKey()) {
            if (numberOfColumns != foreignKey.getReferencedTable().getPrimaryKey().getColumnSpan()) {
                throw new AssertionFailure(String.format(Locale.ENGLISH, "Number of referencing columns [%s] did not match number of referenced columns [%s] in foreign-key [%s] from [%s] to [%s]", numberOfColumns, foreignKey.getReferencedTable().getPrimaryKey().getColumnSpan(), foreignKey.getName(), foreignKey.getTable().getName(), foreignKey.getReferencedTable().getName()));
            }
            return foreignKey.getReferencedTable().getPrimaryKey().getColumns();
        }
        else {
            if (numberOfColumns != foreignKey.getReferencedColumns().size()) {
                throw new AssertionFailure(String.format(Locale.ENGLISH, "Number of referencing columns [%s] did not match number of referenced columns [%s] in foreign-key [%s] from [%s] to [%s]", numberOfColumns, foreignKey.getReferencedColumns().size(), foreignKey.getName(), foreignKey.getTable().getName(), foreignKey.getReferencedTable().getName()));
            }
            return foreignKey.getReferencedColumns();
        }
    }
    
    @Override
    public String[] getSqlDropStrings(final ForeignKey foreignKey, final Metadata metadata, final SqlStringGenerationContext context) {
        if (!this.dialect.hasAlterTable()) {
            return StandardForeignKeyExporter.NO_COMMANDS;
        }
        if (!foreignKey.isCreationEnabled()) {
            return StandardForeignKeyExporter.NO_COMMANDS;
        }
        if (!foreignKey.isPhysicalConstraint()) {
            return StandardForeignKeyExporter.NO_COMMANDS;
        }
        final String sourceTableName = context.format(foreignKey.getTable().getQualifiedTableName());
        return new String[] { this.getSqlDropStrings(sourceTableName, foreignKey, this.dialect) };
    }
    
    private String getSqlDropStrings(final String tableName, final ForeignKey foreignKey, final Dialect dialect) {
        final StringBuilder buf = new StringBuilder(dialect.getAlterTableString(tableName));
        buf.append(" ").append(dialect.getDropForeignKeyString()).append(" ");
        if (dialect.supportsIfExistsBeforeConstraintName()) {
            buf.append("if exists ");
        }
        buf.append(dialect.quote(foreignKey.getName()));
        if (dialect.supportsIfExistsAfterConstraintName()) {
            buf.append(" if exists");
        }
        return buf.toString();
    }
}
