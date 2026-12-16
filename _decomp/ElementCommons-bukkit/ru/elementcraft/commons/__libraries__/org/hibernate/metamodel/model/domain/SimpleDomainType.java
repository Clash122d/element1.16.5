// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Type;

public interface SimpleDomainType<J> extends DomainType<J>, Type<J>
{
    default Class<J> getBindableJavaType() {
        return this.getJavaType();
    }
}
