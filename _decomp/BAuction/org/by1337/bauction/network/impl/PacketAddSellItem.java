// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.network.impl;

import java.io.IOException;
import org.by1337.bauction.network.ByteBuffer;
import org.by1337.bauction.network.PacketType;
import org.by1337.bauction.db.kernel.SellItem;
import org.by1337.bauction.network.Packet;

public class PacketAddSellItem extends Packet
{
    private SellItem sellItem;
    
    public PacketAddSellItem(final SellItem sellItem) {
        super(PacketType.ADD_SELL_ITEM);
        this.sellItem = sellItem;
    }
    
    public PacketAddSellItem() {
        super(PacketType.ADD_SELL_ITEM);
    }
    
    @Override
    public void write(final ByteBuffer buffer) {
        try {
            final byte[] arr = this.sellItem.getBytes();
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
            this.sellItem = SellItem.fromBytes(arr);
        }
        catch (final IOException e) {
            throw new RuntimeException(e);
        }
    }
    
    public SellItem getSellItem() {
        return this.sellItem;
    }
}
