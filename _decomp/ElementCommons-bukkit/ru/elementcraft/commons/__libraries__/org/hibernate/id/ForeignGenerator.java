// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.TransientObjectException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.ForeignKeys;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.EntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import java.util.Properties;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.factory.spi.StandardGenerator;

@Deprecated(since = "6", forRemoval = true)
public class ForeignGenerator implements IdentifierGenerator, StandardGenerator
{
    private static final CoreMessageLogger LOG;
    public static final String PROPERTY = "property";
    private String entityName;
    private String propertyName;
    
    public String getEntityName() {
        return this.entityName;
    }
    
    public String getPropertyName() {
        return this.propertyName;
    }
    
    public String getRole() {
        return this.getEntityName() + "." + this.getPropertyName();
    }
    
    @Override
    public void configure(final Type type, final Properties parameters, final ServiceRegistry serviceRegistry) throws MappingException {
        this.propertyName = parameters.getProperty("property");
        this.entityName = parameters.getProperty("entity_name");
        if (this.propertyName == null) {
            throw new MappingException("param named \"property\" is required for foreign id generation strategy");
        }
    }
    
    @Override
    public Object generate(final SharedSessionContractImplementor sessionImplementor, final Object object) {
        final EntityPersister entityDescriptor = sessionImplementor.getFactory().getMappingMetamodel().getEntityDescriptor(this.entityName);
        final Object associatedObject = entityDescriptor.getPropertyValue(object, this.propertyName);
        if (associatedObject == null) {
            throw new IdentifierGenerationException("attempted to assign id from null one-to-one property [" + this.getRole());
        }
        final Type propertyType = entityDescriptor.getPropertyType(this.propertyName);
        EntityType foreignValueSourceType;
        if (propertyType instanceof EntityType) {
            foreignValueSourceType = (EntityType)propertyType;
        }
        else {
            foreignValueSourceType = (EntityType)entityDescriptor.getPropertyType("_identifierMapper." + this.propertyName);
        }
        final String associatedEntityName = foreignValueSourceType.getAssociatedEntityName();
        Object id;
        try {
            id = ForeignKeys.getEntityIdentifierIfNotUnsaved(associatedEntityName, associatedObject, sessionImplementor);
        }
        catch (final TransientObjectException toe) {
            if (ForeignGenerator.LOG.isDebugEnabled()) {
                ForeignGenerator.LOG.debugf("ForeignGenerator detected a transient entity [%s]", associatedEntityName);
            }
            if (sessionImplementor.isSessionImplementor()) {
                id = sessionImplementor.asSessionImplementor().save(associatedEntityName, associatedObject);
            }
            else {
                if (!sessionImplementor.isStatelessSession()) {
                    throw new IdentifierGenerationException("sessionImplementor is neither Session nor StatelessSession");
                }
                id = sessionImplementor.asStatelessSession().insert(associatedEntityName, associatedObject);
            }
        }
        if (sessionImplementor.isSessionImplementor() && sessionImplementor.asSessionImplementor().contains(this.entityName, object)) {
            return IdentifierGeneratorHelper.SHORT_CIRCUIT_INDICATOR;
        }
        return id;
    }
    
    static {
        LOG = CoreLogging.messageLogger(ForeignGenerator.class);
    }
}
