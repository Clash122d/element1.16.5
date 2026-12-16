// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.jeff_media.morepersistentdatatypes.datatypes;

import org.bukkit.persistence.PersistentDataAdapterContext;
import org.jetbrains.annotations.NotNull;
import org.bukkit.persistence.PersistentDataType;

public class BooleanArrayDataType implements PersistentDataType<byte[], boolean[]>
{
    @NotNull
    public Class<byte[]> getPrimitiveType() {
        return byte[].class;
    }
    
    @NotNull
    public Class<boolean[]> getComplexType() {
        return boolean[].class;
    }
    
    @NotNull
    public byte[] toPrimitive(final boolean[] booleans, @NotNull final PersistentDataAdapterContext context) {
        final byte[] bytes = new byte[booleans.length];
        for (int i = 0; i < booleans.length; ++i) {
            bytes[i] = (byte)(booleans[i] ? 1 : 0);
        }
        return bytes;
    }
    
    @NotNull
    public boolean[] fromPrimitive(final byte[] bytes, @NotNull final PersistentDataAdapterContext context) {
        final boolean[] booleans = new boolean[bytes.length];
        for (int i = 0; i < bytes.length; ++i) {
            booleans[i] = (bytes[i] != 0);
        }
        return booleans;
    }
}
