// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.ManagedType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.AttributeClassification;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Attribute;

public interface PersistentAttribute<D, J> extends Attribute<D, J>
{
    ManagedDomainType<D> getDeclaringType();
    
    JavaType<J> getAttributeJavaType();
    
    AttributeClassification getAttributeClassification();
    
    DomainType<?> getValueGraphType();
    
    SimpleDomainType<?> getKeyGraphType();
}
