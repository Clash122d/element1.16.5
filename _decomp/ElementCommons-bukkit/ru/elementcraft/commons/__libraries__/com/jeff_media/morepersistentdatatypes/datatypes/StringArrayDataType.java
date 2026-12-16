// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.jeff_media.morepersistentdatatypes.datatypes;

import java.util.List;
import java.util.ArrayList;
import java.nio.ByteBuffer;
import org.bukkit.persistence.PersistentDataAdapterContext;
import org.jetbrains.annotations.NotNull;
import java.nio.charset.Charset;
import org.bukkit.persistence.PersistentDataType;

public class StringArrayDataType implements PersistentDataType<byte[], String[]>
{
    private final Charset charset;
    
    public StringArrayDataType(final Charset charset) {
        this.charset = charset;
    }
    
    @NotNull
    public Class<byte[]> getPrimitiveType() {
        return byte[].class;
    }
    
    @NotNull
    public Class<String[]> getComplexType() {
        return String[].class;
    }
    
    @NotNull
    public byte[] toPrimitive(final String[] strings, @NotNull final PersistentDataAdapterContext context) {
        final byte[][] allStringBytes = new byte[strings.length][];
        int total = 0;
        for (int i = 0; i < allStringBytes.length; ++i) {
            final byte[] bytes = strings[i].getBytes(this.charset);
            allStringBytes[i] = bytes;
            total += bytes.length;
        }
        final ByteBuffer buffer = ByteBuffer.allocate(total + allStringBytes.length * 4);
        for (final byte[] bytes2 : allStringBytes) {
            buffer.putInt(bytes2.length);
            buffer.put(bytes2);
        }
        return buffer.array();
    }
    
    @NotNull
    public String[] fromPrimitive(@NotNull final byte[] bytes, @NotNull final PersistentDataAdapterContext itemTagAdapterContext) {
        final ByteBuffer buffer = ByteBuffer.wrap(bytes);
        final List<String> list = new ArrayList<String>();
        while (buffer.remaining() > 0) {
            if (buffer.remaining() < 4) {
                break;
            }
            final int stringLength = buffer.getInt();
            if (buffer.remaining() < stringLength) {
                break;
            }
            final byte[] stringBytes = new byte[stringLength];
            buffer.get(stringBytes);
            list.add(new String(stringBytes, this.charset));
        }
        return list.toArray(new String[0]);
    }
}
