// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CascadeStyles;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CascadeStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.MutabilityPlan;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccess;

public interface AttributeMetadata
{
    PropertyAccess getPropertyAccess();
    
    MutabilityPlan getMutabilityPlan();
    
    boolean isNullable();
    
    boolean isInsertable();
    
    boolean isUpdatable();
    
    boolean isSelectable();
    
    boolean isIncludedInDirtyChecking();
    
    boolean isIncludedInOptimisticLocking();
    
    default CascadeStyle getCascadeStyle() {
        return CascadeStyles.NONE;
    }
}
