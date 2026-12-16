// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.util;

import com.viaversion.viaversion.api.protocol.Protocol;
import java.util.Locale;
import com.google.common.base.Preconditions;
import java.util.EnumMap;
import java.util.Collections;
import com.viaversion.viaversion.api.protocol.packet.provider.PacketTypeMap;
import com.viaversion.viaversion.api.protocol.packet.State;
import java.util.Map;
import com.viaversion.viaversion.api.protocol.packet.PacketType;

public final class ProtocolUtil
{
    @SafeVarargs
    public static <P extends PacketType> Map<State, PacketTypeMap<P>> packetTypeMap(final Class<P> parent, final Class<? extends P>... packetTypeClasses) {
        if (parent == null) {
            return Collections.emptyMap();
        }
        final Map<State, PacketTypeMap<P>> map = new EnumMap<State, PacketTypeMap<P>>(State.class);
        for (final Class<? extends P> packetTypeClass : packetTypeClasses) {
            final P[] types = (P[])packetTypeClass.getEnumConstants();
            Preconditions.checkArgument(types != null, "%s not an enum", new Object[] { packetTypeClass });
            Preconditions.checkArgument(types.length > 0, "Enum %s has no types", new Object[] { packetTypeClass });
            final State state = types[0].state();
            map.put(state, PacketTypeMap.of(packetTypeClass));
        }
        return map;
    }
    
    public static String toNiceHex(final int id) {
        final String hex = Integer.toHexString(id).toUpperCase(Locale.ROOT);
        return ((hex.length() == 1) ? "0x0" : "0x") + hex;
    }
    
    public static String toNiceName(final Class<? extends Protocol> protocol) {
        return protocol.getSimpleName().replace("Protocol", "").replace("To", "->").replace("_", ".");
    }
}
