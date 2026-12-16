// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.config.serializers;

import com.earth2me.essentials.libs.configurate.serialize.SerializationException;
import java.util.UUID;
import com.earth2me.essentials.libs.configurate.ConfigurationNode;
import java.lang.reflect.Type;
import net.essentialsx.api.v2.services.mail.MailMessage;
import com.earth2me.essentials.libs.configurate.serialize.TypeSerializer;

public class MailMessageSerializer implements TypeSerializer<MailMessage>
{
    @Override
    public MailMessage deserialize(final Type type, final ConfigurationNode node) throws SerializationException {
        final boolean legacy = node.node("legacy").getBoolean(true);
        final String rawUuid = node.node("sender-uuid").getString();
        final String uuid = (rawUuid == null || rawUuid.equals("null")) ? null : rawUuid;
        return new MailMessage(node.node("read").getBoolean(false), legacy, legacy ? null : node.node("sender-name").getString(), (uuid == null) ? null : UUID.fromString(uuid), legacy ? 0L : node.node("timestamp").getLong(), legacy ? 0L : node.node("expire").getLong(), node.node("message").getString());
    }
    
    @Override
    public void serialize(final Type type, final MailMessage obj, final ConfigurationNode node) throws SerializationException {
        if (obj == null) {
            node.raw(null);
            return;
        }
        node.node("legacy").set(Boolean.class, obj.isLegacy());
        node.node("read").set(Boolean.class, obj.isRead());
        node.node("message").set(String.class, obj.getMessage());
        if (!obj.isLegacy()) {
            node.node("sender-name").set(String.class, obj.getSenderUsername());
            node.node("sender-uuid").set(String.class, (obj.getSenderUUID() == null) ? "null" : obj.getSenderUUID().toString());
            node.node("timestamp").set(Long.class, obj.getTimeSent());
            node.node("expire").set(Long.class, obj.getTimeExpire());
        }
    }
}
