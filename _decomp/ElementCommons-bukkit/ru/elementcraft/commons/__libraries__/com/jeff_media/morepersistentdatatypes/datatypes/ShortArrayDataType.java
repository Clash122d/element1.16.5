// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.jeff_media.morepersistentdatatypes.datatypes;

import java.io.InputStream;
import java.io.DataInputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.io.OutputStream;
import java.io.DataOutputStream;
import java.io.ByteArrayOutputStream;
import org.bukkit.persistence.PersistentDataAdapterContext;
import org.jetbrains.annotations.NotNull;
import org.bukkit.persistence.PersistentDataType;

public class ShortArrayDataType implements PersistentDataType<byte[], short[]>
{
    @NotNull
    public Class<byte[]> getPrimitiveType() {
        return byte[].class;
    }
    
    @NotNull
    public Class<short[]> getComplexType() {
        return short[].class;
    }
    
    @NotNull
    public byte[] toPrimitive(final short[] shorts, @NotNull final PersistentDataAdapterContext itemTagAdapterContext) {
        try (final ByteArrayOutputStream bos = new ByteArrayOutputStream();
             final DataOutputStream dos = new DataOutputStream(bos)) {
            dos.writeInt(shorts.length);
            for (final short number : shorts) {
                dos.writeShort(number);
            }
            dos.flush();
            return bos.toByteArray();
        }
        catch (final IOException e) {
            throw new UncheckedIOException(e);
        }
    }
    
    @NotNull
    public short[] fromPrimitive(@NotNull final byte[] bytes, @NotNull final PersistentDataAdapterContext itemTagAdapterContext) {
        try (final ByteArrayInputStream bis = new ByteArrayInputStream(bytes);
             final DataInputStream dis = new DataInputStream(bis)) {
            final short[] shorts = new short[dis.readInt()];
            for (int i = 0; i < shorts.length; ++i) {
                shorts[i] = dis.readShort();
            }
            return shorts;
        }
        catch (final IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
