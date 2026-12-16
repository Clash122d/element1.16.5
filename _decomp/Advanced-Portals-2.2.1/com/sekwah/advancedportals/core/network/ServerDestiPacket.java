// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.network;

import com.sekwah.advancedportals.shadowed.guava.io.ByteArrayDataInput;
import com.sekwah.advancedportals.shadowed.guava.io.ByteArrayDataOutput;
import com.sekwah.advancedportals.shadowed.guava.io.ByteStreams;

public class ServerDestiPacket implements Packet
{
    private final String destination;
    
    public ServerDestiPacket(final String destination) {
        this.destination = destination;
    }
    
    @Override
    public byte[] encode() {
        final ByteArrayDataOutput buffer = ByteStreams.newDataOutput();
        buffer.writeUTF("server:destination");
        buffer.writeUTF(this.destination);
        return buffer.toByteArray();
    }
    
    public static ServerDestiPacket decode(final ByteArrayDataInput buffer) {
        return new ServerDestiPacket(buffer.readUTF());
    }
    
    public String getDestination() {
        return this.destination;
    }
}
