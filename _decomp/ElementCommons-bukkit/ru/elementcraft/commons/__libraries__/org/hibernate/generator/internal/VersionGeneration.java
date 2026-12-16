// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.generator.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.Versioning;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.EventTypeSets;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.EventType;
import java.util.EnumSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityVersionMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.BeforeExecutionGenerator;

public class VersionGeneration implements BeforeExecutionGenerator
{
    private final EntityVersionMapping versionMapping;
    
    public VersionGeneration(final EntityVersionMapping versionMapping) {
        this.versionMapping = versionMapping;
    }
    
    @Override
    public EnumSet<EventType> getEventTypes() {
        return EventTypeSets.INSERT_AND_UPDATE;
    }
    
    @Override
    public Object generate(final SharedSessionContractImplementor session, final Object owner, final Object current, final EventType eventType) {
        return (eventType == EventType.INSERT) ? Versioning.seed(this.versionMapping, session) : Versioning.increment(current, this.versionMapping, session);
    }
}
