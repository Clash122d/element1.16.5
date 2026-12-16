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

public class FloatArrayDataType implements PersistentDataType<byte[], float[]>
{
    @NotNull
    public Class<byte[]> getPrimitiveType() {
        return byte[].class;
    }
    
    @NotNull
    public Class<float[]> getComplexType() {
        return float[].class;
    }
    
    @NotNull
    public byte[] toPrimitive(final float[] floats, @NotNull final PersistentDataAdapterContext itemTagAdapterContext) {
        try (final ByteArrayOutputStream bos = new ByteArrayOutputStream();
             final DataOutputStream dos = new DataOutputStream(bos)) {
            dos.writeInt(floats.length);
            for (final float number : floats) {
                dos.writeFloat(number);
            }
            dos.flush();
            return bos.toByteArray();
        }
        catch (final IOException e) {
            throw new UncheckedIOException(e);
        }
    }
    
    @NotNull
    public float[] fromPrimitive(@NotNull final byte[] bytes, @NotNull final PersistentDataAdapterContext itemTagAdapterContext) {
        try (final ByteArrayInputStream bis = new ByteArrayInputStream(bytes);
             final DataInputStream dis = new DataInputStream(bis)) {
            final float[] floats = new float[dis.readInt()];
            for (int i = 0; i < floats.length; ++i) {
                floats[i] = dis.readFloat();
            }
            return floats;
        }
        catch (final IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
