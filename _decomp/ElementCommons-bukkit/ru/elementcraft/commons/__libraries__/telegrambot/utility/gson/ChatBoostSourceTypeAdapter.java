// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.utility.gson;

import ru.elementcraft.commons.__libraries__.com.google.gson.JsonParseException;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonPrimitive;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonObject;
import ru.elementcraft.commons.__libraries__.telegrambot.model.chatboost.source.ChatBoostSourcePremium;
import ru.elementcraft.commons.__libraries__.telegrambot.model.chatboost.source.ChatBoostSourceGiveaway;
import ru.elementcraft.commons.__libraries__.telegrambot.model.chatboost.source.ChatBoostSourceGiftCode;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonDeserializationContext;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonElement;
import ru.elementcraft.commons.__libraries__.telegrambot.model.chatboost.source.ChatBoostSource;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonDeserializer;

public class ChatBoostSourceTypeAdapter implements JsonDeserializer<ChatBoostSource>
{
    @Override
    public ChatBoostSource deserialize(final JsonElement element, final Type type, final JsonDeserializationContext context) throws JsonParseException {
        final JsonObject object = element.getAsJsonObject();
        final JsonPrimitive primitive = object.getAsJsonPrimitive("source");
        final String discriminator = (primitive != null) ? primitive.getAsString() : "unknown";
        if ("gift_code".equals(discriminator)) {
            return context.deserialize(object, ChatBoostSourceGiftCode.class);
        }
        if ("giveaway".equals(discriminator)) {
            return context.deserialize(object, ChatBoostSourceGiveaway.class);
        }
        if ("premium".equals(discriminator)) {
            return context.deserialize(object, ChatBoostSourcePremium.class);
        }
        return new ChatBoostSource(discriminator);
    }
}
