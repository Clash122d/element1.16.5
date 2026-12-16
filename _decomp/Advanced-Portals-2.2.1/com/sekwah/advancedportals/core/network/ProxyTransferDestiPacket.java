// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.network;

import com.sekwah.advancedportals.shadowed.guava.io.ByteArrayDataInput;
import com.sekwah.advancedportals.shadowed.guava.io.ByteArrayDataOutput;
import com.sekwah.advancedportals.shadowed.guava.io.ByteStreams;

public class ProxyTransferDestiPacket implements Packet
{
    private final String serverName;
    private final String destination;
    
    public ProxyTransferDestiPacket(final String serverName, final String destination) {
        this.serverName = serverName;
        this.destination = destination;
    }
    
    @Override
    public byte[] encode() {
        final ByteArrayDataOutput buffer = ByteStreams.newDataOutput();
        buffer.writeUTF("proxy:transfer_desti");
        buffer.writeUTF(this.serverName);
        buffer.writeUTF(this.destination);
        return buffer.toByteArray();
    }
    
    public static ProxyTransferDestiPacket decode(final ByteArrayDataInput buffer) {
        return new ProxyTransferDestiPacket(buffer.readUTF(), buffer.readUTF());
    }
    
    public String getServerName() {
        return this.serverName;
    }
    
    public String getDestination() {
        return this.destination;
    }
}
