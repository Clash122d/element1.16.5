// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain;

import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.EmbeddableType;

public interface EmbeddableDomainType<J> extends TreatableDomainType<J>, EmbeddableType<J>, SqmExpressible<J>
{
    default EmbeddableDomainType<J> getSqmType() {
        return this;
    }
    
    Collection<? extends EmbeddableDomainType<? extends J>> getSubTypes();
    
    default boolean isPolymorphic() {
        return this.getSuperType() != null || !this.getSubTypes().isEmpty();
    }
}
