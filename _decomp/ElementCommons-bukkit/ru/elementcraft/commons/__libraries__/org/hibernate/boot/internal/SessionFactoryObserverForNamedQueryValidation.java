// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryEngine;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactoryObserver;

class SessionFactoryObserverForNamedQueryValidation implements SessionFactoryObserver
{
    private final Metadata metadata;
    
    SessionFactoryObserverForNamedQueryValidation(final MetadataImplementor metadata) {
        this.metadata = metadata;
    }
    
    @Override
    public void sessionFactoryCreated(final SessionFactory factory) {
        final SessionFactoryImplementor sessionFactory = (SessionFactoryImplementor)factory;
        final QueryEngine queryEngine = sessionFactory.getQueryEngine();
        queryEngine.getNamedObjectRepository().prepare(sessionFactory, this.metadata);
        if (sessionFactory.getSessionFactoryOptions().isNamedQueryStartupCheckingEnabled()) {
            queryEngine.validateNamedQueries();
        }
    }
}
