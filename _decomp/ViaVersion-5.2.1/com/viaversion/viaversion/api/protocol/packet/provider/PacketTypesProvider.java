// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.protocol.packet.provider;

import com.viaversion.viaversion.api.protocol.packet.State;
import java.util.Map;
import com.viaversion.viaversion.api.protocol.packet.ServerboundPacketType;
import com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType;

public interface PacketTypesProvider<CU extends ClientboundPacketType, CM extends ClientboundPacketType, SM extends ServerboundPacketType, SU extends ServerboundPacketType>
{
    Map<State, PacketTypeMap<CU>> unmappedClientboundPacketTypes();
    
    Map<State, PacketTypeMap<SU>> unmappedServerboundPacketTypes();
    
    Map<State, PacketTypeMap<CM>> mappedClientboundPacketTypes();
    
    Map<State, PacketTypeMap<SM>> mappedServerboundPacketTypes();
    
    default CU unmappedClientboundType(final State state, final String typeName) {
        final PacketTypeMap<CU> map = this.unmappedClientboundPacketTypes().get(state);
        return (CU)((map != null) ? ((CU)map.typeByName(typeName)) : null);
    }
    
    default SU unmappedServerboundType(final State state, final String typeName) {
        final PacketTypeMap<SU> map = this.unmappedServerboundPacketTypes().get(state);
        return (SU)((map != null) ? ((SU)map.typeByName(typeName)) : null);
    }
    
    default CU unmappedClientboundType(final State state, final int packetId) {
        final PacketTypeMap<CU> map = this.unmappedClientboundPacketTypes().get(state);
        return (CU)((map != null) ? ((CU)map.typeById(packetId)) : null);
    }
    
    default SU unmappedServerboundType(final State state, final int packetId) {
        final PacketTypeMap<SU> map = this.unmappedServerboundPacketTypes().get(state);
        return (SU)((map != null) ? ((SU)map.typeById(packetId)) : null);
    }
}
