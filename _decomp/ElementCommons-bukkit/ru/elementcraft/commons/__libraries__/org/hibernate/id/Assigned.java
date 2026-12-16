// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id;

import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import java.util.Properties;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.factory.spi.StandardGenerator;

public class Assigned implements IdentifierGenerator, StandardGenerator
{
    private String entityName;
    
    @Override
    public Object generate(final SharedSessionContractImplementor session, final Object obj) throws HibernateException {
        final Object id = session.getEntityPersister(this.entityName, obj).getIdentifier(obj, session);
        if (id == null) {
            throw new IdentifierGenerationException("Identifier for entity '" + this.entityName + "' must be manually assigned before making the entity persistent");
        }
        return id;
    }
    
    @Override
    public void configure(final Type type, final Properties parameters, final ServiceRegistry serviceRegistry) throws MappingException {
        this.entityName = parameters.getProperty("entity_name");
        if (this.entityName == null) {
            throw new MappingException("no entity name");
        }
    }
    
    @Override
    public boolean allowAssignedIdentifiers() {
        return true;
    }
}
