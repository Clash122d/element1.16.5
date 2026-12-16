// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.jeff_media.morepersistentdatatypes.datatypes.serializable;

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

public class ConfigurationSerializableDataType<T extends ConfigurationSerializable> implements PersistentDataType<byte[], T>
{
    private final Class<T> type;
    
    public ConfigurationSerializableDataType(final Class<T> type) {
        this.type = type;
    }
    
    @NotNull
    public Class<byte[]> getPrimitiveType() {
        return byte[].class;
    }
    
    @NotNull
    public Class<T> getComplexType() {
        return this.type;
    }
    
    @NotNull
    public byte[] toPrimitive(@NotNull final T serializable, @NotNull final PersistentDataAdapterContext persistentDataAdapterContext) {
        try (final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
             final BukkitObjectOutputStream bukkitObjectOutputStream = new BukkitObjectOutputStream((OutputStream)outputStream)) {
            bukkitObjectOutputStream.writeObject((Object)serializable);
            return outputStream.toByteArray();
        }
        catch (final IOException e) {
            throw new UncheckedIOException(getExceptionMessage(this.type, SerializationType.SERIALIZATION), e);
        }
    }
    
    @NotNull
    public T fromPrimitive(@NotNull final byte[] bytes, @NotNull final PersistentDataAdapterContext persistentDataAdapterContext) {
        try (final ByteArrayInputStream inputStream = new ByteArrayInputStream(bytes);
             final BukkitObjectInputStream bukkitObjectInputStream = new BukkitObjectInputStream((InputStream)inputStream)) {
            final ConfigurationSerializable configurationSerializable = (ConfigurationSerializable)bukkitObjectInputStream.readObject();
            return (T)configurationSerializable;
        }
        catch (final IOException e) {
            throw new UncheckedIOException(getExceptionMessage(this.type, SerializationType.DESERIALIZATION), e);
        }
        catch (final ClassNotFoundException e2) {
            throw new RuntimeException(getExceptionMessage(this.type, SerializationType.DESERIALIZATION), e2);
        }
    }
    
    private static boolean isBukkitClass(final Class<?> clazz) {
        return clazz.getPackage().getName().startsWith("org.bukkit.");
    }
    
    static String getExceptionMessage(final Class<? extends ConfigurationSerializable> type, final SerializationType serializationType) {
        String msg = "Could not " + serializationType + " object of type " + type.getName() + ".";
        if (!isBukkitClass(type)) {
            msg = msg + " This is not a bug in MorePersistentDataTypes, but a bug in your " + serializationType + ".";
            if (serializationType == SerializationType.DESERIALIZATION) {
                msg += " Make sure that your class is properly registered for deserialization using org.bukkit.configuration.serialization.ConfigurationSerialization#registerClass(Class).";
            }
        }
        return msg;
    }
    
    enum SerializationType
    {
        SERIALIZATION("serialization"), 
        DESERIALIZATION("deserialization");
        
        private final String fancyName;
        
        private SerializationType(final String fancyName) {
            this.fancyName = fancyName;
        }
        
        @Override
        public String toString() {
            return this.fancyName;
        }
    }
}
