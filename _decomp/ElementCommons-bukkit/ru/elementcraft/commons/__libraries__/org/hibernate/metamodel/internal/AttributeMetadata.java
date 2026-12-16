// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ManagedDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.AttributeClassification;
import java.lang.reflect.Member;

public interface AttributeMetadata<X, Y>
{
    String getName();
    
    Member getMember();
    
    Class<Y> getJavaType();
    
    AttributeClassification getAttributeClassification();
    
    ManagedDomainType<X> getOwnerType();
    
    Property getPropertyMapping();
    
    boolean isPlural();
}
