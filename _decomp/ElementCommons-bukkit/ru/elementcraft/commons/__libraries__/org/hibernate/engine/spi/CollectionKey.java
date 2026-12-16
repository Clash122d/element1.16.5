// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi;

import java.io.ObjectInputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import org.checkerframework.dataflow.qual.Pure;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import org.checkerframework.dataflow.qual.SideEffectFree;
import ru.elementcraft.commons.__libraries__.org.hibernate.pretty.MessageHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import java.io.Serializable;

public final class CollectionKey implements Serializable
{
    private final String role;
    private final Object key;
    private final Type keyType;
    private final SessionFactoryImplementor factory;
    private final int hashCode;
    
    public CollectionKey(final CollectionPersister persister, final Object key) {
        this(persister.getRole(), key, persister.getKeyType().getTypeForEqualsHashCode(), persister.getFactory());
    }
    
    private CollectionKey(final String role, final Object key, final Type keyType, final SessionFactoryImplementor factory) {
        this.role = role;
        if (key == null) {
            throw new AssertionFailure("null identifier for collection of role (" + role);
        }
        this.key = key;
        this.keyType = keyType;
        this.factory = factory;
        this.hashCode = this.generateHashCode();
    }
    
    private int generateHashCode() {
        int result = 17;
        result = 37 * result + this.role.hashCode();
        result = 37 * result + ((this.keyType == null) ? this.key.hashCode() : this.keyType.getHashCode(this.key, this.factory));
        return result;
    }
    
    public String getRole() {
        return this.role;
    }
    
    public Object getKey() {
        return this.key;
    }
    
    @SideEffectFree
    @Override
    public String toString() {
        final CollectionPersister collectionDescriptor = this.factory.getRuntimeMetamodels().getMappingMetamodel().getCollectionDescriptor(this.role);
        return "CollectionKey" + MessageHelper.collectionInfoString(collectionDescriptor, this.key, this.factory);
    }
    
    @EnsuresNonNullIf(expression = { "#1" }, result = true)
    @Pure
    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || CollectionKey.class != other.getClass()) {
            return false;
        }
        final CollectionKey that = (CollectionKey)other;
        return that.role.equals(this.role) && ((this.key != that.key && this.keyType != null) ? this.keyType.isEqual(this.key, that.key, this.factory) : this.key.equals(that.key));
    }
    
    @Pure
    @Override
    public int hashCode() {
        return this.hashCode;
    }
    
    public void serialize(final ObjectOutputStream oos) throws IOException {
        oos.writeObject(this.role);
        oos.writeObject(this.key);
        oos.writeObject(this.keyType);
    }
    
    public static CollectionKey deserialize(final ObjectInputStream ois, final SessionImplementor session) throws IOException, ClassNotFoundException {
        return new CollectionKey((String)ois.readObject(), ois.readObject(), (Type)ois.readObject(), session.getFactory());
    }
}
