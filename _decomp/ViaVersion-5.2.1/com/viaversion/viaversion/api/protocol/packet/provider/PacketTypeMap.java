// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.protocol.packet.provider;

import com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap;
import java.util.Map;
import java.util.HashMap;
import com.google.common.base.Preconditions;
import java.util.Collection;
import com.viaversion.viaversion.api.protocol.packet.PacketType;

public interface PacketTypeMap<P extends PacketType>
{
    P typeByName(final String p0);
    
    P typeById(final int p0);
    
    Collection<P> types();
    
    default <T extends PacketType, E extends T> PacketTypeMap<T> of(final Class<E> enumClass) {
        final T[] types = enumClass.getEnumConstants();
        Preconditions.checkArgument(types != null, "%s is not an enum", new Object[] { enumClass });
        final Map<String, T> byName = new HashMap<String, T>(types.length);
        for (final T type : types) {
            byName.put(type.getName(), type);
        }
        return of(byName, types);
    }
    
    default <T extends PacketType> PacketTypeMap<T> of(final Map<String, T> packetsByName, final Int2ObjectMap<T> packetsById) {
        return new PacketTypeMapMap<T>(packetsByName, packetsById);
    }
    
    default <T extends PacketType> PacketTypeMap<T> of(final Map<String, T> packetsByName, final T[] packets) {
        return new PacketTypeArrayMap<T>(packetsByName, packets);
    }
}
