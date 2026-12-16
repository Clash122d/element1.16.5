// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Index;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.UniqueKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.AnnotationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import java.util.Iterator;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Selectable;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SecondPass;

public class IndexOrUniqueKeySecondPass implements SecondPass
{
    private Table table;
    private final String indexName;
    private final String[] columns;
    private final MetadataBuildingContext buildingContext;
    private final AnnotatedColumn column;
    private final boolean unique;
    
    public IndexOrUniqueKeySecondPass(final Table table, final String indexName, final String[] columns, final MetadataBuildingContext buildingContext) {
        this.table = table;
        this.indexName = indexName;
        this.columns = columns;
        this.buildingContext = buildingContext;
        this.column = null;
        this.unique = false;
    }
    
    public IndexOrUniqueKeySecondPass(final String indexName, final AnnotatedColumn column, final MetadataBuildingContext buildingContext, final boolean unique) {
        this.indexName = indexName;
        this.column = column;
        this.columns = null;
        this.buildingContext = buildingContext;
        this.unique = unique;
    }
    
    @Override
    public void doSecondPass(final Map<String, PersistentClass> persistentClasses) throws MappingException {
        if (this.columns != null) {
            for (final String columnName : this.columns) {
                this.addConstraintToColumn(columnName);
            }
        }
        if (this.column != null) {
            this.table = this.column.getParent().getTable();
            final PropertyHolder propertyHolder = this.column.getParent().getPropertyHolder();
            final String entityName = propertyHolder.isComponent() ? propertyHolder.getPersistentClass().getEntityName() : propertyHolder.getEntityName();
            final PersistentClass persistentClass = persistentClasses.get(entityName);
            final Property property = persistentClass.getProperty(this.column.getParent().getPropertyName());
            if (property.getValue() instanceof Component) {
                final Component component = (Component)property.getValue();
                final List<Column> columns = new ArrayList<Column>();
                for (final Selectable selectable : component.getSelectables()) {
                    if (selectable instanceof Column) {
                        columns.add((Column)selectable);
                    }
                }
                this.addConstraintToColumns(columns);
            }
            else {
                this.addConstraintToColumn(this.buildingContext.getMetadataCollector().getLogicalColumnName(this.table, this.column.getMappingColumn().getQuotedName()));
            }
        }
    }
    
    private void addConstraintToColumn(final String columnName) {
        final Column column = this.table.getColumn(this.buildingContext.getMetadataCollector(), columnName);
        if (column == null) {
            throw new AnnotationException("Table '" + this.table.getName() + "' has no column named '" + columnName + "' matching the column specified in '@Index'");
        }
        if (this.unique) {
            this.table.getOrCreateUniqueKey(this.indexName).addColumn(column);
        }
        else {
            this.table.getOrCreateIndex(this.indexName).addColumn(column);
        }
    }
    
    private void addConstraintToColumns(final List<Column> columns) {
        if (this.unique) {
            final UniqueKey uniqueKey = this.table.getOrCreateUniqueKey(this.indexName);
            for (final Column column : columns) {
                uniqueKey.addColumn(column);
            }
        }
        else {
            final Index index = this.table.getOrCreateIndex(this.indexName);
            for (final Column column : columns) {
                index.addColumn(column);
            }
        }
    }
}
