// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.network.impl;

import org.by1337.bauction.util.id.CUniqueName;
import org.by1337.bauction.network.ByteBuffer;
import org.by1337.bauction.network.PacketType;
import org.by1337.bauction.api.util.UniqueName;
import org.by1337.bauction.network.Packet;

public class PacketRemoveUnsoldItem extends Packet
{
    private UniqueName name;
    
    public PacketRemoveUnsoldItem(final UniqueName name) {
        super(PacketType.REMOVE_UNSOLD_ITEM);
        this.name = name;
    }
    
    public PacketRemoveUnsoldItem() {
        super(PacketType.REMOVE_UNSOLD_ITEM);
    }
    
    @Override
    public void write(final ByteBuffer buffer) {
        buffer.writeUtf(this.name.getKey());
    }
    
    @Override
    public void read(final ByteBuffer buffer) {
        this.name = new CUniqueName(buffer.readUtf());
    }
    
    public UniqueName getName() {
        return this.name;
    }
}
