// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.utility.gson;

import ru.elementcraft.commons.__libraries__.com.google.gson.JsonParseException;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonPrimitive;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonObject;
import ru.elementcraft.commons.__libraries__.telegrambot.model.chatbackground.BackgroundTypeChatTheme;
import ru.elementcraft.commons.__libraries__.telegrambot.model.chatbackground.BackgroundTypePattern;
import ru.elementcraft.commons.__libraries__.telegrambot.model.chatbackground.BackgroundTypeWallpaper;
import ru.elementcraft.commons.__libraries__.telegrambot.model.chatbackground.BackgroundTypeFill;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonDeserializationContext;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonElement;
import ru.elementcraft.commons.__libraries__.telegrambot.model.chatbackground.BackgroundType;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonDeserializer;

public class BackgroundTypeAdapter implements JsonDeserializer<BackgroundType>
{
    @Override
    public BackgroundType deserialize(final JsonElement element, final Type type, final JsonDeserializationContext context) throws JsonParseException {
        final JsonObject object = element.getAsJsonObject();
        final JsonPrimitive primitive = object.getAsJsonPrimitive("type");
        final String discriminator = (primitive != null) ? primitive.getAsString() : "unknown";
        if ("fill".equals(discriminator)) {
            return context.deserialize(object, BackgroundTypeFill.class);
        }
        if ("wallpaper".equals(discriminator)) {
            return context.deserialize(object, BackgroundTypeWallpaper.class);
        }
        if ("pattern".equals(discriminator)) {
            return context.deserialize(object, BackgroundTypePattern.class);
        }
        if ("chat_theme".equals(discriminator)) {
            return context.deserialize(object, BackgroundTypeChatTheme.class);
        }
        return new BackgroundType(discriminator);
    }
}
