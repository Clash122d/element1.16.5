// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.AnnotationException;
import java.util.Collections;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Join;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import java.util.List;

public class AnnotatedColumns
{
    private final List<AnnotatedColumn> columns;
    private Table table;
    private PropertyHolder propertyHolder;
    private String propertyName;
    private Map<String, Join> joins;
    private MetadataBuildingContext buildingContext;
    
    public AnnotatedColumns() {
        this.columns = new ArrayList<AnnotatedColumn>();
        this.joins = Collections.emptyMap();
    }
    
    public List<AnnotatedColumn> getColumns() {
        return Collections.unmodifiableList((List<? extends AnnotatedColumn>)this.columns);
    }
    
    public PropertyHolder getPropertyHolder() {
        return this.propertyHolder;
    }
    
    public void setPropertyHolder(final PropertyHolder propertyHolder) {
        this.propertyHolder = propertyHolder;
    }
    
    public String getPropertyName() {
        return this.propertyName;
    }
    
    public void setPropertyName(final String propertyName) {
        this.propertyName = propertyName;
    }
    
    public void setBuildingContext(final MetadataBuildingContext buildingContext) {
        this.buildingContext = buildingContext;
    }
    
    public MetadataBuildingContext getBuildingContext() {
        return this.buildingContext;
    }
    
    public void setJoins(final Map<String, Join> joins) {
        this.joins = joins;
    }
    
    public Join getJoin() {
        final AnnotatedColumn firstColumn = this.columns.get(0);
        final String explicitTableName = firstColumn.getExplicitTableName();
        Join join = this.joins.get(explicitTableName);
        if (join == null) {
            final String physicalTableName = this.getBuildingContext().getMetadataCollector().getPhysicalTableName(explicitTableName);
            if (physicalTableName != null) {
                join = this.joins.get(physicalTableName);
            }
        }
        if (join == null) {
            throw new AnnotationException("Secondary table '" + explicitTableName + "' for property '" + this.getPropertyHolder().getClassName() + "' is not declared (use '@SecondaryTable' to declare the secondary table)");
        }
        return join;
    }
    
    public boolean isSecondary() {
        final AnnotatedColumn firstColumn = this.columns.get(0);
        final String explicitTableName = firstColumn.getExplicitTableName();
        return StringHelper.isNotEmpty(explicitTableName) && !this.getPropertyHolder().getTable().getName().equals(explicitTableName);
    }
    
    public Table getTable() {
        if (this.table != null) {
            return this.table;
        }
        return this.isSecondary() ? this.getJoin().getTable() : this.getPropertyHolder().getTable();
    }
    
    public void setTable(final Table table) {
        this.table = table;
    }
    
    @Deprecated
    void setTableInternal(final Table table) {
        this.table = table;
    }
    
    public void addColumn(final AnnotatedColumn child) {
        this.columns.add(child);
    }
    
    public void checkPropertyConsistency() {
        if (this.columns.size() > 1) {
            for (int currentIndex = 1; currentIndex < this.columns.size(); ++currentIndex) {
                final AnnotatedColumn current = this.columns.get(currentIndex);
                final AnnotatedColumn previous = this.columns.get(currentIndex - 1);
                if (!current.isFormula() && !previous.isFormula()) {
                    if (current.isNullable() != previous.isNullable()) {
                        throw new AnnotationException("Column mappings for property '" + this.propertyName + "' mix nullable with 'not null'");
                    }
                    if (current.isInsertable() != previous.isInsertable()) {
                        throw new AnnotationException("Column mappings for property '" + this.propertyName + "' mix insertable with 'insertable=false'");
                    }
                    if (current.isUpdatable() != previous.isUpdatable()) {
                        throw new AnnotationException("Column mappings for property '" + this.propertyName + "' mix updatable with 'updatable=false'");
                    }
                    if (!current.getExplicitTableName().equals(previous.getExplicitTableName())) {
                        throw new AnnotationException("Column mappings for property '" + this.propertyName + "' mix distinct secondary tables");
                    }
                }
            }
        }
    }
}
