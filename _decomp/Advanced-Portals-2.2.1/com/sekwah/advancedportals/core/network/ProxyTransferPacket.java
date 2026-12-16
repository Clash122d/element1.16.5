// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.network;

import com.sekwah.advancedportals.shadowed.guava.io.ByteArrayDataInput;
import com.sekwah.advancedportals.shadowed.guava.io.ByteArrayDataOutput;
import com.sekwah.advancedportals.shadowed.guava.io.ByteStreams;

public class ProxyTransferPacket implements Packet
{
    private final String serverName;
    
    public ProxyTransferPacket(final String serverName) {
        this.serverName = serverName;
    }
    
    @Override
    public byte[] encode() {
        final ByteArrayDataOutput buffer = ByteStreams.newDataOutput();
        buffer.writeUTF("proxy:transfer");
        buffer.writeUTF(this.serverName);
        return buffer.toByteArray();
    }
    
    public static ProxyTransferPacket decode(final ByteArrayDataInput buffer) {
        return new ProxyTransferPacket(buffer.readUTF());
    }
    
    public String getServerName() {
        return this.serverName;
    }
}
