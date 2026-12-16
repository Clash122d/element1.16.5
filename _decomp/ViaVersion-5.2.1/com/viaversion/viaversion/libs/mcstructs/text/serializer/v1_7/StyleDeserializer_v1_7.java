// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_7;

import com.viaversion.viaversion.libs.gson.JsonParseException;
import com.viaversion.viaversion.libs.gson.JsonPrimitive;
import com.viaversion.viaversion.libs.gson.JsonObject;
import com.viaversion.viaversion.libs.mcstructs.text.events.hover.AHoverEvent;
import com.viaversion.viaversion.libs.mcstructs.text.events.hover.impl.TextHoverEvent;
import com.viaversion.viaversion.libs.mcstructs.text.events.hover.HoverEventAction;
import com.viaversion.viaversion.libs.mcstructs.text.ATextComponent;
import com.viaversion.viaversion.libs.mcstructs.text.events.click.ClickEvent;
import com.viaversion.viaversion.libs.mcstructs.text.events.click.ClickEventAction;
import com.viaversion.viaversion.libs.mcstructs.core.TextFormatting;
import com.viaversion.viaversion.libs.gson.JsonDeserializationContext;
import java.lang.reflect.Type;
import com.viaversion.viaversion.libs.gson.JsonElement;
import com.viaversion.viaversion.libs.mcstructs.text.Style;
import com.viaversion.viaversion.libs.gson.JsonDeserializer;

public class StyleDeserializer_v1_7 implements JsonDeserializer<Style>
{
    @Override
    public Style deserialize(final JsonElement json, final Type typeOfT, final JsonDeserializationContext context) throws JsonParseException {
        if (json.isJsonObject()) {
            final JsonObject rawStyle = json.getAsJsonObject();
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
                style.setFormatting(TextFormatting.getByName(rawStyle.get("color").getAsString()));
            }
            if (rawStyle.has("clickEvent")) {
                final JsonObject rawClickEvent = rawStyle.getAsJsonObject("clickEvent");
                if (rawClickEvent != null) {
                    final JsonPrimitive rawAction = rawClickEvent.getAsJsonPrimitive("action");
                    final JsonPrimitive rawValue = rawClickEvent.getAsJsonPrimitive("value");
                    ClickEventAction action = null;
                    String value = null;
                    if (rawAction != null) {
                        action = ClickEventAction.getByName(rawAction.getAsString());
                    }
                    if (rawValue != null) {
                        value = rawValue.getAsString();
                    }
                    if (action != null && value != null && action.isUserDefinable()) {
                        style.setClickEvent(new ClickEvent(action, value));
                    }
                }
            }
            if (rawStyle.has("hoverEvent")) {
                final JsonObject rawHoverEvent = rawStyle.getAsJsonObject("hoverEvent");
                if (rawHoverEvent != null) {
                    final JsonPrimitive rawAction = rawHoverEvent.getAsJsonPrimitive("action");
                    HoverEventAction action2 = null;
                    final ATextComponent value2 = context.deserialize(rawHoverEvent.get("value"), ATextComponent.class);
                    if (rawAction != null) {
                        action2 = HoverEventAction.getByName(rawAction.getAsString());
                    }
                    if (action2 != null && value2 != null && action2.isUserDefinable()) {
                        style.setHoverEvent(new TextHoverEvent(action2, value2));
                    }
                }
            }
            return style;
        }
        return null;
    }
}
