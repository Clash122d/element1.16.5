// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_16;

import com.viaversion.viaversion.libs.gson.JsonObject;
import com.viaversion.viaversion.libs.gson.JsonElement;
import com.viaversion.viaversion.libs.gson.JsonSerializationContext;
import java.lang.reflect.Type;
import com.viaversion.viaversion.libs.mcstructs.text.Style;
import com.viaversion.viaversion.libs.gson.JsonSerializer;

public class StyleSerializer_v1_16 implements JsonSerializer<Style>
{
    @Override
    public JsonElement serialize(final Style src, final Type typeOfSrc, final JsonSerializationContext context) {
        if (src.isEmpty()) {
            return null;
        }
        final JsonObject serializedStyle = new JsonObject();
        if (src.getBold() != null) {
            serializedStyle.addProperty("bold", src.isBold());
        }
        if (src.getItalic() != null) {
            serializedStyle.addProperty("italic", src.isItalic());
        }
        if (src.getUnderlined() != null) {
            serializedStyle.addProperty("underlined", src.isUnderlined());
        }
        if (src.getStrikethrough() != null) {
            serializedStyle.addProperty("strikethrough", src.isStrikethrough());
        }
        if (src.getObfuscated() != null) {
            serializedStyle.addProperty("obfuscated", src.isObfuscated());
        }
        if (src.getColor() != null) {
            serializedStyle.addProperty("color", src.getColor().serialize());
        }
        if (src.getInsertion() != null) {
            serializedStyle.add("insertion", context.serialize(src.getInsertion()));
        }
        if (src.getClickEvent() != null) {
            final JsonObject clickEvent = new JsonObject();
            clickEvent.addProperty("action", src.getClickEvent().getAction().getName());
            clickEvent.addProperty("value", src.getClickEvent().getValue());
            serializedStyle.add("clickEvent", clickEvent);
        }
        if (src.getHoverEvent() != null) {
            serializedStyle.add("hoverEvent", context.serialize(src.getHoverEvent()));
        }
        if (src.getFont() != null) {
            serializedStyle.addProperty("font", src.getFont().get());
        }
        return serializedStyle;
    }
}
