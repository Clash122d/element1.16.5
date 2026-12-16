// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.SqlStringGenerationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;

public class PrimaryKey extends Constraint
{
    private static final Logger log;
    private UniqueKey orderingUniqueKey;
    private int[] originalOrder;
    
    public PrimaryKey(final Table table) {
        this.orderingUniqueKey = null;
        this.setTable(table);
    }
    
    @Override
    public void addColumn(final Column column) {
        for (final Column next : this.getTable().getColumns()) {
            if (next.getCanonicalName().equals(column.getCanonicalName())) {
                next.setNullable(false);
                if (!PrimaryKey.log.isDebugEnabled()) {
                    continue;
                }
                PrimaryKey.log.debugf("Forcing column [%s] to be non-null as it is part of the primary key for table [%s]", column.getCanonicalName(), this.getTableNameForLogging(column));
            }
        }
        super.addColumn(column);
    }
    
    protected String getTableNameForLogging(final Column column) {
        if (this.getTable() != null) {
            if (this.getTable().getNameIdentifier() != null) {
                return this.getTable().getNameIdentifier().getCanonicalName();
            }
            return "<unknown>";
        }
        else {
            if (column.getValue() != null && column.getValue().getTable() != null) {
                return column.getValue().getTable().getNameIdentifier().getCanonicalName();
            }
            return "<unknown>";
        }
    }
    
    public String sqlConstraintString(final Dialect dialect) {
        final StringBuilder buf = new StringBuilder();
        if (this.orderingUniqueKey != null && this.orderingUniqueKey.isNameExplicit()) {
            buf.append("constraint ").append(this.orderingUniqueKey.getName()).append(' ');
        }
        buf.append("primary key (");
        boolean first = true;
        for (final Column column : this.getColumns()) {
            if (first) {
                first = false;
            }
            else {
                buf.append(", ");
            }
            buf.append(column.getQuotedName(dialect));
        }
        return buf.append(')').toString();
    }
    
    @Deprecated(since = "6.2", forRemoval = true)
    @Override
    public String sqlConstraintString(final SqlStringGenerationContext context, final String constraintName, final String defaultCatalog, final String defaultSchema) {
        final Dialect dialect = context.getDialect();
        final StringBuilder buf = new StringBuilder();
        buf.append(dialect.getAddPrimaryKeyConstraintString(constraintName)).append('(');
        boolean first = true;
        for (final Column column : this.getColumns()) {
            if (first) {
                first = false;
            }
            else {
                buf.append(", ");
            }
            buf.append(column.getQuotedName(dialect));
        }
        return buf.append(')').toString();
    }
    
    @Deprecated(forRemoval = true)
    @Override
    public String generatedConstraintNamePrefix() {
        return "PK_";
    }
    
    @Override
    public String getExportIdentifier() {
        return StringHelper.qualify(this.getTable().getExportIdentifier(), "PK-" + this.getName());
    }
    
    public List<Column> getColumnsInOriginalOrder() {
        if (this.originalOrder == null) {
            return this.getColumns();
        }
        final List<Column> columns = this.getColumns();
        final Column[] columnsInOriginalOrder = new Column[columns.size()];
        for (int i = 0; i < columnsInOriginalOrder.length; ++i) {
            columnsInOriginalOrder[this.originalOrder[i]] = columns.get(i);
        }
        return Arrays.asList(columnsInOriginalOrder);
    }
    
    public void setOrderingUniqueKey(final UniqueKey uniqueKey) {
        this.orderingUniqueKey = uniqueKey;
    }
    
    public UniqueKey getOrderingUniqueKey() {
        return this.orderingUniqueKey;
    }
    
    @Internal
    public void reorderColumns(final List<Column> reorderedColumns) {
        if (this.originalOrder != null) {
            assert this.getColumns().equals(reorderedColumns);
        }
        else {
            assert this.getColumns().size() == reorderedColumns.size() && this.getColumns().containsAll(reorderedColumns);
            final List<Column> columns = this.getColumns();
            this.originalOrder = new int[columns.size()];
            final List<Column> newColumns = (this.getOrderingUniqueKey() != null) ? this.getOrderingUniqueKey().getColumns() : reorderedColumns;
            for (int i = 0; i < newColumns.size(); ++i) {
                final Column reorderedColumn = newColumns.get(i);
                this.originalOrder[i] = columns.indexOf(reorderedColumn);
            }
            columns.clear();
            columns.addAll(newColumns);
        }
    }
    
    @Internal
    public int[] getOriginalOrder() {
        return this.originalOrder;
    }
    
    static {
        log = Logger.getLogger(PrimaryKey.class);
    }
}
