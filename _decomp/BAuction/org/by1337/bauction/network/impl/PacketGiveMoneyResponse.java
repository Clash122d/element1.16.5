// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.network.impl;

import org.by1337.bauction.network.ByteBuffer;
import org.by1337.bauction.network.PacketType;
import org.by1337.bauction.network.Packet;

public class PacketGiveMoneyResponse extends Packet
{
    private String to;
    private int id;
    
    public PacketGiveMoneyResponse(final String to, final int id) {
        super(PacketType.GIVE_MONEY_RESPONSE);
        this.to = to;
        this.id = id;
    }
    
    public PacketGiveMoneyResponse() {
        super(PacketType.GIVE_MONEY_RESPONSE);
    }
    
    @Override
    public void write(final ByteBuffer data) {
        data.writeUtf(this.to);
        data.writeVarInt(this.id);
    }
    
    @Override
    public void read(final ByteBuffer in) {
        this.to = in.readUtf();
        this.id = in.readVarInt();
    }
    
    public String getTo() {
        return this.to;
    }
    
    public int getId() {
        return this.id;
    }
}
