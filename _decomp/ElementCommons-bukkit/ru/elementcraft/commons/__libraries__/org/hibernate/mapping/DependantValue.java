// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;

public class DependantValue extends SimpleValue implements Resolvable, SortableValue
{
    private final KeyValue wrappedValue;
    private boolean nullable;
    private boolean updateable;
    private boolean sorted;
    
    public DependantValue(final MetadataBuildingContext buildingContext, final Table table, final KeyValue prototype) {
        super(buildingContext, table);
        this.wrappedValue = prototype;
    }
    
    private DependantValue(final DependantValue original) {
        super(original);
        this.wrappedValue = (KeyValue)original.wrappedValue.copy();
        this.nullable = original.nullable;
        this.updateable = original.updateable;
        this.sorted = original.sorted;
    }
    
    @Override
    public DependantValue copy() {
        return new DependantValue(this);
    }
    
    public KeyValue getWrappedValue() {
        return this.wrappedValue;
    }
    
    @Override
    public Type getType() throws MappingException {
        return this.wrappedValue.getType();
    }
    
    @Override
    public void setTypeUsingReflection(final String className, final String propertyName) {
    }
    
    @Override
    public Object accept(final ValueVisitor visitor) {
        return visitor.accept(this);
    }
    
    @Override
    public boolean isNullable() {
        return this.nullable;
    }
    
    public void setNullable(final boolean nullable) {
        this.nullable = nullable;
    }
    
    @Override
    public boolean isUpdateable() {
        return this.updateable;
    }
    
    public void setUpdateable(final boolean updateable) {
        this.updateable = updateable;
    }
    
    @Override
    public boolean isSame(final SimpleValue other) {
        return other instanceof DependantValue && this.isSame((DependantValue)other);
    }
    
    public boolean isSame(final DependantValue other) {
        return super.isSame(other) && SimpleValue.isSame(this.wrappedValue, other.wrappedValue);
    }
    
    @Override
    public boolean resolve(final MetadataBuildingContext buildingContext) {
        this.resolve();
        return true;
    }
    
    @Override
    public BasicValue.Resolution<?> resolve() {
        if (this.wrappedValue instanceof BasicValue) {
            return ((BasicValue)this.wrappedValue).resolve();
        }
        throw new UnsupportedOperationException("Trying to resolve the wrapped value but it is non a BasicValue");
    }
    
    @Override
    public boolean isSorted() {
        return this.sorted;
    }
    
    public void setSorted(final boolean sorted) {
        this.sorted = sorted;
    }
    
    @Override
    public int[] sortProperties() {
        if (!this.sorted) {
            this.sorted = true;
            if (this.wrappedValue instanceof SortableValue) {
                final int[] originalOrder = ((SortableValue)this.wrappedValue).sortProperties();
                if (originalOrder != null) {
                    this.sortColumns(originalOrder);
                }
            }
        }
        return null;
    }
}
