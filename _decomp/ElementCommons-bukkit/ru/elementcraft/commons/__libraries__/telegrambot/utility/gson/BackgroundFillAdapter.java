// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.utility.gson;

import ru.elementcraft.commons.__libraries__.com.google.gson.JsonParseException;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonPrimitive;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonObject;
import ru.elementcraft.commons.__libraries__.telegrambot.model.chatbackground.BackgroundFillFreeformGradient;
import ru.elementcraft.commons.__libraries__.telegrambot.model.chatbackground.BackgroundFillGradient;
import ru.elementcraft.commons.__libraries__.telegrambot.model.chatbackground.BackgroundFillSolid;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonDeserializationContext;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonElement;
import ru.elementcraft.commons.__libraries__.telegrambot.model.chatbackground.BackgroundFill;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonDeserializer;

public class BackgroundFillAdapter implements JsonDeserializer<BackgroundFill>
{
    @Override
    public BackgroundFill deserialize(final JsonElement element, final Type type, final JsonDeserializationContext context) throws JsonParseException {
        final JsonObject object = element.getAsJsonObject();
        final JsonPrimitive primitive = object.getAsJsonPrimitive("type");
        final String discriminator = (primitive != null) ? primitive.getAsString() : "unknown";
        if ("solid".equals(discriminator)) {
            return context.deserialize(object, BackgroundFillSolid.class);
        }
        if ("gradient".equals(discriminator)) {
            return context.deserialize(object, BackgroundFillGradient.class);
        }
        if ("freeform_gradient".equals(discriminator)) {
            return context.deserialize(object, BackgroundFillFreeformGradient.class);
        }
        return new BackgroundFill(discriminator);
    }
}
