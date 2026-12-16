// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.network.impl;

import org.by1337.bauction.network.ByteBuffer;
import org.by1337.bauction.network.PacketType;
import org.by1337.bauction.placeholder.SerializableTextPlaceholder;
import org.by1337.bauction.event.EventType;
import java.util.UUID;
import org.by1337.bauction.network.Packet;

public class PacketCallEvent extends Packet
{
    private UUID forPlayer;
    private EventType eventType;
    private SerializableTextPlaceholder placeholder;
    
    public PacketCallEvent(final UUID forPlayer, final EventType eventType, final SerializableTextPlaceholder placeholder) {
        super(PacketType.CALL_EVENT);
        this.eventType = eventType;
        this.forPlayer = forPlayer;
        this.placeholder = placeholder;
    }
    
    public PacketCallEvent() {
        super(PacketType.CALL_EVENT);
    }
    
    @Override
    public void write(final ByteBuffer buffer) {
        buffer.writeUUID(this.forPlayer);
        buffer.writeByte(this.eventType.ordinal());
        this.placeholder.write(buffer);
    }
    
    @Override
    public void read(final ByteBuffer buffer) {
        this.forPlayer = buffer.readUUID();
        this.eventType = EventType.values()[buffer.readByte()];
        (this.placeholder = new SerializableTextPlaceholder()).read(buffer);
    }
    
    public UUID forPlayer() {
        return this.forPlayer;
    }
    
    public SerializableTextPlaceholder placeholder() {
        return this.placeholder;
    }
    
    public EventType eventType() {
        return this.eventType;
    }
    
    @Override
    public String toString() {
        return "PacketCallEvent{forPlayer=" + String.valueOf(this.forPlayer) + ", eventType=" + String.valueOf(this.eventType) + ", placeholder=" + String.valueOf(this.placeholder);
    }
}
