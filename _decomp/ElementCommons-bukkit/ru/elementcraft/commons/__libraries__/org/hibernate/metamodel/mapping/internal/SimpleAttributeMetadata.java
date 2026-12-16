// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CascadeStyles;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Value;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CascadeStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.MutabilityPlan;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMetadata;

public final class SimpleAttributeMetadata implements AttributeMetadata
{
    private final PropertyAccess propertyAccess;
    private final MutabilityPlan<?> mutabilityPlan;
    private final boolean nullable;
    private final boolean insertable;
    private final boolean updateable;
    private final boolean selectable;
    private final boolean includeInOptimisticLocking;
    private final CascadeStyle cascadeStyle;
    
    public SimpleAttributeMetadata(final PropertyAccess propertyAccess, final MutabilityPlan mutabilityPlan, final Property bootProperty, final Value value) {
        this(propertyAccess, mutabilityPlan, value.isNullable(), bootProperty.isInsertable(), bootProperty.isUpdateable(), bootProperty.isOptimisticLocked(), bootProperty.isSelectable());
    }
    
    public SimpleAttributeMetadata(final PropertyAccess propertyAccess, final MutabilityPlan mutabilityPlan, final boolean nullable, final boolean insertable, final boolean updateable, final boolean includeInOptimisticLocking, final boolean selectable) {
        this(propertyAccess, mutabilityPlan, nullable, insertable, updateable, includeInOptimisticLocking, selectable, CascadeStyles.NONE);
    }
    
    public SimpleAttributeMetadata(final PropertyAccess propertyAccess, final MutabilityPlan mutabilityPlan, final boolean nullable, final boolean insertable, final boolean updateable, final boolean includeInOptimisticLocking, final boolean selectable, final CascadeStyle cascadeStyle) {
        this.propertyAccess = propertyAccess;
        this.mutabilityPlan = mutabilityPlan;
        this.nullable = nullable;
        this.insertable = insertable;
        this.updateable = updateable;
        this.selectable = selectable;
        this.includeInOptimisticLocking = includeInOptimisticLocking;
        this.cascadeStyle = cascadeStyle;
    }
    
    @Override
    public PropertyAccess getPropertyAccess() {
        return this.propertyAccess;
    }
    
    @Override
    public MutabilityPlan getMutabilityPlan() {
        return this.mutabilityPlan;
    }
    
    @Override
    public boolean isNullable() {
        return this.nullable;
    }
    
    @Override
    public boolean isInsertable() {
        return this.insertable;
    }
    
    @Override
    public boolean isUpdatable() {
        return this.updateable;
    }
    
    @Override
    public boolean isSelectable() {
        return this.selectable;
    }
    
    @Override
    public boolean isIncludedInDirtyChecking() {
        return this.updateable;
    }
    
    @Override
    public boolean isIncludedInOptimisticLocking() {
        return this.includeInOptimisticLocking;
    }
    
    @Override
    public CascadeStyle getCascadeStyle() {
        return this.cascadeStyle;
    }
}
