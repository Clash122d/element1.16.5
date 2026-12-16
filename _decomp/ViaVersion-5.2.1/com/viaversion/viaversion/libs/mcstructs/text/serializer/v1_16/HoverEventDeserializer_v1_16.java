// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_16;

import com.viaversion.viaversion.libs.gson.JsonSyntaxException;
import com.viaversion.viaversion.libs.mcstructs.snbt.exceptions.SNbtDeserializeException;
import com.viaversion.nbt.tag.ByteTag;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.viaversion.libs.mcstructs.text.events.hover.impl.EntityHoverEvent;
import java.util.UUID;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.libs.mcstructs.text.events.hover.impl.ItemHoverEvent;
import com.viaversion.viaversion.libs.mcstructs.core.Identifier;
import com.viaversion.viaversion.libs.mcstructs.text.events.hover.impl.TextHoverEvent;
import com.viaversion.viaversion.libs.gson.JsonParseException;
import com.viaversion.viaversion.libs.mcstructs.text.ATextComponent;
import com.viaversion.viaversion.libs.gson.JsonObject;
import com.viaversion.viaversion.libs.mcstructs.text.events.hover.HoverEventAction;
import com.viaversion.viaversion.libs.mcstructs.text.utils.JsonUtils;
import com.viaversion.viaversion.libs.gson.JsonDeserializationContext;
import java.lang.reflect.Type;
import com.viaversion.viaversion.libs.gson.JsonElement;
import com.viaversion.viaversion.libs.mcstructs.snbt.SNbtSerializer;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.TextComponentSerializer;
import com.viaversion.viaversion.libs.mcstructs.text.events.hover.AHoverEvent;
import com.viaversion.viaversion.libs.gson.JsonDeserializer;

public class HoverEventDeserializer_v1_16 implements JsonDeserializer<AHoverEvent>
{
    protected final TextComponentSerializer textComponentSerializer;
    protected final SNbtSerializer<?> sNbtSerializer;
    
    public HoverEventDeserializer_v1_16(final TextComponentSerializer textComponentSerializer, final SNbtSerializer<?> sNbtSerializer) {
        this.textComponentSerializer = textComponentSerializer;
        this.sNbtSerializer = sNbtSerializer;
    }
    
    @Override
    public AHoverEvent deserialize(final JsonElement json, final Type typeOfT, final JsonDeserializationContext context) throws JsonParseException {
        if (!json.isJsonObject()) {
            return null;
        }
        final JsonObject rawHoverEvent = json.getAsJsonObject();
        if (rawHoverEvent == null) {
            return null;
        }
        final String rawAction = JsonUtils.getString(rawHoverEvent, "action", null);
        if (rawAction == null) {
            return null;
        }
        final HoverEventAction action = HoverEventAction.getByName(rawAction);
        if (action == null) {
            return null;
        }
        final JsonElement rawContents = rawHoverEvent.get("contents");
        if (rawContents != null) {
            return this.deserialize(action, rawContents);
        }
        final ATextComponent text = this.textComponentSerializer.deserialize(rawHoverEvent.get("value"));
        if (text == null) {
            return null;
        }
        return this.deserializeLegacy(action, text);
    }
    
    protected AHoverEvent deserialize(final HoverEventAction action, final JsonElement contents) {
        switch (action) {
            case SHOW_TEXT: {
                return new TextHoverEvent(action, this.textComponentSerializer.deserialize(contents));
            }
            case SHOW_ITEM: {
                if (contents.isJsonPrimitive()) {
                    return new ItemHoverEvent(action, Identifier.of(contents.getAsString()), 1, null);
                }
                final JsonObject rawItem = JsonUtils.getJsonObject(contents, "item");
                final Identifier item = Identifier.of(JsonUtils.getString(rawItem, "id"));
                final int count = JsonUtils.getInt(rawItem, "count", 1);
                if (rawItem.has("tag")) {
                    final String rawTag = JsonUtils.getString(rawItem, "tag");
                    return new ItemHoverEvent(action, item, count, (CompoundTag)this.sNbtSerializer.tryDeserialize(rawTag));
                }
                return new ItemHoverEvent(action, item, count, null);
            }
            case SHOW_ENTITY: {
                if (!contents.isJsonObject()) {
                    return null;
                }
                final JsonObject rawEntity = contents.getAsJsonObject();
                final Identifier entityType = Identifier.of(JsonUtils.getString(rawEntity, "type"));
                final UUID uuid = UUID.fromString(JsonUtils.getString(rawEntity, "id"));
                final ATextComponent name = this.textComponentSerializer.deserialize(rawEntity.get("name"));
                return new EntityHoverEvent(action, entityType, uuid, name);
            }
            default: {
                return null;
            }
        }
    }
    
    protected AHoverEvent deserializeLegacy(final HoverEventAction action, final ATextComponent text) {
        switch (action) {
            case SHOW_TEXT: {
                return new TextHoverEvent(action, text);
            }
            case SHOW_ITEM: {
                final CompoundTag rawTag = (CompoundTag)this.sNbtSerializer.tryDeserialize(text.asUnformattedString());
                if (rawTag == null) {
                    return null;
                }
                final Identifier id = Identifier.of((rawTag.get("id") instanceof StringTag) ? ((StringTag)rawTag.get("id")).getValue() : "");
                final int count = (rawTag.get("count") instanceof ByteTag) ? ((ByteTag)rawTag.get("count")).asByte() : 0;
                CompoundTag tag = null;
                if (rawTag.get("tag") instanceof CompoundTag) {
                    tag = (CompoundTag)((rawTag.get("tag") instanceof CompoundTag) ? rawTag.get("tag") : new CompoundTag());
                }
                return new ItemHoverEvent(action, id, count, tag);
            }
            case SHOW_ENTITY: {
                try {
                    final CompoundTag rawEntity = (CompoundTag)this.sNbtSerializer.deserialize(text.asUnformattedString());
                    final ATextComponent name = this.textComponentSerializer.deserialize((rawEntity.get("name") instanceof StringTag) ? ((StringTag)rawEntity.get("name")).getValue() : "");
                    final Identifier entityType = Identifier.of((rawEntity.get("type") instanceof StringTag) ? ((StringTag)rawEntity.get("type")).getValue() : "");
                    final UUID uuid = UUID.fromString((rawEntity.get("id") instanceof StringTag) ? ((StringTag)rawEntity.get("id")).getValue() : "");
                    return new EntityHoverEvent(action, entityType, uuid, name);
                }
                catch (final SNbtDeserializeException | JsonSyntaxException ignored) {
                    return null;
                }
                break;
            }
        }
        return null;
    }
}
