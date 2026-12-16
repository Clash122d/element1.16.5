// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.JoinedList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.ImplicitForeignKeyNameSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.internal.ForeignKeyNameSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Namespace;
import java.util.List;

public class DenormalizedTable extends Table
{
    private final Table includedTable;
    private List<Column> reorderedColumns;
    
    public DenormalizedTable(final String contributor, final Namespace namespace, final Identifier physicalTableName, final boolean isAbstract, final Table includedTable) {
        super(contributor, namespace, physicalTableName, isAbstract);
        (this.includedTable = includedTable).setHasDenormalizedTables();
    }
    
    public DenormalizedTable(final String contributor, final Namespace namespace, final Identifier physicalTableName, final String subselectFragment, final boolean isAbstract, final Table includedTable) {
        super(contributor, namespace, physicalTableName, subselectFragment, isAbstract);
        (this.includedTable = includedTable).setHasDenormalizedTables();
    }
    
    public DenormalizedTable(final String contributor, final Namespace namespace, final String subselect, final boolean isAbstract, final Table includedTable) {
        super(contributor, namespace, subselect, isAbstract);
        (this.includedTable = includedTable).setHasDenormalizedTables();
    }
    
    @Override
    public void createForeignKeys(final MetadataBuildingContext context) {
        this.includedTable.createForeignKeys(context);
        for (final ForeignKey foreignKey : this.includedTable.getForeignKeys().values()) {
            final PersistentClass referencedClass = foreignKey.resolveReferencedClass(context.getMetadataCollector());
            if (foreignKey.getReferencedTable() == null) {
                foreignKey.setReferencedTable(referencedClass.getTable());
            }
            final ForeignKey denormalizedForeignKey = this.createDenormalizedForeignKey(foreignKey);
            this.createForeignKey(context.getBuildingOptions().getImplicitNamingStrategy().determineForeignKeyName(new ForeignKeyNameSource(denormalizedForeignKey, this, context)).render(context.getMetadataCollector().getDatabase().getDialect()), foreignKey.getColumns(), foreignKey.getReferencedEntityName(), foreignKey.getKeyDefinition(), foreignKey.getReferencedColumns());
        }
    }
    
    private ForeignKey createDenormalizedForeignKey(final ForeignKey includedTableFk) {
        final ForeignKey denormalizedForeignKey = new ForeignKey();
        denormalizedForeignKey.setReferencedEntityName(includedTableFk.getReferencedEntityName());
        denormalizedForeignKey.setKeyDefinition(includedTableFk.getKeyDefinition());
        denormalizedForeignKey.setReferencedTable(includedTableFk.getReferencedTable());
        denormalizedForeignKey.addReferencedColumns(includedTableFk.getReferencedColumns());
        for (final Column keyColumn : includedTableFk.getColumns()) {
            denormalizedForeignKey.addColumn(keyColumn);
        }
        return denormalizedForeignKey;
    }
    
    @Override
    public Column getColumn(final Column column) {
        final Column superColumn = super.getColumn(column);
        return (superColumn != null) ? superColumn : this.includedTable.getColumn(column);
    }
    
    @Override
    public Column getColumn(final Identifier name) {
        final Column superColumn = super.getColumn(name);
        return (superColumn != null) ? superColumn : this.includedTable.getColumn(name);
    }
    
    @Override
    public Collection<Column> getColumns() {
        if (this.reorderedColumns != null) {
            return this.reorderedColumns;
        }
        return new JoinedList<Column>((List<Column>[])new List[] { new ArrayList(this.includedTable.getColumns()), new ArrayList(super.getColumns()) });
    }
    
    @Override
    public boolean containsColumn(final Column column) {
        return super.containsColumn(column) || this.includedTable.containsColumn(column);
    }
    
    @Override
    public PrimaryKey getPrimaryKey() {
        return this.includedTable.getPrimaryKey();
    }
    
    @Deprecated(forRemoval = true)
    @Override
    public Iterator<UniqueKey> getUniqueKeyIterator() {
        if (!this.includedTable.isPhysicalTable()) {
            for (final UniqueKey uniqueKey : this.includedTable.getUniqueKeys().values()) {
                this.createUniqueKey(uniqueKey.getColumns());
            }
        }
        return this.getUniqueKeys().values().iterator();
    }
    
    public Table getIncludedTable() {
        return this.includedTable;
    }
    
    @Internal
    @Override
    public void reorderColumns(final List<Column> columns) {
        assert this.includedTable.getColumns().size() + super.getColumns().size() == columns.size() && columns.containsAll(this.includedTable.getColumns()) && columns.containsAll(super.getColumns()) && this.reorderedColumns == null;
        this.reorderedColumns = columns;
    }
}
