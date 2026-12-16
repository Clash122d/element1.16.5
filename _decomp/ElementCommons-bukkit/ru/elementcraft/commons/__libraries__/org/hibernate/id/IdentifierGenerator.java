// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id;

import ru.elementcraft.commons.__libraries__.org.hibernate.generator.EventTypeSets;
import java.util.EnumSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.EventType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Database;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import java.util.Properties;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.ExportableProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.BeforeExecutionGenerator;

public interface IdentifierGenerator extends BeforeExecutionGenerator, ExportableProducer, Configurable
{
    public static final String ENTITY_NAME = "entity_name";
    public static final String JPA_ENTITY_NAME = "jpa_entity_name";
    public static final String GENERATOR_NAME = "GENERATOR_NAME";
    public static final String CONTRIBUTOR_NAME = "CONTRIBUTOR";
    
    default void configure(final Type type, final Properties parameters, final ServiceRegistry serviceRegistry) {
    }
    
    default void registerExportables(final Database database) {
    }
    
    Object generate(final SharedSessionContractImplementor p0, final Object p1);
    
    default Object generate(final SharedSessionContractImplementor session, final Object owner, final Object currentValue, final EventType eventType) {
        return this.generate(session, owner);
    }
    
    default EnumSet<EventType> getEventTypes() {
        return EventTypeSets.INSERT_ONLY;
    }
    
    @Deprecated(since = "6.2")
    default boolean supportsJdbcBatchInserts() {
        return true;
    }
}
