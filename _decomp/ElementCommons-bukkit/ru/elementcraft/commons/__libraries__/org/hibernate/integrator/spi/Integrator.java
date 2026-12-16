// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.integrator.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.BootstrapContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.SessionFactoryServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.JavaServiceLoadable;

@JavaServiceLoadable
public interface Integrator
{
    @Deprecated(since = "6.0")
    default void integrate(final Metadata metadata, final SessionFactoryImplementor sessionFactory, final SessionFactoryServiceRegistry serviceRegistry) {
        throw new UnsupportedOperationException("Call to un-implemented deprecated legacy `Integrator#integrate` overload form");
    }
    
    @Incubating
    default void integrate(final Metadata metadata, final BootstrapContext bootstrapContext, final SessionFactoryImplementor sessionFactory) {
        this.integrate(metadata, sessionFactory, (SessionFactoryServiceRegistry)sessionFactory.getServiceRegistry());
    }
    
    void disintegrate(final SessionFactoryImplementor p0, final SessionFactoryServiceRegistry p1);
}
