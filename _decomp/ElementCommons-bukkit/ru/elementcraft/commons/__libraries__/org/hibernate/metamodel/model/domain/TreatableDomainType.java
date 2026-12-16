// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;

public interface TreatableDomainType<J> extends ManagedDomainType<J>, SqmPathSource<J>
{
    default DomainType<J> getSqmType() {
        return this;
    }
}
