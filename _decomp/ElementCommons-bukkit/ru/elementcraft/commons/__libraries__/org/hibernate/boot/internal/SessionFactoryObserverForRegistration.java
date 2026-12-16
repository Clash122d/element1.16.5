// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.SessionFactoryRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jndi.spi.JndiService;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactoryObserver;

class SessionFactoryObserverForRegistration implements SessionFactoryObserver
{
    private JndiService jndiService;
    private boolean registeredInJndi;
    
    @Override
    public void sessionFactoryCreated(final SessionFactory factory) {
        final SessionFactoryImplementor sessionFactory = (SessionFactoryImplementor)factory;
        this.jndiService = sessionFactory.getServiceRegistry().getService(JndiService.class);
        this.registeredInJndi = sessionFactory.getSessionFactoryOptions().isSessionFactoryNameAlsoJndiName();
        SessionFactoryRegistry.INSTANCE.addSessionFactory(sessionFactory.getUuid(), sessionFactory.getName(), this.registeredInJndi, sessionFactory, this.jndiService);
    }
    
    @Override
    public void sessionFactoryClosed(final SessionFactory factory) {
        final SessionFactoryImplementor sessionFactory = (SessionFactoryImplementor)factory;
        SessionFactoryRegistry.INSTANCE.removeSessionFactory(sessionFactory.getUuid(), sessionFactory.getName(), this.registeredInJndi, this.jndiService);
    }
}
