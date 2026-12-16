// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.network.impl;

import org.by1337.bauction.network.ByteBuffer;
import org.by1337.bauction.network.PacketType;
import java.util.UUID;
import org.by1337.bauction.network.Packet;

public class PacketSendMessage extends Packet
{
    private String message;
    private UUID receiver;
    
    public PacketSendMessage(final String message, final UUID receiver) {
        super(PacketType.SEND_MESSAGE);
        this.message = message;
        this.receiver = receiver;
    }
    
    public PacketSendMessage() {
        super(PacketType.SEND_MESSAGE);
    }
    
    @Override
    public void write(final ByteBuffer buffer) {
        buffer.writeUtf(this.message);
        buffer.writeUUID(this.receiver);
    }
    
    @Override
    public void read(final ByteBuffer buffer) {
        this.message = buffer.readUtf();
        this.receiver = buffer.readUUID();
    }
    
    public String getMessage() {
        return this.message;
    }
    
    public UUID getReceiver() {
        return this.receiver;
    }
}
