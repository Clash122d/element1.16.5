// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.utility.gson;

import ru.elementcraft.commons.__libraries__.com.google.gson.JsonParseException;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonPrimitive;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonObject;
import ru.elementcraft.commons.__libraries__.telegrambot.model.paidmedia.PaidMediaVideo;
import ru.elementcraft.commons.__libraries__.telegrambot.model.paidmedia.PaidMediaPhoto;
import ru.elementcraft.commons.__libraries__.telegrambot.model.paidmedia.PaidMediaPreview;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonDeserializationContext;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonElement;
import ru.elementcraft.commons.__libraries__.telegrambot.model.paidmedia.PaidMedia;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonDeserializer;

public class PaidMediaTypeAdapter implements JsonDeserializer<PaidMedia>
{
    @Override
    public PaidMedia deserialize(final JsonElement element, final Type type, final JsonDeserializationContext context) throws JsonParseException {
        final JsonObject object = element.getAsJsonObject();
        final JsonPrimitive primitive = object.getAsJsonPrimitive("type");
        final String discriminator = (primitive != null) ? primitive.getAsString() : "unknown";
        if ("preview".equals(discriminator)) {
            return context.deserialize(object, PaidMediaPreview.class);
        }
        if ("photo".equals(discriminator)) {
            return context.deserialize(object, PaidMediaPhoto.class);
        }
        if ("video".equals(discriminator)) {
            return context.deserialize(object, PaidMediaVideo.class);
        }
        return new PaidMedia(discriminator);
    }
}
