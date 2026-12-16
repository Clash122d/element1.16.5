// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.network.impl;

import org.by1337.bauction.network.ByteBuffer;
import org.by1337.bauction.network.PacketType;
import org.by1337.bauction.network.Packet;

public class PacketPingResponse extends Packet
{
    private int ping;
    private String from;
    private String to;
    
    public PacketPingResponse(final int ping, final String from, final String to) {
        super(PacketType.PING_RESPONSE);
        this.ping = ping;
        this.from = from;
        this.to = to;
    }
    
    public PacketPingResponse() {
        super(PacketType.PING_RESPONSE);
    }
    
    @Override
    public void write(final ByteBuffer buffer) {
        buffer.writeVarInt(this.ping);
        buffer.writeUtf(this.from);
        buffer.writeUtf(this.to);
    }
    
    @Override
    public void read(final ByteBuffer buffer) {
        this.ping = buffer.readVarInt();
        this.from = buffer.readUtf();
        this.to = buffer.readUtf();
    }
    
    public int getPing() {
        return this.ping;
    }
    
    public String getFrom() {
        return this.from;
    }
    
    public String getTo() {
        return this.to;
    }
}
