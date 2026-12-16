// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Value;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.ValueClassification;

public interface ValueContext
{
    ValueClassification getValueClassification();
    
    Value getHibernateValue();
    
    Class<?> getJpaBindableType();
    
    AttributeMetadata<?, ?> getAttributeMetadata();
}
