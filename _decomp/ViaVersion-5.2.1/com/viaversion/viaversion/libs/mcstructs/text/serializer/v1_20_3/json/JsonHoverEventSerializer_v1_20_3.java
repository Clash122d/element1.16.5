// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_20_3.json;

import com.viaversion.viaversion.libs.gson.JsonPrimitive;
import java.util.UUID;
import com.viaversion.nbt.tag.ByteTag;
import com.viaversion.viaversion.libs.mcstructs.core.Identifier;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.viaversion.libs.mcstructs.text.events.hover.HoverEventAction;
import com.viaversion.viaversion.libs.gson.JsonArray;
import com.viaversion.viaversion.libs.mcstructs.text.events.hover.impl.EntityHoverEvent;
import com.viaversion.viaversion.libs.mcstructs.snbt.exceptions.SNbtSerializeException;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.viaversion.libs.mcstructs.text.events.hover.impl.ItemHoverEvent;
import com.viaversion.viaversion.libs.mcstructs.text.events.hover.impl.TextHoverEvent;
import com.viaversion.viaversion.libs.gson.JsonObject;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.libs.mcstructs.snbt.SNbtSerializer;
import com.viaversion.viaversion.libs.mcstructs.text.ATextComponent;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.TextComponentCodec;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_20_3.CodecUtils_v1_20_3;
import com.viaversion.viaversion.libs.mcstructs.text.events.hover.AHoverEvent;
import com.viaversion.viaversion.libs.gson.JsonElement;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.ITypedSerializer;

public class JsonHoverEventSerializer_v1_20_3 implements ITypedSerializer<JsonElement, AHoverEvent>, CodecUtils_v1_20_3
{
    private static final String ACTION = "action";
    private static final String CONTENTS = "contents";
    private static final String VALUE = "value";
    private final TextComponentCodec codec;
    private final ITypedSerializer<JsonElement, ATextComponent> textSerializer;
    private final SNbtSerializer<CompoundTag> sNbtSerializer;
    
    public JsonHoverEventSerializer_v1_20_3(final TextComponentCodec codec, final ITypedSerializer<JsonElement, ATextComponent> textSerializer, final SNbtSerializer<CompoundTag> sNbtSerializer) {
        this.codec = codec;
        this.textSerializer = textSerializer;
        this.sNbtSerializer = sNbtSerializer;
    }
    
    @Override
    public JsonElement serialize(final AHoverEvent object) {
        final JsonObject out = new JsonObject();
        out.addProperty("action", object.getAction().getName());
        if (object instanceof TextHoverEvent) {
            final TextHoverEvent textHoverEvent = (TextHoverEvent)object;
            out.add("contents", this.textSerializer.serialize(textHoverEvent.getText()));
        }
        else if (object instanceof ItemHoverEvent) {
            final ItemHoverEvent itemHoverEvent = (ItemHoverEvent)object;
            final JsonObject contents = new JsonObject();
            contents.addProperty("id", itemHoverEvent.getItem().get());
            if (itemHoverEvent.getCount() != 1) {
                contents.addProperty("count", itemHoverEvent.getCount());
            }
            if (itemHoverEvent.getNbt() != null) {
                try {
                    contents.addProperty("tag", this.sNbtSerializer.serialize(itemHoverEvent.getNbt()));
                }
                catch (final SNbtSerializeException e) {
                    throw new IllegalStateException("Failed to serialize nbt", e);
                }
            }
            out.add("contents", contents);
        }
        else {
            if (!(object instanceof EntityHoverEvent)) {
                throw new IllegalArgumentException("Unknown hover event type: " + object.getClass().getName());
            }
            final EntityHoverEvent entityHoverEvent = (EntityHoverEvent)object;
            final JsonObject contents = new JsonObject();
            contents.addProperty("type", entityHoverEvent.getEntityType().get());
            final JsonArray id = new JsonArray();
            id.add((int)(entityHoverEvent.getUuid().getMostSignificantBits() >> 32));
            id.add((int)(entityHoverEvent.getUuid().getMostSignificantBits() & 0xFFFFFFFFL));
            id.add((int)(entityHoverEvent.getUuid().getLeastSignificantBits() >> 32));
            id.add((int)(entityHoverEvent.getUuid().getLeastSignificantBits() & 0xFFFFFFFFL));
            contents.add("id", id);
            if (entityHoverEvent.getName() != null) {
                contents.add("name", this.textSerializer.serialize(entityHoverEvent.getName()));
            }
            out.add("contents", contents);
        }
        return out;
    }
    
    @Override
    public AHoverEvent deserialize(final JsonElement object) {
        if (!object.isJsonObject()) {
            throw new IllegalArgumentException("Element must be a json object");
        }
        final JsonObject obj = object.getAsJsonObject();
        final HoverEventAction action = HoverEventAction.getByName(this.requiredString(obj, "action"), false);
        if (action == null) {
            throw new IllegalArgumentException("Unknown hover event action: " + obj.get("action").getAsString());
        }
        if (!action.isUserDefinable()) {
            throw new IllegalArgumentException("Hover event action is not user definable: " + action);
        }
        if (!obj.has("contents")) {
            if (obj.has("value")) {
                final ATextComponent value = this.textSerializer.deserialize(obj.get("value"));
                try {
                    switch (action) {
                        case SHOW_TEXT: {
                            return new TextHoverEvent(action, value);
                        }
                        case SHOW_ITEM: {
                            final CompoundTag parsed = this.sNbtSerializer.deserialize(value.asUnformattedString());
                            final Identifier id = Identifier.of((parsed.get("id") instanceof StringTag) ? ((StringTag)parsed.get("id")).getValue() : "");
                            final int count = (parsed.get("Count") instanceof ByteTag) ? ((ByteTag)parsed.get("Count")).asByte() : 0;
                            final CompoundTag itemTag = (parsed.get("tag") instanceof CompoundTag) ? ((CompoundTag)parsed.get("tag")) : null;
                            return new ItemHoverEvent(action, id, count, itemTag);
                        }
                        case SHOW_ENTITY: {
                            final CompoundTag parsed = this.sNbtSerializer.deserialize(value.asUnformattedString());
                            final ATextComponent name = this.codec.deserializeJson((parsed.get("name") instanceof StringTag) ? ((StringTag)parsed.get("name")).getValue() : "");
                            final Identifier type = Identifier.of((parsed.get("type") instanceof StringTag) ? ((StringTag)parsed.get("type")).getValue() : "");
                            final UUID uuid = UUID.fromString((parsed.get("id") instanceof StringTag) ? ((StringTag)parsed.get("id")).getValue() : "");
                            return new EntityHoverEvent(action, type, uuid, name);
                        }
                        default: {
                            throw new IllegalArgumentException("Unknown hover event action: " + action);
                        }
                    }
                }
                catch (final Throwable t) {
                    this.sneak(t);
                }
            }
            throw new IllegalArgumentException("Missing 'contents' or 'value' tag");
        }
        switch (action) {
            case SHOW_TEXT: {
                return new TextHoverEvent(action, this.textSerializer.deserialize(obj.get("contents")));
            }
            case SHOW_ITEM: {
                if (obj.has("contents") && this.isString(obj.get("contents"))) {
                    return new ItemHoverEvent(action, Identifier.of(obj.get("contents").getAsString()), 1, null);
                }
                if (obj.has("contents") && this.isObject(obj.get("contents"))) {
                    final JsonObject contents = obj.getAsJsonObject("contents");
                    final String id2 = this.requiredString(contents, "id");
                    final Integer count2 = this.optionalInt(contents, "count");
                    final String itemTag2 = this.optionalString(contents, "tag");
                    try {
                        return new ItemHoverEvent(action, Identifier.of(id2), (count2 == null) ? 1 : count2, (itemTag2 == null) ? null : this.sNbtSerializer.deserialize(itemTag2));
                    }
                    catch (final Throwable t2) {
                        this.sneak(t2);
                    }
                }
                throw new IllegalArgumentException("Expected string or json array for 'contents' tag");
            }
            case SHOW_ENTITY: {
                final JsonObject contents = this.requiredObject(obj, "contents");
                final Identifier type2 = Identifier.of(this.requiredString(contents, "type"));
                final UUID id3 = this.getUUID(contents.get("id"));
                final ATextComponent name2 = contents.has("name") ? this.textSerializer.deserialize(contents.get("name")) : null;
                return new EntityHoverEvent(action, type2, id3, name2);
            }
            default: {
                throw new IllegalArgumentException("Unknown hover event action: " + action);
            }
        }
    }
    
    protected <T extends Throwable> void sneak(final Throwable t) throws T, Throwable {
        throw t;
    }
    
    protected UUID getUUID(final JsonElement element) {
        if (element == null || (!element.isJsonArray() && (!element.isJsonPrimitive() || !element.getAsJsonPrimitive().isString()))) {
            throw new IllegalArgumentException("Expected json array or string for 'id' tag");
        }
        if (element.isJsonPrimitive()) {
            return UUID.fromString(element.getAsString());
        }
        final JsonArray array = element.getAsJsonArray();
        if (array.size() != 4) {
            throw new IllegalArgumentException("Expected json array with 4 elements for 'id' tag");
        }
        final int[] ints = new int[4];
        for (int i = 0; i < ints.length; ++i) {
            final JsonElement e = array.get(i);
            if (!e.isJsonPrimitive()) {
                throw new IllegalArgumentException("Expected json primitive for array element " + i + " of 'id' tag");
            }
            final JsonPrimitive primitive = e.getAsJsonPrimitive();
            if (primitive.isNumber()) {
                ints[i] = primitive.getAsInt();
            }
            else {
                if (!primitive.isBoolean()) {
                    throw new IllegalArgumentException("Expected int for array element " + i + " of 'id' tag");
                }
                ints[i] = (primitive.getAsBoolean() ? 1 : 0);
            }
        }
        return new UUID((long)ints[0] << 32 | ((long)ints[1] & 0xFFFFFFFFL), (long)ints[2] << 32 | ((long)ints[3] & 0xFFFFFFFFL));
    }
}
