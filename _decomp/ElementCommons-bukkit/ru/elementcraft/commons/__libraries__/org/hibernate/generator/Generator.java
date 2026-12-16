// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.generator;

import java.util.EnumSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.io.Serializable;

public interface Generator extends Serializable
{
    boolean generatedOnExecution();
    
    default boolean generatedOnExecution(final Object entity, final SharedSessionContractImplementor session) {
        return this.generatedOnExecution();
    }
    
    EnumSet<EventType> getEventTypes();
    
    default boolean allowAssignedIdentifiers() {
        return false;
    }
    
    default boolean generatesSometimes() {
        return !this.getEventTypes().isEmpty();
    }
    
    default boolean generatesOnInsert() {
        return this.getEventTypes().contains(EventType.INSERT);
    }
    
    default boolean generatesOnUpdate() {
        return this.getEventTypes().contains(EventType.UPDATE);
    }
}
