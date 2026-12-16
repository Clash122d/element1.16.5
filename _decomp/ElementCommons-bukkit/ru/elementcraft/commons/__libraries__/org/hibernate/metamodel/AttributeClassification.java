// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Attribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public enum AttributeClassification
{
    BASIC(Attribute.PersistentAttributeType.BASIC), 
    EMBEDDED(Attribute.PersistentAttributeType.EMBEDDED), 
    ANY((Attribute.PersistentAttributeType)null), 
    ONE_TO_ONE(Attribute.PersistentAttributeType.ONE_TO_ONE), 
    MANY_TO_ONE(Attribute.PersistentAttributeType.MANY_TO_ONE), 
    ELEMENT_COLLECTION(Attribute.PersistentAttributeType.ELEMENT_COLLECTION), 
    ONE_TO_MANY(Attribute.PersistentAttributeType.ONE_TO_MANY), 
    MANY_TO_MANY(Attribute.PersistentAttributeType.MANY_TO_MANY);
    
    private final Attribute.PersistentAttributeType jpaClassification;
    
    private AttributeClassification(final Attribute.PersistentAttributeType jpaClassification) {
        this.jpaClassification = jpaClassification;
    }
    
    public Attribute.PersistentAttributeType getJpaClassification() {
        return this.jpaClassification;
    }
}
