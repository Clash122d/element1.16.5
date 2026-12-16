// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.util;

import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.TextComponentSerializer;
import com.viaversion.viaversion.libs.mcstructs.text.utils.TextUtils;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.LegacyStringDeserializer;
import com.viaversion.viaversion.libs.mcstructs.text.Style;
import com.viaversion.viaversion.libs.mcstructs.text.events.hover.AHoverEvent;
import com.viaversion.viaversion.libs.mcstructs.snbt.SNbtSerializer;
import com.viaversion.viaversion.libs.mcstructs.text.events.hover.impl.TextHoverEvent;
import java.nio.charset.StandardCharsets;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.viaversion.libs.mcstructs.text.ATextComponent;
import java.util.logging.Level;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.libs.gson.JsonElement;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.viaversion.libs.gson.JsonObject;

public final class ComponentUtil
{
    private static final int MAX_UNSIGNED_SHORT = 65535;
    
    public static JsonObject emptyJsonComponent() {
        return plainToJson("");
    }
    
    public static String emptyJsonComponentString() {
        return "{\"text\":\"\"}";
    }
    
    public static JsonObject plainToJson(final String message) {
        final JsonObject object = new JsonObject();
        object.addProperty("text", message);
        return object;
    }
    
    public static JsonElement tagToJson(final Tag tag) {
        try {
            final ATextComponent component = SerializerVersion.V1_20_3.toComponent(tag);
            return (component != null) ? SerializerVersion.V1_19_4.toJson(component) : null;
        }
        catch (final Exception e) {
            if (!Via.getConfig().isSuppressConversionWarnings()) {
                Via.getPlatform().getLogger().log(Level.SEVERE, "Error converting tag: " + tag, (Throwable)e);
            }
            return plainToJson("<error>");
        }
    }
    
    public static Tag jsonToTag(final JsonElement element) {
        if (element == null || element.isJsonNull()) {
            return null;
        }
        try {
            final ATextComponent component = SerializerVersion.V1_19_4.toComponent(element);
            return trimStrings(SerializerVersion.V1_20_3.toTag(component));
        }
        catch (final Exception e) {
            if (!Via.getConfig().isSuppressConversionWarnings()) {
                Via.getPlatform().getLogger().log(Level.SEVERE, "Error converting component: " + element, (Throwable)e);
            }
            return new StringTag("<error>");
        }
    }
    
    private static Tag trimStrings(final Tag input) {
        if (input == null) {
            return null;
        }
        return TagUtil.handleDeep(input, (key, tag) -> {
            if (tag instanceof final StringTag stringTag) {
                final byte[] value = stringTag.getValue().getBytes(StandardCharsets.UTF_8);
                if (value.length > 65535) {
                    stringTag.setValue("{}");
                }
            }
            return tag;
        });
    }
    
    public static String tagToJsonString(final Tag tag) {
        try {
            final ATextComponent component = SerializerVersion.V1_20_5.toComponent(tag);
            return (component != null) ? SerializerVersion.V1_20_3.toString(component) : null;
        }
        catch (final Exception e) {
            if (!Via.getConfig().isSuppressConversionWarnings()) {
                Via.getPlatform().getLogger().log(Level.SEVERE, "Error converting tag: " + tag, (Throwable)e);
            }
            return plainToJson("<error>").toString();
        }
    }
    
    public static Tag jsonStringToTag(final String json) {
        return jsonStringToTag(json, SerializerVersion.V1_20_3, SerializerVersion.V1_20_5);
    }
    
    public static Tag jsonStringToTag(final String json, final SerializerVersion from, final SerializerVersion to) {
        if (json == null) {
            return null;
        }
        return to.toTag(from.jsonSerializer.deserialize(json));
    }
    
    public static JsonElement convertJson(final JsonElement element, final SerializerVersion from, final SerializerVersion to) {
        return (element != null) ? convert(from, to, from.toComponent(element)) : null;
    }
    
    public static JsonElement convertJson(final String json, final SerializerVersion from, final SerializerVersion to) {
        return (json != null) ? convert(from, to, from.toComponent(json)) : null;
    }
    
    public static JsonElement convertJsonOrEmpty(final String json, final SerializerVersion from, final SerializerVersion to) {
        final ATextComponent component = from.toComponent(json);
        if (component == null) {
            return emptyJsonComponent();
        }
        return to.toJson(component);
    }
    
    private static JsonElement convert(final SerializerVersion from, final SerializerVersion to, final ATextComponent component) {
        if (from.ordinal() >= SerializerVersion.V1_16.ordinal() && to.ordinal() < SerializerVersion.V1_16.ordinal()) {
            final Style style = component.getStyle();
            final AHoverEvent hoverEvent = style.getHoverEvent();
            if (hoverEvent != null && !(hoverEvent instanceof TextHoverEvent)) {
                style.setHoverEvent(hoverEvent.toLegacy(to.jsonSerializer, to.snbtSerializer));
            }
        }
        return to.toJson(component);
    }
    
    public static JsonElement legacyToJson(final String message) {
        return SerializerVersion.V1_12.toJson(LegacyStringDeserializer.parse(message, true));
    }
    
    public static String legacyToJsonString(final String message) {
        return legacyToJsonString(message, false);
    }
    
    public static String legacyToJsonString(final String message, final boolean itemData) {
        final ATextComponent component = LegacyStringDeserializer.parse(message, true);
        if (itemData) {
            TextUtils.iterateAll(component, c -> {
                if (!c.getStyle().isEmpty()) {
                    c.setParentStyle(new Style().setItalic(false));
                }
                return;
            });
        }
        return SerializerVersion.V1_12.toString(component);
    }
    
    public static String jsonToLegacy(final String value) {
        return TextComponentSerializer.V1_12.deserializeReader(value).asLegacyFormatString();
    }
    
    public static String jsonToLegacy(final JsonElement value) {
        return SerializerVersion.V1_12.toComponent(value).asLegacyFormatString();
    }
    
    public static CompoundTag deserializeLegacyShowItem(final JsonElement element, final SerializerVersion version) {
        return (CompoundTag)version.toTag(version.toComponent(element).asUnformattedString());
    }
    
    public static CompoundTag deserializeShowItem(final Tag value, final SerializerVersion version) {
        return (CompoundTag)version.toTag(version.toComponent(value).asUnformattedString());
    }
}
