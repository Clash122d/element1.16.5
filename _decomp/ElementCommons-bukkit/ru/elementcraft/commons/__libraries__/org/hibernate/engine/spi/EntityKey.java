// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi;

import java.io.ObjectInputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import org.checkerframework.dataflow.qual.SideEffectFree;
import ru.elementcraft.commons.__libraries__.org.hibernate.pretty.MessageHelper;
import org.checkerframework.dataflow.qual.Pure;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import java.io.Serializable;

public final class EntityKey implements Serializable
{
    private final Object identifier;
    private final int hashCode;
    private final EntityPersister persister;
    
    public EntityKey(final Object id, final EntityPersister persister) {
        this.persister = persister;
        if (id == null) {
            throw new AssertionFailure("null identifier (" + persister.getEntityName());
        }
        this.identifier = id;
        this.hashCode = this.generateHashCode();
    }
    
    private int generateHashCode() {
        int result = 17;
        final String rootEntityName = this.persister.getRootEntityName();
        result = 37 * result + rootEntityName.hashCode();
        final Type identifierType = this.persister.getIdentifierType().getTypeForEqualsHashCode();
        result = 37 * result + ((identifierType == null) ? this.identifier.hashCode() : identifierType.getHashCode(this.identifier, this.persister.getFactory()));
        return result;
    }
    
    public boolean isBatchLoadable(final LoadQueryInfluencers influencers) {
        return influencers.effectivelyBatchLoadable(this.persister);
    }
    
    public Object getIdentifierValue() {
        return this.identifier;
    }
    
    public Object getIdentifier() {
        return this.identifier;
    }
    
    public String getEntityName() {
        return this.persister.getEntityName();
    }
    
    public EntityPersister getPersister() {
        return this.persister;
    }
    
    @EnsuresNonNullIf(expression = { "#1" }, result = true)
    @Pure
    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || EntityKey.class != other.getClass()) {
            return false;
        }
        final EntityKey otherKey = (EntityKey)other;
        return this.samePersistentType(otherKey) && this.sameIdentifier(otherKey);
    }
    
    private boolean sameIdentifier(final EntityKey otherKey) {
        final Type identifierType;
        return this.identifier == otherKey.identifier || ((identifierType = this.persister.getIdentifierType().getTypeForEqualsHashCode()) == null && this.identifier.equals(otherKey.identifier)) || (identifierType != null && identifierType.isEqual(otherKey.identifier, this.identifier, this.persister.getFactory()));
    }
    
    private boolean samePersistentType(final EntityKey otherKey) {
        return otherKey.persister == this.persister || otherKey.persister.getRootEntityName().equals(this.persister.getRootEntityName());
    }
    
    @Pure
    @Override
    public int hashCode() {
        return this.hashCode;
    }
    
    @SideEffectFree
    @Override
    public String toString() {
        return "EntityKey" + MessageHelper.infoString(this.persister, this.identifier, this.persister.getFactory());
    }
    
    public void serialize(final ObjectOutputStream oos) throws IOException {
        oos.writeObject(this.identifier);
        oos.writeObject(this.persister.getEntityName());
    }
    
    public static EntityKey deserialize(final ObjectInputStream ois, final SessionFactoryImplementor sessionFactory) throws IOException, ClassNotFoundException {
        final Object id = ois.readObject();
        final String entityName = (String)ois.readObject();
        final EntityPersister entityPersister = sessionFactory.getRuntimeMetamodels().getMappingMetamodel().getEntityDescriptor(entityName);
        return new EntityKey(id, entityPersister);
    }
}
