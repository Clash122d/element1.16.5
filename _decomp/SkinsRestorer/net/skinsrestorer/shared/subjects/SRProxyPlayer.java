// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.subjects;

import java.io.IOException;
import java.io.DataOutputStream;
import net.skinsrestorer.shared.utils.DataStreamConsumer;
import net.skinsrestorer.api.property.SkinProperty;
import net.skinsrestorer.shared.utils.MessageProtocolUtil;
import java.util.Map;
import java.util.Optional;

public interface SRProxyPlayer extends SRPlayer
{
    Optional<String> getCurrentServer();
    
    default void sendPage(final int page, final Map<String, String> skins) {
        this.sendToMessageChannel(out -> {
            out.writeUTF("returnSkinsV3");
            out.writeUTF(this.getName());
            out.writeInt(page);
            final byte[] ba = MessageProtocolUtil.convertToByteArray(skins);
            out.writeShort(ba.length);
            out.write(ba);
        });
    }
    
    default void sendUpdateRequest(final SkinProperty textures) {
        this.sendToMessageChannel(out -> {
            out.writeUTF("SkinUpdateV2");
            if (textures != null) {
                out.writeUTF(textures.getValue());
                out.writeUTF(textures.getSignature());
            }
        });
    }
    
    default void sendToMessageChannel(final DataStreamConsumer consumer) {
        this.sendToMessageChannel(consumer.toByteArray());
    }
    
    void sendToMessageChannel(final byte[] data);
}
