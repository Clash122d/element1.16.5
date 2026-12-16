// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.config.serializers;

import com.earth2me.essentials.libs.configurate.serialize.SerializationException;
import java.util.regex.Pattern;
import com.earth2me.essentials.libs.configurate.ConfigurationNode;
import java.lang.reflect.Type;
import com.earth2me.essentials.config.entities.CommandCooldown;
import com.earth2me.essentials.libs.configurate.serialize.TypeSerializer;

public class CommandCooldownSerializer implements TypeSerializer<CommandCooldown>
{
    @Override
    public CommandCooldown deserialize(final Type type, final ConfigurationNode node) throws SerializationException {
        try {
            final Pattern pattern = node.node("pattern").get(Pattern.class);
            if (node.node("value").isNull()) {
                return null;
            }
            final Long longValue = node.node("value").getLong();
            final CommandCooldown cooldown = new CommandCooldown();
            cooldown.pattern(pattern);
            cooldown.value(longValue);
            return cooldown;
        }
        catch (final SerializationException ex) {
            return null;
        }
    }
    
    @Override
    public void serialize(final Type type, final CommandCooldown obj, final ConfigurationNode node) throws SerializationException {
        if (obj == null || obj.isIncomplete()) {
            node.raw(null);
            return;
        }
        node.node("pattern").set(Pattern.class, obj.pattern());
        node.node("value").set(Long.class, obj.value());
    }
}
