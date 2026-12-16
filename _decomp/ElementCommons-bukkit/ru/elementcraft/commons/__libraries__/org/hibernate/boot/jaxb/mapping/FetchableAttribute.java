// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.FetchType;

public interface FetchableAttribute extends PersistentAttribute
{
    FetchType getFetch();
    
    void setFetch(final FetchType p0);
}
