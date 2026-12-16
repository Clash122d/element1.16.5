// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SchemaManagementToolCoordinator;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.DelayedDropAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactoryObserver;

class SessionFactoryObserverForSchemaExport implements SessionFactoryObserver
{
    private final MetadataImplementor metadata;
    private DelayedDropAction delayedDropAction;
    
    SessionFactoryObserverForSchemaExport(final MetadataImplementor metadata) {
        this.metadata = metadata;
    }
    
    @Override
    public void sessionFactoryCreated(final SessionFactory factory) {
        SchemaManagementToolCoordinator.process(this.metadata, getRegistry(factory), factory.getProperties(), action -> this.delayedDropAction = action);
    }
    
    @Override
    public void sessionFactoryClosing(final SessionFactory factory) {
        if (this.delayedDropAction != null) {
            this.delayedDropAction.perform(getRegistry(factory));
        }
    }
    
    private static ServiceRegistryImplementor getRegistry(final SessionFactory factory) {
        return ((SessionFactoryImplementor)factory).getServiceRegistry();
    }
}
