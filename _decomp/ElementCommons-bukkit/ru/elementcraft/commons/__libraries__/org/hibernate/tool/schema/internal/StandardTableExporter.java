// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Exportable;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedNameParser;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Value;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.BasicValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.aggregate.AggregateSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.AggregateColumn;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.CheckConstraint;
import java.util.Collection;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.InitCommand;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedTableName;
import java.util.List;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedName;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.SqlStringGenerationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.Exporter;

public class StandardTableExporter implements Exporter<Table>
{
    protected final Dialect dialect;
    
    public StandardTableExporter(final Dialect dialect) {
        this.dialect = dialect;
    }
    
    @Override
    public String[] getSqlCreateStrings(final Table table, final Metadata metadata, final SqlStringGenerationContext context) {
        final QualifiedName tableName = getTableName(table);
        try {
            final String formattedTableName = context.format(tableName);
            final StringBuilder createTable = new StringBuilder();
            final String viewQuery = table.getViewQuery();
            if (viewQuery != null) {
                createTable.append("create view ").append(formattedTableName).append(" as ").append(viewQuery);
            }
            else {
                final StringBuilder extra = new StringBuilder();
                createTable.append(this.tableCreateString(table.hasPrimaryKey())).append(' ').append(formattedTableName).append(" (");
                boolean isFirst = true;
                for (final Column column : table.getColumns()) {
                    if (isFirst) {
                        isFirst = false;
                    }
                    else {
                        createTable.append(", ");
                    }
                    ColumnDefinitions.appendColumn(createTable, column, table, metadata, this.dialect, context);
                    extra.append(column.getValue().getExtraCreateTableInfo());
                }
                if (table.getRowId() != null) {
                    final String rowIdColumn = this.dialect.getRowIdColumnString(table.getRowId());
                    if (rowIdColumn != null) {
                        createTable.append(", ").append(rowIdColumn);
                    }
                }
                if (table.hasPrimaryKey()) {
                    createTable.append(", ").append(table.getPrimaryKey().sqlConstraintString(this.dialect));
                }
                createTable.append(this.dialect.getUniqueDelegate().getTableCreationUniqueConstraintsFragment(table, context));
                this.applyTableCheck(table, createTable);
                createTable.append(')');
                createTable.append((CharSequence)extra);
                if (table.getComment() != null) {
                    createTable.append(this.dialect.getTableComment(table.getComment()));
                }
                this.applyTableTypeString(createTable);
            }
            final List<String> sqlStrings = new ArrayList<String>();
            sqlStrings.add(createTable.toString());
            this.applyComments(table, formattedTableName, sqlStrings);
            this.applyInitCommands(table, sqlStrings, context);
            return sqlStrings.toArray(StringHelper.EMPTY_STRINGS);
        }
        catch (final Exception e) {
            throw new MappingException("Error creating SQL 'create' commands for table '" + table.getName() + "' [" + e.getMessage(), (Throwable)e);
        }
    }
    
    @Deprecated
    protected void applyComments(final Table table, final QualifiedTableName tableName, final List<String> sqlStrings) {
        this.applyComments(table, tableName.toString(), sqlStrings);
    }
    
    protected void applyComments(final Table table, final String formattedTableName, final List<String> sqlStrings) {
        if (this.dialect.supportsCommentOn()) {
            if (table.getComment() != null && this.dialect.getTableComment("").isEmpty()) {
                sqlStrings.add("comment on table " + formattedTableName + " is '" + table.getComment());
            }
            if (this.dialect.getColumnComment("").isEmpty()) {
                for (Column column : table.getColumns()) {
                    final String columnComment = column.getComment();
                    if (columnComment != null) {
                        sqlStrings.add("comment on column " + formattedTableName + "." + column.getQuotedName(this.dialect) + " is '" + columnComment);
                    }
                }
            }
        }
    }
    
    protected void applyInitCommands(final Table table, final List<String> sqlStrings, final SqlStringGenerationContext context) {
        for (final InitCommand initCommand : table.getInitCommands(context)) {
            Collections.addAll(sqlStrings, initCommand.getInitCommands());
        }
    }
    
    protected void applyTableTypeString(final StringBuilder buf) {
        buf.append(this.dialect.getTableTypeString());
    }
    
    protected void applyTableCheck(final Table table, final StringBuilder buf) {
        if (this.dialect.supportsTableCheck()) {
            for (final CheckConstraint constraint : table.getChecks()) {
                buf.append(",").append(constraint.constraintString());
            }
            final AggregateSupport aggregateSupport = this.dialect.getAggregateSupport();
            if (aggregateSupport != null && aggregateSupport.supportsComponentCheckConstraints()) {
                for (final Column column : table.getColumns()) {
                    if (column instanceof AggregateColumn) {
                        final AggregateColumn aggregateColumn = (AggregateColumn)column;
                        if (this.isArray(aggregateColumn)) {
                            continue;
                        }
                        this.applyAggregateColumnCheck(buf, aggregateColumn);
                    }
                }
            }
        }
    }
    
    private boolean isArray(final AggregateColumn aggregateColumn) {
        final BasicValue value = (BasicValue)aggregateColumn.getValue();
        switch (value.getResolution().getJdbcType().getDefaultSqlTypeCode()) {
            case 2003:
            case 3016:
            case 3017:
            case 3018:
            case 3019: {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    private void applyAggregateColumnCheck(final StringBuilder buf, final AggregateColumn aggregateColumn) {
        final AggregateSupport aggregateSupport = this.dialect.getAggregateSupport();
        final int checkStart = buf.length();
        buf.append(", check (");
        final int start = buf.length();
        this.applyAggregateColumnCheck(buf, "", aggregateColumn, null, aggregateSupport, aggregateColumn.getComponent());
        if (buf.length() == start) {
            buf.setLength();
        }
        else {
            buf.append(')');
        }
    }
    
    private String applyAggregateColumnCheck(final StringBuilder buf, String separator, final AggregateColumn aggregateColumn, final String aggregatePath, final AggregateSupport aggregateSupport, final Value value) {
        if (value instanceof Component) {
            final Component component = (Component)value;
            final AggregateColumn subAggregateColumn = component.getAggregateColumn();
            if (subAggregateColumn != null && !this.isArray(subAggregateColumn)) {
                final String subAggregatePath = subAggregateColumn.getAggregateReadExpressionTemplate(this.dialect).replace("$PlaceHolder$.", "");
                final int checkStart = buf.length();
                if (subAggregateColumn.isNullable()) {
                    buf.append(subAggregatePath);
                    buf.append(" is null or (");
                }
                final int start = buf.length();
                separator = "";
                for (final Property property : component.getProperties()) {
                    separator = this.applyAggregateColumnCheck(buf, separator, subAggregateColumn, subAggregatePath, aggregateSupport, property.getValue());
                }
                if (buf.length() == start) {
                    buf.setLength();
                }
                else if (aggregateColumn.isNullable()) {
                    buf.append(')');
                }
            }
        }
        else {
            for (final Column subColumn : value.getColumns()) {
                final String checkConstraint = getCheckConstraint(subColumn);
                if (!subColumn.isNullable() || checkConstraint != null) {
                    final String subColumnName = subColumn.getQuotedName(this.dialect);
                    final String columnExpression = aggregateSupport.aggregateComponentCustomReadExpression(subColumnName, subColumnName, aggregatePath, subColumnName, aggregateColumn, subColumn);
                    if (!subColumn.isNullable()) {
                        buf.append(separator);
                        buf.append(columnExpression);
                        buf.append(" is not null");
                        separator = " and ";
                    }
                    if (checkConstraint == null) {
                        continue;
                    }
                    if (subColumn.isNullable()) {
                        buf.append(separator);
                        buf.append('(');
                        buf.append(columnExpression);
                        buf.append(" is null");
                        separator = " or ";
                    }
                    buf.append(separator);
                    buf.append(checkConstraint.replace(subColumnName, columnExpression));
                    if (subColumn.isNullable()) {
                        buf.append(')');
                    }
                    separator = " and ";
                }
            }
        }
        return separator;
    }
    
    private static String getCheckConstraint(final Column subColumn) {
        final List<CheckConstraint> checkConstraints = subColumn.getCheckConstraints();
        if (checkConstraints.isEmpty()) {
            return null;
        }
        if (checkConstraints.size() > 1) {
            throw new MappingException("Multiple check constraints not supported for aggregate columns");
        }
        return checkConstraints.get(0).getConstraint();
    }
    
    protected String tableCreateString(final boolean hasPrimaryKey) {
        return hasPrimaryKey ? this.dialect.getCreateTableString() : this.dialect.getCreateMultisetTableString();
    }
    
    @Override
    public String[] getSqlDropStrings(final Table table, final Metadata metadata, final SqlStringGenerationContext context) {
        final StringBuilder dropTable = new StringBuilder();
        if (table.getViewQuery() == null) {
            dropTable.append("drop table ");
        }
        else {
            dropTable.append("drop view ");
        }
        if (this.dialect.supportsIfExistsBeforeTableName()) {
            dropTable.append("if exists ");
        }
        dropTable.append(context.format(getTableName(table))).append(this.dialect.getCascadeConstraintsString());
        if (this.dialect.supportsIfExistsAfterTableName()) {
            dropTable.append(" if exists");
        }
        return new String[] { dropTable.toString() };
    }
    
    private static QualifiedName getTableName(final Table table) {
        return new QualifiedNameParser.NameParts(Identifier.toIdentifier(table.getCatalog(), table.isCatalogQuoted()), Identifier.toIdentifier(table.getSchema(), table.isSchemaQuoted()), table.getNameIdentifier());
    }
}
