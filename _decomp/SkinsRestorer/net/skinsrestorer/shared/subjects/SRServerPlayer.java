// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.subjects;

import java.io.IOException;
import java.io.DataOutputStream;
import net.skinsrestorer.shared.utils.DataStreamConsumer;

public interface SRServerPlayer extends SRPlayer
{
    void closeInventory();
    
    default void requestSkinsFromProxy(final int page) {
        this.sendToMessageChannel(out -> {
            out.writeUTF("getSkins");
            out.writeUTF(this.getName());
            out.writeInt(page);
        });
    }
    
    default void sendToMessageChannel(final DataStreamConsumer consumer) {
        this.sendToMessageChannel(consumer.toByteArray());
    }
    
    void sendToMessageChannel(final byte[] data);
}
