// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.utility.gson;

import ru.elementcraft.commons.__libraries__.com.google.gson.JsonParseException;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonPrimitive;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonObject;
import ru.elementcraft.commons.__libraries__.telegrambot.model.Message;
import ru.elementcraft.commons.__libraries__.telegrambot.model.message.InaccessibleMessage;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonDeserializationContext;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonElement;
import ru.elementcraft.commons.__libraries__.telegrambot.model.message.MaybeInaccessibleMessage;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonDeserializer;

public class MaybeInaccessibleMessageTypeAdapter implements JsonDeserializer<MaybeInaccessibleMessage>
{
    @Override
    public MaybeInaccessibleMessage deserialize(final JsonElement element, final Type type, final JsonDeserializationContext context) throws JsonParseException {
        final JsonObject object = element.getAsJsonObject();
        final JsonPrimitive discriminator = object.getAsJsonPrimitive("date");
        if (discriminator != null && !discriminator.isJsonNull() && discriminator.getAsInt() != InaccessibleMessage.INACCESSIBLE_MESSAGE_DATE) {
            return context.deserialize(object, Message.class);
        }
        return context.deserialize(object, InaccessibleMessage.class);
    }
}
