// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.network.impl;

import java.io.IOException;
import org.by1337.bauction.network.ByteBuffer;
import org.by1337.bauction.network.PacketType;
import org.by1337.bauction.db.kernel.User;
import org.by1337.bauction.network.Packet;

public class PacketUpdateUser extends Packet
{
    private User user;
    
    public PacketUpdateUser(final User user) {
        super(PacketType.UPDATE_USER);
        this.user = user;
    }
    
    public PacketUpdateUser() {
        super(PacketType.UPDATE_USER);
    }
    
    @Override
    public void write(final ByteBuffer buffer) {
        try {
            final byte[] arr = this.user.getBytes();
            buffer.writeVarInt(arr.length);
            buffer.writeBytes(arr);
        }
        catch (final IOException e) {
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public void read(final ByteBuffer buffer) {
        try {
            final byte[] arr = new byte[buffer.readVarInt()];
            buffer.readBytes(arr);
            this.user = User.fromBytes(arr);
        }
        catch (final IOException e) {
            throw new RuntimeException(e);
        }
    }
    
    public User getUser() {
        return this.user;
    }
}
