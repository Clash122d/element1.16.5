// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.SingularAttributeInfo;

public interface EmbeddedAttributeMapping extends SingularAttributeInfo
{
    boolean isUnique();
    
    EmbeddableMapping getEmbeddableMapping();
}
