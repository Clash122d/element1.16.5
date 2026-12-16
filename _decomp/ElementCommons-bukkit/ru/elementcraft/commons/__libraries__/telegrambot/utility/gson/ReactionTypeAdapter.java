// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.utility.gson;

import ru.elementcraft.commons.__libraries__.com.google.gson.JsonParseException;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonPrimitive;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonObject;
import ru.elementcraft.commons.__libraries__.telegrambot.model.reaction.ReactionTypePaid;
import ru.elementcraft.commons.__libraries__.telegrambot.model.reaction.ReactionTypeCustomEmoji;
import ru.elementcraft.commons.__libraries__.telegrambot.model.reaction.ReactionTypeEmoji;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonDeserializationContext;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonElement;
import ru.elementcraft.commons.__libraries__.telegrambot.model.reaction.ReactionType;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonDeserializer;

public class ReactionTypeAdapter implements JsonDeserializer<ReactionType>
{
    @Override
    public ReactionType deserialize(final JsonElement element, final Type type, final JsonDeserializationContext context) throws JsonParseException {
        final JsonObject object = element.getAsJsonObject();
        final JsonPrimitive primitive = object.getAsJsonPrimitive("type");
        final String discriminator = (primitive != null) ? primitive.getAsString() : "unknown";
        if ("emoji".equals(discriminator)) {
            return context.deserialize(object, ReactionTypeEmoji.class);
        }
        if ("custom_emoji".equals(discriminator)) {
            return context.deserialize(object, ReactionTypeCustomEmoji.class);
        }
        if ("paid".equals(discriminator)) {
            return context.deserialize(object, ReactionTypePaid.class);
        }
        return new ReactionType(discriminator);
    }
}
