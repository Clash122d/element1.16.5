// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi;

import java.io.ObjectInputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import org.checkerframework.dataflow.qual.SideEffectFree;
import ru.elementcraft.commons.__libraries__.org.hibernate.pretty.MessageHelper;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import org.checkerframework.dataflow.qual.Pure;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import java.io.Serializable;

public class EntityUniqueKey implements Serializable
{
    private final String uniqueKeyName;
    private final String entityName;
    private final Object key;
    private final Type keyType;
    private final int hashCode;
    
    public EntityUniqueKey(final String entityName, final String uniqueKeyName, final Object key, final Type keyType, final SessionFactoryImplementor factory) {
        this.uniqueKeyName = uniqueKeyName;
        this.entityName = entityName;
        this.key = key;
        this.keyType = keyType;
        this.hashCode = generateHashCode(entityName, uniqueKeyName, keyType, key, factory);
    }
    
    public String getEntityName() {
        return this.entityName;
    }
    
    public Object getKey() {
        return this.key;
    }
    
    public String getUniqueKeyName() {
        return this.uniqueKeyName;
    }
    
    public static int generateHashCode(final String entityName, final String uniqueKeyName, final Type keyType, final Object key, final SessionFactoryImplementor factory) {
        int result = 17;
        result = 37 * result + entityName.hashCode();
        result = 37 * result + uniqueKeyName.hashCode();
        result = 37 * result + keyType.getHashCode(key, factory);
        return result;
    }
    
    @Pure
    @Override
    public int hashCode() {
        return this.hashCode;
    }
    
    @EnsuresNonNullIf(expression = { "#1" }, result = true)
    @Pure
    @Override
    public boolean equals(final Object other) {
        if (other == null || other.getClass() != EntityUniqueKey.class) {
            return false;
        }
        final EntityUniqueKey that = (EntityUniqueKey)other;
        return that != null && that.entityName.equals(this.entityName) && that.uniqueKeyName.equals(this.uniqueKeyName) && this.keyType.isEqual(that.key, this.key);
    }
    
    @SideEffectFree
    @Override
    public String toString() {
        return "EntityUniqueKey" + MessageHelper.infoString(this.entityName, this.uniqueKeyName, this.key);
    }
    
    private void writeObject(final ObjectOutputStream oos) throws IOException {
        this.checkAbilityToSerialize();
        oos.defaultWriteObject();
    }
    
    private void checkAbilityToSerialize() {
        if (this.key != null && !Serializable.class.isAssignableFrom(this.key.getClass())) {
            throw new IllegalStateException("Cannot serialize an EntityUniqueKey which represents a non serializable property value [" + this.entityName + "." + this.uniqueKeyName);
        }
    }
    
    public void serialize(final ObjectOutputStream oos) throws IOException {
        this.checkAbilityToSerialize();
        oos.writeObject(this.uniqueKeyName);
        oos.writeObject(this.entityName);
        oos.writeObject(this.key);
        oos.writeObject(this.keyType);
    }
    
    public static EntityUniqueKey deserialize(final ObjectInputStream ois, final SessionImplementor session) throws IOException, ClassNotFoundException {
        return new EntityUniqueKey((String)ois.readObject(), (String)ois.readObject(), ois.readObject(), (Type)ois.readObject(), session.getFactory());
    }
}
