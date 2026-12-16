// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.DiscriminatorValueDetails;

public class EmbeddableDiscriminatorValueDetailsImpl implements DiscriminatorValueDetails
{
    final Object value;
    final Class<?> embeddableClass;
    
    public EmbeddableDiscriminatorValueDetailsImpl(final Object value, final Class<?> embeddableClass) {
        this.value = value;
        this.embeddableClass = embeddableClass;
    }
    
    public Class<?> getEmbeddableClass() {
        return this.embeddableClass;
    }
    
    @Override
    public Object getValue() {
        return this.value;
    }
    
    @Override
    public String getIndicatedEntityName() {
        return this.embeddableClass.getName();
    }
    
    @Override
    public EntityMappingType getIndicatedEntity() {
        throw new UnsupportedOperationException();
    }
}
