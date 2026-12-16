// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.network;

import com.sekwah.advancedportals.shadowed.guava.io.ByteArrayDataInput;
import com.sekwah.advancedportals.shadowed.guava.io.ByteArrayDataOutput;
import com.sekwah.advancedportals.shadowed.guava.io.ByteStreams;

public class ProxyCommandPacket implements Packet
{
    private final String command;
    
    public ProxyCommandPacket(final String command) {
        this.command = command;
    }
    
    @Override
    public byte[] encode() {
        final ByteArrayDataOutput buffer = ByteStreams.newDataOutput();
        buffer.writeUTF("proxy:command");
        buffer.writeUTF(this.command);
        return buffer.toByteArray();
    }
    
    public static ProxyCommandPacket decode(final ByteArrayDataInput buffer) {
        return new ProxyCommandPacket(buffer.readUTF());
    }
    
    public String getCommand() {
        return this.command;
    }
}
