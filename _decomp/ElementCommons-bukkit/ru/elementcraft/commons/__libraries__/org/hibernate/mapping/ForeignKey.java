// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.SqlStringGenerationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.OnDeleteAction;

public class ForeignKey extends Constraint
{
    private Table referencedTable;
    private String referencedEntityName;
    private String keyDefinition;
    private OnDeleteAction onDeleteAction;
    private final List<Column> referencedColumns;
    private boolean creationEnabled;
    
    public ForeignKey() {
        this.referencedColumns = new ArrayList<Column>();
        this.creationEnabled = true;
    }
    
    @Override
    public String getExportIdentifier() {
        return StringHelper.qualify(this.getTable().getExportIdentifier(), "FK-" + this.getName());
    }
    
    public void disableCreation() {
        this.creationEnabled = false;
    }
    
    public boolean isCreationEnabled() {
        return this.creationEnabled;
    }
    
    @Override
    public void setName(final String name) {
        super.setName(name);
        if ("none".equals(name)) {
            this.disableCreation();
        }
    }
    
    @Deprecated(since = "6.2", forRemoval = true)
    @Override
    public String sqlConstraintString(final SqlStringGenerationContext context, final String constraintName, final String defaultCatalog, final String defaultSchema) {
        final Dialect dialect = context.getDialect();
        final String[] columnNames = new String[this.getColumnSpan()];
        final String[] referencedColumnNames = new String[this.getColumnSpan()];
        final List<Column> referencedColumns = this.isReferenceToPrimaryKey() ? this.referencedTable.getPrimaryKey().getColumns() : this.referencedColumns;
        final List<Column> columns = this.getColumns();
        for (int i = 0; i < referencedColumns.size() && i < columns.size(); ++i) {
            columnNames[i] = columns.get(i).getQuotedName(dialect);
            referencedColumnNames[i] = referencedColumns.get(i).getQuotedName(dialect);
        }
        final String result = (this.keyDefinition != null) ? dialect.getAddForeignKeyConstraintString(constraintName, this.keyDefinition) : dialect.getAddForeignKeyConstraintString(constraintName, columnNames, this.referencedTable.getQualifiedName(context), referencedColumnNames, this.isReferenceToPrimaryKey());
        return (this.onDeleteAction != null && this.onDeleteAction != OnDeleteAction.NO_ACTION && dialect.supportsCascadeDelete()) ? (result + " on delete " + this.onDeleteAction.toSqlString()) : result;
    }
    
    public Table getReferencedTable() {
        return this.referencedTable;
    }
    
    private void appendColumns(final StringBuilder buf, final Iterator<Column> columns) {
        while (columns.hasNext()) {
            final Column column = columns.next();
            buf.append(column.getName());
            if (columns.hasNext()) {
                buf.append(",");
            }
        }
    }
    
    public void setReferencedTable(final Table referencedTable) throws MappingException {
        this.referencedTable = referencedTable;
    }
    
    public void alignColumns() {
        if (this.isReferenceToPrimaryKey()) {
            final int columnSpan = this.getColumnSpan();
            final PrimaryKey primaryKey = this.referencedTable.getPrimaryKey();
            if (primaryKey.getColumnSpan() != columnSpan) {
                final StringBuilder sb = new StringBuilder();
                sb.append("Foreign key (").append(this.getName()).append(":").append(this.getTable().getName()).append(" [");
                this.appendColumns(sb, this.getColumns().iterator());
                sb.append("])").append(") must have same number of columns as the referenced primary key (").append(this.referencedTable.getName()).append(" [");
                this.appendColumns(sb, primaryKey.getColumns().iterator());
                sb.append("])");
                throw new MappingException(sb.toString());
            }
            for (int i = 0; i < columnSpan; ++i) {
                final Column referencedColumn = primaryKey.getColumn(i);
                final Column referencingColumn = this.getColumn(i);
                referencingColumn.setLength(referencedColumn.getLength());
                referencingColumn.setScale(referencedColumn.getScale());
                referencingColumn.setPrecision(referencedColumn.getPrecision());
                referencingColumn.setArrayLength(referencedColumn.getArrayLength());
            }
        }
    }
    
    public String getReferencedEntityName() {
        return this.referencedEntityName;
    }
    
    public void setReferencedEntityName(final String referencedEntityName) {
        this.referencedEntityName = referencedEntityName;
    }
    
    public String getKeyDefinition() {
        return this.keyDefinition;
    }
    
    public void setKeyDefinition(final String keyDefinition) {
        this.keyDefinition = keyDefinition;
    }
    
    public void setOnDeleteAction(final OnDeleteAction onDeleteAction) {
        this.onDeleteAction = onDeleteAction;
    }
    
    public OnDeleteAction getOnDeleteAction() {
        return this.onDeleteAction;
    }
    
    @Deprecated(since = "6.2")
    public boolean isCascadeDeleteEnabled() {
        return this.onDeleteAction == OnDeleteAction.CASCADE;
    }
    
    @Deprecated(since = "6.2")
    public void setCascadeDeleteEnabled(final boolean cascadeDeleteEnabled) {
        this.onDeleteAction = (cascadeDeleteEnabled ? OnDeleteAction.CASCADE : OnDeleteAction.NO_ACTION);
    }
    
    public boolean isPhysicalConstraint() {
        return this.referencedTable.isPhysicalTable() && this.getTable().isPhysicalTable() && !this.referencedTable.hasDenormalizedTables();
    }
    
    public List<Column> getReferencedColumns() {
        return this.referencedColumns;
    }
    
    public boolean isReferenceToPrimaryKey() {
        return this.referencedColumns.isEmpty();
    }
    
    public void addReferencedColumns(final List<Column> referencedColumns) {
        for (final Column referencedColumn : referencedColumns) {
            this.addReferencedColumn(referencedColumn);
        }
    }
    
    private void addReferencedColumn(final Column column) {
        if (!this.referencedColumns.contains(column)) {
            this.referencedColumns.add(column);
        }
    }
    
    @Override
    public String toString() {
        if (!this.isReferenceToPrimaryKey()) {
            return this.getClass().getSimpleName() + "(" + this.getTable().getName() + this.getColumns() + " ref-columns:(" + this.getReferencedColumns() + ") as " + this.getName();
        }
        return super.toString();
    }
    
    @Deprecated(forRemoval = true)
    @Override
    public String generatedConstraintNamePrefix() {
        return "FK_";
    }
    
    @Internal
    public PersistentClass resolveReferencedClass(final Metadata metadata) {
        final String referencedEntityName = this.getReferencedEntityName();
        if (referencedEntityName == null) {
            throw new MappingException("An association from the table '" + this.getTable().getName() + "' does not specify the referenced entity");
        }
        final PersistentClass referencedClass = metadata.getEntityBinding(referencedEntityName);
        if (referencedClass == null) {
            throw new MappingException("An association from the table '" + this.getTable().getName() + "' refers to an unmapped class '" + referencedEntityName);
        }
        return referencedClass;
    }
}
