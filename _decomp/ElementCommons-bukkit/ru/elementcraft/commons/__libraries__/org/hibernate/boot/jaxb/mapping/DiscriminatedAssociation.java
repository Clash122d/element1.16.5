// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import java.util.List;

public interface DiscriminatedAssociation extends PersistentAttribute
{
    Key getKey();
    
    Discriminator getDiscriminator();
    
    public interface Discriminator
    {
        JaxbColumn getColumn();
        
        List<? extends DiscriminatorMapping> getValueMappings();
    }
    
    public interface Key
    {
        List<JaxbColumn> getColumns();
    }
}
