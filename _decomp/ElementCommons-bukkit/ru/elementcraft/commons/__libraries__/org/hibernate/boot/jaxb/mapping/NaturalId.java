// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import java.util.List;

public interface NaturalId
{
    JaxbCaching getCaching();
    
    List<JaxbBasic> getBasicAttributes();
    
    List<JaxbManyToOne> getManyToOneAttributes();
}
