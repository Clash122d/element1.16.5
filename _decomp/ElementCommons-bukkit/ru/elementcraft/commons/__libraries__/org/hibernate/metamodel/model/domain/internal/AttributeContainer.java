// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EmbeddableDomainType;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.UnsupportedMappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.SingularPersistentAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.PersistentAttribute;

public interface AttributeContainer<J>
{
    InFlightAccess<J> getInFlightAccess();
    
    public interface InFlightAccess<J>
    {
        void addAttribute(final PersistentAttribute<J, ?> p0);
        
        default void applyIdAttribute(final SingularPersistentAttribute<J, ?> idAttribute) {
            throw new UnsupportedMappingException("AttributeContainer [" + this.getClass().getName() + "] does not support identifiers");
        }
        
        default void applyNonAggregatedIdAttributes(final Set<SingularPersistentAttribute<? super J, ?>> idAttributes, final EmbeddableDomainType<?> idClassType) {
            throw new UnsupportedMappingException("AttributeContainer [" + this.getClass().getName() + "] does not support identifiers");
        }
        
        default void applyIdClassAttributes(final Set<SingularPersistentAttribute<? super J, ?>> idClassAttributes) {
            throw new UnsupportedMappingException("AttributeContainer [" + this.getClass().getName() + "] does not support identifiers");
        }
        
        default void applyVersionAttribute(final SingularPersistentAttribute<J, ?> versionAttribute) {
            throw new UnsupportedMappingException("AttributeContainer [" + this.getClass().getName() + "] does not support versions");
        }
        
        default void applyNaturalIdAttribute(final PersistentAttribute<J, ?> versionAttribute) {
            throw new UnsupportedMappingException("AttributeContainer [" + this.getClass().getName() + "] does not support natural ids");
        }
        
        default void addConcreteGenericAttribute(final PersistentAttribute<J, ?> idAttribute) {
            throw new UnsupportedMappingException("AttributeContainer [" + this.getClass().getName() + "] does not generic embeddables");
        }
        
        void finishUp();
    }
}
