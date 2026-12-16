// 
// Decompiled by Procyon v0.6.0
// 

package com.velocitypowered.proxy.protocol.packet;

import com.velocitypowered.proxy.connection.MinecraftSessionHandler;
import com.velocitypowered.api.network.ProtocolVersion;
import com.velocitypowered.proxy.protocol.ProtocolUtils;
import io.netty.buffer.ByteBuf;
import com.velocitypowered.proxy.protocol.MinecraftPacket;

public class ScoreboardDisplay implements MinecraftPacket
{
    public byte position;
    public String name;
    
    public ScoreboardDisplay() {
    }
    
    public ScoreboardDisplay(final byte position, final String name) {
        this.position = position;
        this.name = name;
    }
    
    public void decode(final ByteBuf buf, final ProtocolUtils.Direction direction, final ProtocolVersion version) {
        this.position = buf.readByte();
        this.name = ProtocolUtils.readString(buf);
    }
    
    public void encode(final ByteBuf buf, final ProtocolUtils.Direction direction, final ProtocolVersion version) {
        buf.writeByte((int)this.position);
        ProtocolUtils.writeString(buf, (CharSequence)this.name);
    }
    
    public boolean handle(final MinecraftSessionHandler handler) {
        return false;
    }
    
    @Override
    public String toString() {
        return "ScoreboardDisplay(position=" + this.position + ", name=" + this.name + ")";
    }
}
