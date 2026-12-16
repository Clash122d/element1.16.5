// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.relational.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.DelayedDropAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SchemaManagementToolCoordinator;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.Action;
import java.util.Map;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.relational.SchemaManager;

public class SchemaManagerImpl implements SchemaManager
{
    private final SessionFactoryImplementor sessionFactory;
    private final MetadataImplementor metadata;
    
    public SchemaManagerImpl(final SessionFactoryImplementor sessionFactory, final MetadataImplementor metadata) {
        this.sessionFactory = sessionFactory;
        this.metadata = metadata;
    }
    
    @Override
    public void exportMappedObjects(final boolean createSchemas) {
        final Map<String, Object> properties = new HashMap<String, Object>(this.sessionFactory.getProperties());
        properties.put("ru.elementcraft.commons.__libraries__.jakarta.persistence.schema-generation.database.action", Action.CREATE_ONLY);
        properties.put("ru.elementcraft.commons.__libraries__.jakarta.persistence.schema-generation.scripts.action", Action.NONE);
        properties.put("ru.elementcraft.commons.__libraries__.jakarta.persistence.create-database-schemas", createSchemas);
        SchemaManagementToolCoordinator.process(this.metadata, this.sessionFactory.getServiceRegistry(), properties, action -> {});
    }
    
    @Override
    public void dropMappedObjects(final boolean dropSchemas) {
        final Map<String, Object> properties = new HashMap<String, Object>(this.sessionFactory.getProperties());
        properties.put("ru.elementcraft.commons.__libraries__.jakarta.persistence.schema-generation.database.action", Action.DROP);
        properties.put("ru.elementcraft.commons.__libraries__.jakarta.persistence.schema-generation.scripts.action", Action.NONE);
        properties.put("ru.elementcraft.commons.__libraries__.jakarta.persistence.create-database-schemas", dropSchemas);
        SchemaManagementToolCoordinator.process(this.metadata, this.sessionFactory.getServiceRegistry(), properties, action -> {});
    }
    
    @Override
    public void validateMappedObjects() {
        final Map<String, Object> properties = new HashMap<String, Object>(this.sessionFactory.getProperties());
        properties.put("ru.elementcraft.commons.__libraries__.jakarta.persistence.schema-generation.database.action", Action.VALIDATE);
        properties.put("ru.elementcraft.commons.__libraries__.jakarta.persistence.schema-generation.scripts.action", Action.NONE);
        properties.put("ru.elementcraft.commons.__libraries__.jakarta.persistence.create-database-schemas", false);
        SchemaManagementToolCoordinator.process(this.metadata, this.sessionFactory.getServiceRegistry(), properties, action -> {});
    }
    
    @Override
    public void truncateMappedObjects() {
        final Map<String, Object> properties = new HashMap<String, Object>(this.sessionFactory.getProperties());
        properties.put("ru.elementcraft.commons.__libraries__.jakarta.persistence.schema-generation.database.action", Action.TRUNCATE);
        properties.put("ru.elementcraft.commons.__libraries__.jakarta.persistence.schema-generation.scripts.action", Action.NONE);
        SchemaManagementToolCoordinator.process(this.metadata, this.sessionFactory.getServiceRegistry(), properties, action -> {});
    }
}
