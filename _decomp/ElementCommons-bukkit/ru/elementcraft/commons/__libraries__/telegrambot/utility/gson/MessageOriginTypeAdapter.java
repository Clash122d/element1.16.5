// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.utility.gson;

import ru.elementcraft.commons.__libraries__.com.google.gson.JsonParseException;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonPrimitive;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonObject;
import ru.elementcraft.commons.__libraries__.telegrambot.model.message.origin.MessageOriginUser;
import ru.elementcraft.commons.__libraries__.telegrambot.model.message.origin.MessageOriginHiddenUser;
import ru.elementcraft.commons.__libraries__.telegrambot.model.message.origin.MessageOriginChat;
import ru.elementcraft.commons.__libraries__.telegrambot.model.message.origin.MessageOriginChannel;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonDeserializationContext;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonElement;
import ru.elementcraft.commons.__libraries__.telegrambot.model.message.origin.MessageOrigin;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonDeserializer;

public class MessageOriginTypeAdapter implements JsonDeserializer<MessageOrigin>
{
    @Override
    public MessageOrigin deserialize(final JsonElement element, final Type type, final JsonDeserializationContext context) throws JsonParseException {
        final JsonObject object = element.getAsJsonObject();
        final JsonPrimitive primitive = object.getAsJsonPrimitive("type");
        final String discriminator = (primitive != null) ? primitive.getAsString() : "unknown";
        if ("channel".equals(discriminator)) {
            return context.deserialize(object, MessageOriginChannel.class);
        }
        if ("chat".equals(discriminator)) {
            return context.deserialize(object, MessageOriginChat.class);
        }
        if ("hidden_user".equals(discriminator)) {
            return context.deserialize(object, MessageOriginHiddenUser.class);
        }
        if ("user".equals(discriminator)) {
            return context.deserialize(object, MessageOriginUser.class);
        }
        return new MessageOrigin(discriminator);
    }
}
