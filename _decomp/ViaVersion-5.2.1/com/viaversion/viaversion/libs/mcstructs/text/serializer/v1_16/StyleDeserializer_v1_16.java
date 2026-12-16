// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_16;

import com.viaversion.viaversion.libs.gson.JsonParseException;
import com.viaversion.viaversion.libs.gson.JsonObject;
import com.viaversion.viaversion.libs.gson.JsonSyntaxException;
import com.viaversion.viaversion.libs.mcstructs.core.Identifier;
import com.viaversion.viaversion.libs.mcstructs.text.events.hover.AHoverEvent;
import com.viaversion.viaversion.libs.mcstructs.text.events.click.ClickEvent;
import com.viaversion.viaversion.libs.mcstructs.text.events.click.ClickEventAction;
import com.viaversion.viaversion.libs.mcstructs.core.TextFormatting;
import com.viaversion.viaversion.libs.mcstructs.text.utils.JsonUtils;
import com.viaversion.viaversion.libs.gson.JsonDeserializationContext;
import java.lang.reflect.Type;
import com.viaversion.viaversion.libs.gson.JsonElement;
import com.viaversion.viaversion.libs.mcstructs.text.Style;
import com.viaversion.viaversion.libs.gson.JsonDeserializer;

public class StyleDeserializer_v1_16 implements JsonDeserializer<Style>
{
    @Override
    public Style deserialize(final JsonElement json, final Type typeOfT, final JsonDeserializationContext context) throws JsonParseException {
        if (!json.isJsonObject()) {
            return null;
        }
        final JsonObject rawStyle = json.getAsJsonObject();
        if (rawStyle == null) {
            return null;
        }
        final Style style = new Style();
        if (rawStyle.has("bold")) {
            style.setBold(rawStyle.get("bold").getAsBoolean());
        }
        if (rawStyle.has("italic")) {
            style.setItalic(rawStyle.get("italic").getAsBoolean());
        }
        if (rawStyle.has("underlined")) {
            style.setUnderlined(rawStyle.get("underlined").getAsBoolean());
        }
        if (rawStyle.has("strikethrough")) {
            style.setStrikethrough(rawStyle.get("strikethrough").getAsBoolean());
        }
        if (rawStyle.has("obfuscated")) {
            style.setObfuscated(rawStyle.get("obfuscated").getAsBoolean());
        }
        if (rawStyle.has("color")) {
            style.setFormatting(TextFormatting.parse(JsonUtils.getString(rawStyle, "color")));
        }
        if (rawStyle.has("insertion")) {
            style.setInsertion(JsonUtils.getString(rawStyle, "insertion", null));
        }
        if (rawStyle.has("clickEvent")) {
            final JsonObject rawClickEvent = JsonUtils.getJsonObject(rawStyle, "clickEvent");
            final String rawAction = JsonUtils.getString(rawClickEvent, "action");
            ClickEventAction action = null;
            final String value = JsonUtils.getString(rawClickEvent, "value");
            if (rawAction != null) {
                action = ClickEventAction.getByName(rawAction);
            }
            if (action != null && value != null && action.isUserDefinable()) {
                style.setClickEvent(new ClickEvent(action, value));
            }
        }
        if (rawStyle.has("hoverEvent")) {
            final JsonObject rawHoverEvent = JsonUtils.getJsonObject(rawStyle, "hoverEvent");
            final AHoverEvent hoverEvent = context.deserialize(rawHoverEvent, AHoverEvent.class);
            if (hoverEvent != null && hoverEvent.getAction().isUserDefinable()) {
                style.setHoverEvent(hoverEvent);
            }
        }
        if (rawStyle.has("font")) {
            final String font = JsonUtils.getString(rawStyle, "font");
            try {
                style.setFont(Identifier.of(font));
            }
            catch (final Throwable t) {
                throw new JsonSyntaxException("Invalid font name: " + font);
            }
        }
        return style;
    }
}
