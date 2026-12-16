// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi;

import java.util.List;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.Origin;

public interface IdentifiableTypeSource extends AttributeSourceContainer
{
    Origin getOrigin();
    
    EntityHierarchySource getHierarchy();
    
    LocalMetadataBuildingContext getLocalMetadataBuildingContext();
    
    String getTypeName();
    
    IdentifiableTypeSource getSuperType();
    
    Collection<IdentifiableTypeSource> getSubTypes();
    
    List<JpaCallbackSource> getJpaCallbackClasses();
}
