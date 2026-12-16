// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ManagedDomainType;

public interface AttributeContext<X>
{
    ManagedDomainType<X> getOwnerType();
    
    Property getPropertyMapping();
}
