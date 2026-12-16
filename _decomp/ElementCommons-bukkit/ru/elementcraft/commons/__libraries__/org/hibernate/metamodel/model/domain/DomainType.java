// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;

public interface DomainType<J> extends SqmExpressible<J>
{
    default DomainType<J> getSqmType() {
        return this;
    }
    
    default int getTupleLength() {
        return 1;
    }
}
