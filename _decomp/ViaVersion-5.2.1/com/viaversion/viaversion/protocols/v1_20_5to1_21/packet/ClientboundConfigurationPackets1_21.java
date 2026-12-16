// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_20_5to1_21.packet;

import com.viaversion.viaversion.api.protocol.packet.State;
import com.viaversion.viaversion.protocols.v1_21to1_21_2.packet.ClientboundPacket1_21_2;

public enum ClientboundConfigurationPackets1_21 implements ClientboundPacket1_21, ClientboundPacket1_21_2
{
    COOKIE_REQUEST, 
    CUSTOM_PAYLOAD, 
    DISCONNECT, 
    FINISH_CONFIGURATION, 
    KEEP_ALIVE, 
    PING, 
    RESET_CHAT, 
    REGISTRY_DATA, 
    RESOURCE_PACK_POP, 
    RESOURCE_PACK_PUSH, 
    STORE_COOKIE, 
    TRANSFER, 
    UPDATE_ENABLED_FEATURES, 
    UPDATE_TAGS, 
    SELECT_KNOWN_PACKS, 
    CUSTOM_REPORT_DETAILS, 
    SERVER_LINKS;
    
    @Override
    public int getId() {
        return this.ordinal();
    }
    
    @Override
    public String getName() {
        return this.name();
    }
    
    @Override
    public State state() {
        return State.CONFIGURATION;
    }
}
