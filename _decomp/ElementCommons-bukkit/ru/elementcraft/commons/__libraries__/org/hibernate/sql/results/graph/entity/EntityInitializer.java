// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.RowProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerData;

public interface EntityInitializer<Data extends InitializerData> extends InitializerParent<Data>
{
    EntityPersister getEntityDescriptor();
    
    EntityPersister getConcreteDescriptor(final Data p0);
    
    default EntityPersister getConcreteDescriptor(final RowProcessingState rowProcessingState) {
        return this.getConcreteDescriptor(this.getData(rowProcessingState));
    }
    
    default Object getTargetInstance(final Data data) {
        return this.getResolvedInstance(data);
    }
    
    default Object getTargetInstance(final RowProcessingState rowProcessingState) {
        return this.getTargetInstance(this.getData(rowProcessingState));
    }
    
    default EntityKey resolveEntityKeyOnly(final RowProcessingState rowProcessingState) {
        final Data data = this.getData(rowProcessingState);
        this.resolveKey(data);
        final EntityKey entityKey = new EntityKey(this.getEntityIdentifier(data), this.getConcreteDescriptor(data));
        this.finishUpRow(data);
        return entityKey;
    }
    
    Object getEntityIdentifier(final Data p0);
    
    default Object getEntityIdentifier(final RowProcessingState rowProcessingState) {
        return this.getEntityIdentifier(this.getData(rowProcessingState));
    }
    
    default void resetResolvedEntityRegistrations(final RowProcessingState rowProcessingState) {
    }
    
    default boolean isEntityInitializer() {
        return true;
    }
    
    default EntityInitializer<?> asEntityInitializer() {
        return this;
    }
}
