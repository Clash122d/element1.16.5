// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.network.impl;

import java.io.IOException;
import org.by1337.bauction.network.ByteBuffer;
import org.by1337.bauction.network.PacketType;
import org.by1337.bauction.db.kernel.UnsoldItem;
import org.by1337.bauction.network.Packet;

public class PacketAddUnsoldItem extends Packet
{
    private UnsoldItem unsoldItem;
    
    public PacketAddUnsoldItem(final UnsoldItem unsoldItem) {
        super(PacketType.ADD_UNSOLD_ITEM);
        this.unsoldItem = unsoldItem;
    }
    
    public PacketAddUnsoldItem() {
        super(PacketType.ADD_UNSOLD_ITEM);
    }
    
    @Override
    public void write(final ByteBuffer buffer) {
        try {
            final byte[] arr = this.unsoldItem.getBytes();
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
            this.unsoldItem = UnsoldItem.fromBytes(arr);
        }
        catch (final IOException e) {
            throw new RuntimeException(e);
        }
    }
    
    public UnsoldItem getUnsoldItem() {
        return this.unsoldItem;
    }
}
