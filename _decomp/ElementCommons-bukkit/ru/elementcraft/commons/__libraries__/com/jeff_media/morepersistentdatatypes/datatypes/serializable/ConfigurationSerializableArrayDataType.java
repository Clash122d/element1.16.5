// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.jeff_media.morepersistentdatatypes.datatypes.serializable;

import java.io.EOFException;
import java.lang.reflect.Array;
import java.io.InputStream;
import org.bukkit.util.io.BukkitObjectInputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.io.OutputStream;
import org.bukkit.util.io.BukkitObjectOutputStream;
import java.io.ByteArrayOutputStream;
import org.bukkit.persistence.PersistentDataAdapterContext;
import org.jetbrains.annotations.NotNull;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.configuration.serialization.ConfigurationSerializable;

public class ConfigurationSerializableArrayDataType<T extends ConfigurationSerializable> implements PersistentDataType<byte[], T[]>
{
    private final Class<T> type;
    private final Class<T[]> types;
    
    public ConfigurationSerializableArrayDataType(final Class<T[]> types) {
        this.type = (Class<T>)types.getComponentType();
        this.types = types;
    }
    
    @NotNull
    public Class<byte[]> getPrimitiveType() {
        return byte[].class;
    }
    
    @NotNull
    public Class<T[]> getComplexType() {
        return this.types;
    }
    
    @NotNull
    public byte[] toPrimitive(@NotNull final T[] serializable, @NotNull final PersistentDataAdapterContext persistentDataAdapterContext) {
        try (final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
             final BukkitObjectOutputStream bukkitObjectOutputStream = new BukkitObjectOutputStream((OutputStream)outputStream)) {
            bukkitObjectOutputStream.writeInt(serializable.length);
            for (final T t : serializable) {
                bukkitObjectOutputStream.writeObject((Object)t);
            }
            return outputStream.toByteArray();
        }
        catch (final IOException e) {
            throw new UncheckedIOException(ConfigurationSerializableDataType.getExceptionMessage(this.type, ConfigurationSerializableDataType.SerializationType.SERIALIZATION), e);
        }
    }
    
    @NotNull
    public T[] fromPrimitive(@NotNull final byte[] bytes, @NotNull final PersistentDataAdapterContext persistentDataAdapterContext) {
        try (final ByteArrayInputStream inputStream = new ByteArrayInputStream(bytes);
             final BukkitObjectInputStream bukkitObjectInputStream = new BukkitObjectInputStream((InputStream)inputStream)) {
            final T[] ts = (T[])Array.newInstance(this.type, bukkitObjectInputStream.readInt());
            for (int i = 0; i < ts.length; ++i) {
                ts[i] = (T)bukkitObjectInputStream.readObject();
            }
            return ts;
        }
        catch (final EOFException e) {
            return (T[])Array.newInstance(this.getComplexType().getComponentType(), 0);
        }
        catch (final IOException e2) {
            throw new UncheckedIOException(ConfigurationSerializableDataType.getExceptionMessage(this.type, ConfigurationSerializableDataType.SerializationType.DESERIALIZATION), e2);
        }
        catch (final ClassNotFoundException e3) {
            throw new RuntimeException(ConfigurationSerializableDataType.getExceptionMessage(this.type, ConfigurationSerializableDataType.SerializationType.DESERIALIZATION), e3);
        }
    }
}
