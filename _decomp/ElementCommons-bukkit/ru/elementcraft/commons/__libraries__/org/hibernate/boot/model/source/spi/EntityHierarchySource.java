// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.Caching;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.OptimisticLockStyle;

public interface EntityHierarchySource
{
    EntitySource getRoot();
    
    InheritanceType getHierarchyInheritanceType();
    
    IdentifierSource getIdentifierSource();
    
    VersionAttributeSource getVersionAttributeSource();
    
    DiscriminatorSource getDiscriminatorSource();
    
    MultiTenancySource getMultiTenancySource();
    
    boolean isMutable();
    
    boolean isExplicitPolymorphism();
    
    String getWhere();
    
    String getRowId();
    
    OptimisticLockStyle getOptimisticLockStyle();
    
    Caching getCaching();
    
    Caching getNaturalIdCaching();
}
