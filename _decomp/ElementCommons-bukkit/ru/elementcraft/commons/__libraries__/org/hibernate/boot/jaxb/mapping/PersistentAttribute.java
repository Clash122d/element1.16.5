// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.AccessType;

public interface PersistentAttribute
{
    String getName();
    
    void setName(final String p0);
    
    AccessType getAccess();
    
    void setAccess(final AccessType p0);
    
    String getAttributeAccessor();
    
    void setAttributeAccessor(final String p0);
}
