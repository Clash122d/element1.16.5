// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

import java.util.Objects;
import java.util.Iterator;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.ForeignKeyDirection;

public class OneToOne extends ToOne
{
    private boolean constrained;
    private ForeignKeyDirection foreignKeyType;
    private KeyValue identifier;
    private String propertyName;
    private final String entityName;
    private String mappedByProperty;
    
    public OneToOne(final MetadataBuildingContext buildingContext, final Table table, final PersistentClass owner) throws MappingException {
        super(buildingContext, table);
        this.identifier = owner.getKey();
        this.entityName = owner.getEntityName();
    }
    
    private OneToOne(final OneToOne original) {
        super(original);
        this.constrained = original.constrained;
        this.foreignKeyType = original.foreignKeyType;
        this.identifier = ((original.identifier == null) ? null : ((KeyValue)original.identifier.copy()));
        this.propertyName = original.propertyName;
        this.entityName = original.entityName;
        this.mappedByProperty = original.mappedByProperty;
    }
    
    @Override
    public OneToOne copy() {
        return new OneToOne(this);
    }
    
    @Override
    public String getPropertyName() {
        return this.propertyName;
    }
    
    @Override
    public void setPropertyName(final String propertyName) {
        this.propertyName = ((propertyName == null) ? null : propertyName.intern());
    }
    
    public String getEntityName() {
        return this.entityName;
    }
    
    @Override
    public Type getType() throws MappingException {
        if (this.getColumnSpan() > 0) {
            return MappingHelper.specialOneToOne(this.getReferencedEntityName(), this.getForeignKeyType(), this.isReferenceToPrimaryKey(), this.getReferencedPropertyName(), this.isLazy(), this.isUnwrapProxy(), this.getEntityName(), this.getPropertyName(), this.isConstrained(), this.getBuildingContext());
        }
        return MappingHelper.oneToOne(this.getReferencedEntityName(), this.getForeignKeyType(), this.isReferenceToPrimaryKey(), this.getReferencedPropertyName(), this.isLazy(), this.isUnwrapProxy(), this.entityName, this.propertyName, this.isConstrained(), this.getBuildingContext());
    }
    
    @Override
    public void createUniqueKey(final MetadataBuildingContext context) {
        if (!this.hasFormula() && this.getColumnSpan() > 0) {
            this.getTable().createUniqueKey(this.getConstraintColumns(), context);
        }
    }
    
    @Override
    public List<Selectable> getVirtualSelectables() {
        List<Selectable> selectables = super.getVirtualSelectables();
        if (selectables.isEmpty()) {
            selectables = this.identifier.getSelectables();
        }
        return selectables;
    }
    
    @Override
    public List<Column> getConstraintColumns() {
        List<Column> columns = super.getColumns();
        if (columns.isEmpty()) {
            columns = this.identifier.getColumns();
        }
        return columns;
    }
    
    @Deprecated(forRemoval = true, since = "6.3")
    @Override
    public Iterator<Selectable> getConstraintColumnIterator() {
        return this.identifier.getSelectables().iterator();
    }
    
    @Override
    public boolean isConstrained() {
        return this.constrained;
    }
    
    public ForeignKeyDirection getForeignKeyType() {
        return this.foreignKeyType;
    }
    
    public KeyValue getIdentifier() {
        return this.identifier;
    }
    
    public void setConstrained(final boolean constrained) {
        this.constrained = constrained;
    }
    
    public void setForeignKeyType(final ForeignKeyDirection foreignKeyType) {
        this.foreignKeyType = foreignKeyType;
    }
    
    public void setIdentifier(final KeyValue identifier) {
        this.identifier = identifier;
    }
    
    @Override
    public boolean isNullable() {
        return !this.constrained;
    }
    
    @Override
    public Object accept(final ValueVisitor visitor) {
        return visitor.accept(this);
    }
    
    @Override
    public boolean isSame(final ToOne other) {
        return other instanceof OneToOne && this.isSame((OneToOne)other);
    }
    
    public boolean isSame(final OneToOne other) {
        return super.isSame(other) && Objects.equals(this.foreignKeyType, other.foreignKeyType) && SimpleValue.isSame(this.identifier, other.identifier) && Objects.equals(this.propertyName, other.propertyName) && Objects.equals(this.entityName, other.entityName) && this.constrained == other.constrained;
    }
    
    public String getMappedByProperty() {
        return this.mappedByProperty;
    }
    
    public void setMappedByProperty(final String mappedByProperty) {
        this.mappedByProperty = mappedByProperty;
    }
}
