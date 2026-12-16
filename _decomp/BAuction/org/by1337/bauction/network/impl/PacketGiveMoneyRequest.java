// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.network.impl;

import org.by1337.bauction.network.ByteBuffer;
import org.by1337.bauction.Main;
import org.by1337.bauction.network.PacketType;
import java.util.UUID;
import org.by1337.bauction.network.Packet;

public class PacketGiveMoneyRequest extends Packet
{
    private String from;
    private String to;
    private UUID player;
    private Double count;
    private int id;
    
    public PacketGiveMoneyRequest(final String from, final String to, final UUID player, final Double count, final int id) {
        super(PacketType.GIVE_MONEY_REQUEST);
        this.from = from;
        this.to = to;
        this.player = player;
        this.count = count;
        this.id = id;
    }
    
    public PacketGiveMoneyRequest(final String to, final UUID player, final Double count, final int id) {
        this(Main.getServerId(), to, player, count, id);
    }
    
    public PacketGiveMoneyRequest() {
        super(PacketType.GIVE_MONEY_REQUEST);
    }
    
    @Override
    public String toString() {
        return "PacketGiveMoneyRequest{from='" + this.from + "', to='" + this.to + "', player=" + String.valueOf(this.player) + ", count=" + this.count + ", id=" + this.id;
    }
    
    @Override
    public void write(final ByteBuffer buffer) {
        buffer.writeUtf(this.from);
        buffer.writeUtf(this.to);
        buffer.writeUUID(this.player);
        buffer.writeDouble(this.count);
        buffer.writeVarInt(this.id);
    }
    
    @Override
    public void read(final ByteBuffer buffer) {
        this.from = buffer.readUtf();
        this.to = buffer.readUtf();
        this.player = buffer.readUUID();
        this.count = buffer.readDouble();
        this.id = buffer.readVarInt();
    }
    
    public String getFrom() {
        return this.from;
    }
    
    public String getTo() {
        return this.to;
    }
    
    public UUID getPlayer() {
        return this.player;
    }
    
    public Double getCount() {
        return this.count;
    }
    
    public int getId() {
        return this.id;
    }
}
