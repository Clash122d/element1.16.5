// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface BindableType<J>
{
    Class<J> getBindableJavaType();
    
    default boolean isInstance(final J value) {
        return this.getBindableJavaType().isInstance(value);
    }
    
    SqmExpressible<J> resolveExpressible(final SessionFactoryImplementor p0);
}
