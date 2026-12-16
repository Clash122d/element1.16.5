// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.LockModeType;
import java.io.Serializable;

public interface NamedQuery extends Serializable
{
    String getName();
    
    void setName(final String p0);
    
    String getDescription();
    
    void setDescription(final String p0);
    
    String getQuery();
    
    void setQuery(final String p0);
    
    String getComment();
    
    void setComment(final String p0);
    
    Integer getTimeout();
    
    void setTimeout(final Integer p0);
    
    LockModeType getLockMode();
    
    void setLockMode(final LockModeType p0);
    
    List<JaxbQueryHint> getHint();
}
