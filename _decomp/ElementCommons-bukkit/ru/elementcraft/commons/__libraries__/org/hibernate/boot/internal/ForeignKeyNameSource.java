// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.internal;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.ForeignKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.ImplicitForeignKeyNameSource;

public class ForeignKeyNameSource implements ImplicitForeignKeyNameSource
{
    private final List<Identifier> columnNames;
    private final ForeignKey foreignKey;
    private final Table table;
    private final MetadataBuildingContext buildingContext;
    private List<Identifier> referencedColumnNames;
    
    public ForeignKeyNameSource(final ForeignKey foreignKey, final Table table, final MetadataBuildingContext buildingContext) {
        this.foreignKey = foreignKey;
        this.table = table;
        this.buildingContext = buildingContext;
        this.columnNames = this.extractColumnNames(foreignKey.getColumns());
        this.referencedColumnNames = null;
    }
    
    @Override
    public Identifier getTableName() {
        return this.table.getNameIdentifier();
    }
    
    @Override
    public List<Identifier> getColumnNames() {
        return this.columnNames;
    }
    
    @Override
    public Identifier getReferencedTableName() {
        return this.foreignKey.getReferencedTable().getNameIdentifier();
    }
    
    @Override
    public List<Identifier> getReferencedColumnNames() {
        if (this.referencedColumnNames == null) {
            this.referencedColumnNames = this.extractColumnNames(this.foreignKey.getReferencedColumns());
        }
        return this.referencedColumnNames;
    }
    
    @Override
    public Identifier getUserProvidedIdentifier() {
        final String name = this.foreignKey.getName();
        return (name != null) ? Identifier.toIdentifier(name) : null;
    }
    
    @Override
    public MetadataBuildingContext getBuildingContext() {
        return this.buildingContext;
    }
    
    private List<Identifier> extractColumnNames(final List<Column> columns) {
        if (columns == null || columns.isEmpty()) {
            return Collections.emptyList();
        }
        final List<Identifier> columnNames = (List<Identifier>)CollectionHelper.arrayList(columns.size());
        for (final Column column : columns) {
            columnNames.add(column.getNameIdentifier(this.buildingContext));
        }
        return columnNames;
    }
}
