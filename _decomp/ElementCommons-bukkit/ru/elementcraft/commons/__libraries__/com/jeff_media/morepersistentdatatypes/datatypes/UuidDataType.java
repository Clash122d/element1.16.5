// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.jeff_media.morepersistentdatatypes.datatypes;

import java.nio.ByteBuffer;
import org.bukkit.persistence.PersistentDataAdapterContext;
import org.jetbrains.annotations.NotNull;
import java.util.UUID;
import org.bukkit.persistence.PersistentDataType;

public class UuidDataType implements PersistentDataType<byte[], UUID>
{
    @NotNull
    public Class<byte[]> getPrimitiveType() {
        return byte[].class;
    }
    
    @NotNull
    public Class<UUID> getComplexType() {
        return UUID.class;
    }
    
    @NotNull
    public byte[] toPrimitive(final UUID complex, @NotNull final PersistentDataAdapterContext context) {
        final ByteBuffer bb = ByteBuffer.wrap(new byte[16]);
        bb.putLong(complex.getMostSignificantBits());
        bb.putLong(complex.getLeastSignificantBits());
        return bb.array();
    }
    
    @NotNull
    public UUID fromPrimitive(@NotNull final byte[] primitive, @NotNull final PersistentDataAdapterContext context) {
        final ByteBuffer bb = ByteBuffer.wrap(primitive);
        final long firstLong = bb.getLong();
        final long secondLong = bb.getLong();
        return new UUID(firstLong, secondLong);
    }
}
