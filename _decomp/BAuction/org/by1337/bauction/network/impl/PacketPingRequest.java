// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.network.impl;

import org.by1337.bauction.network.ByteBuffer;
import org.by1337.bauction.network.PacketType;
import org.by1337.bauction.network.Packet;

public class PacketPingRequest extends Packet
{
    private long time;
    private String server;
    private String to;
    
    public PacketPingRequest(final String server) {
        super(PacketType.PING_REQUEST);
        this.server = server;
        this.time = System.currentTimeMillis();
        this.to = "any";
    }
    
    public PacketPingRequest(final String server, final String to) {
        super(PacketType.PING_REQUEST);
        this.server = server;
        this.to = to;
        this.time = System.currentTimeMillis();
    }
    
    public PacketPingRequest() {
        super(PacketType.PING_REQUEST);
    }
    
    public long getTime() {
        return this.time;
    }
    
    public String getServer() {
        return this.server;
    }
    
    @Override
    public void write(final ByteBuffer data) {
        data.writeVarLong(this.time);
        data.writeUtf(this.server);
        data.writeUtf(this.to);
    }
    
    @Override
    public void read(final ByteBuffer in) {
        this.time = in.readVarLong();
        this.server = in.readUtf();
        this.to = in.readUtf();
    }
    
    public String getTo() {
        return this.to;
    }
}
