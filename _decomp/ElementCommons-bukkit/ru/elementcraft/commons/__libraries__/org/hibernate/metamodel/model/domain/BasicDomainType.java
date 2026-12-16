// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.OutputableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.BasicType;

public interface BasicDomainType<J> extends SimpleDomainType<J>, BasicType<J>, SqmExpressible<J>, OutputableType<J>, ReturnableType<J>
{
    default Type.PersistenceType getPersistenceType() {
        return Type.PersistenceType.BASIC;
    }
    
    default boolean areEqual(final J x, final J y) throws HibernateException {
        return Objects.equals(x, y);
    }
}
