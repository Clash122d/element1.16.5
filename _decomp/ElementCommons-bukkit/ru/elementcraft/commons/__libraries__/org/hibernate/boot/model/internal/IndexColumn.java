// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Join;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.PropertyData;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.ListIndexBase;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.OrderColumn;

public class IndexColumn extends AnnotatedColumn
{
    private int base;
    
    public IndexColumn() {
        this.setLength(0L);
        this.setPrecision(0);
        this.setScale(0);
    }
    
    public static IndexColumn fromAnnotations(final OrderColumn orderColumn, final ru.elementcraft.commons.__libraries__.org.hibernate.annotations.IndexColumn indexColumn, final ListIndexBase listIndexBase, final PropertyHolder propertyHolder, final PropertyData inferredData, final Map<String, Join> secondaryTables, final MetadataBuildingContext context) {
        IndexColumn column;
        if (orderColumn != null) {
            column = buildColumnFromAnnotation(orderColumn, propertyHolder, inferredData, secondaryTables, context);
        }
        else if (indexColumn != null) {
            column = buildColumnFromAnnotation(indexColumn, propertyHolder, inferredData, context);
            column.setBase(indexColumn.base());
        }
        else {
            column = new IndexColumn();
            column.setLogicalColumnName(inferredData.getPropertyName() + "_ORDER");
            column.setImplicit(true);
            createParent(propertyHolder, secondaryTables, column, context);
            column.bind();
        }
        if (listIndexBase != null) {
            column.setBase(listIndexBase.value());
        }
        return column;
    }
    
    private static void createParent(final PropertyHolder propertyHolder, final Map<String, Join> secondaryTables, final IndexColumn column, final MetadataBuildingContext context) {
        final AnnotatedColumns parent = new AnnotatedColumns();
        parent.setPropertyHolder(propertyHolder);
        parent.setJoins(secondaryTables);
        parent.setBuildingContext(context);
        column.setParent(parent);
    }
    
    public int getBase() {
        return this.base;
    }
    
    public void setBase(final int base) {
        this.base = base;
    }
    
    public static IndexColumn buildColumnFromAnnotation(final OrderColumn orderColumn, final PropertyHolder propertyHolder, final PropertyData inferredData, final Map<String, Join> secondaryTables, final MetadataBuildingContext context) {
        if (orderColumn != null) {
            final String sqlType = StringHelper.nullIfEmpty(orderColumn.columnDefinition());
            final String name = orderColumn.name().isEmpty() ? (inferredData.getPropertyName() + "_ORDER") : orderColumn.name();
            final IndexColumn column = new IndexColumn();
            column.setLogicalColumnName(name);
            column.setSqlType(sqlType);
            column.setNullable(orderColumn.nullable());
            column.setInsertable(orderColumn.insertable());
            column.setUpdatable(orderColumn.updatable());
            createParent(propertyHolder, secondaryTables, column, context);
            column.bind();
            return column;
        }
        final IndexColumn column2 = new IndexColumn();
        column2.setImplicit(true);
        createParent(propertyHolder, secondaryTables, column2, context);
        column2.bind();
        return column2;
    }
    
    public static IndexColumn buildColumnFromAnnotation(final ru.elementcraft.commons.__libraries__.org.hibernate.annotations.IndexColumn indexColumn, final PropertyHolder propertyHolder, final PropertyData inferredData, final MetadataBuildingContext context) {
        if (indexColumn != null) {
            final String sqlType = StringHelper.nullIfEmpty(indexColumn.columnDefinition());
            final String name = indexColumn.name().isEmpty() ? inferredData.getPropertyName() : indexColumn.name();
            final IndexColumn column = new IndexColumn();
            column.setLogicalColumnName(name);
            column.setSqlType(sqlType);
            column.setNullable(indexColumn.nullable());
            column.setBase(indexColumn.base());
            createParent(propertyHolder, null, column, context);
            column.bind();
            return column;
        }
        final IndexColumn column2 = new IndexColumn();
        column2.setImplicit(true);
        createParent(propertyHolder, null, column2, context);
        column2.bind();
        return column2;
    }
}
