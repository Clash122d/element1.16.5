// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.AccessType;

public interface ManagedType
{
    String getDescription();
    
    void setDescription(final String p0);
    
    String getClazz();
    
    void setClazz(final String p0);
    
    Boolean isMetadataComplete();
    
    void setMetadataComplete(final Boolean p0);
    
    AccessType getAccess();
    
    void setAccess(final AccessType p0);
    
    AttributesContainer getAttributes();
}
