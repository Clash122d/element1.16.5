// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain;

import java.util.Collection;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.EntityType;

public interface EntityDomainType<J> extends IdentifiableDomainType<J>, EntityType<J>, TreatableDomainType<J>
{
    String getHibernateEntityName();
    
    Collection<? extends EntityDomainType<? extends J>> getSubTypes();
    
    default EntityDomainType<J> getSqmType() {
        return this;
    }
}
