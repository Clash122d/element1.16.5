// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.query;

import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.internal.NamedCallableQueryMementoImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.NamedQueryMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.NamedCallableQueryMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;

public interface NamedCallableQueryDefinition extends NamedQueryDefinition
{
    NamedCallableQueryMemento resolve(final SessionFactoryImplementor p0);
    
    public interface ParameterMapping
    {
        NamedCallableQueryMementoImpl.ParameterMementoImpl resolve(final SessionFactoryImplementor p0);
    }
}
