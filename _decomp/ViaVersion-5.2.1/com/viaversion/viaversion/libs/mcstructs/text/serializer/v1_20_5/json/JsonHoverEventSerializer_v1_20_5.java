// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_20_5.json;

import java.util.UUID;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.viaversion.libs.mcstructs.core.Identifier;
import com.viaversion.viaversion.libs.mcstructs.text.events.hover.HoverEventAction;
import com.viaversion.viaversion.libs.gson.JsonArray;
import com.viaversion.viaversion.libs.mcstructs.text.events.hover.impl.EntityHoverEvent;
import com.viaversion.viaversion.libs.mcstructs.text.events.hover.impl.ItemHoverEvent;
import com.viaversion.viaversion.libs.mcstructs.text.events.hover.impl.TextHoverEvent;
import com.viaversion.viaversion.libs.gson.JsonObject;
import com.viaversion.viaversion.libs.mcstructs.text.events.hover.AHoverEvent;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.TextComponentCodec;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.libs.mcstructs.snbt.SNbtSerializer;
import com.viaversion.viaversion.libs.mcstructs.text.ATextComponent;
import com.viaversion.viaversion.libs.gson.JsonElement;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.ITypedSerializer;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_20_5.TextComponentCodec_v1_20_5;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_20_3.json.JsonHoverEventSerializer_v1_20_3;

public class JsonHoverEventSerializer_v1_20_5 extends JsonHoverEventSerializer_v1_20_3
{
    private static final String ACTION = "action";
    private static final String CONTENTS = "contents";
    private static final String VALUE = "value";
    private final TextComponentCodec_v1_20_5 codec;
    private final ITypedSerializer<JsonElement, ATextComponent> textSerializer;
    private final SNbtSerializer<CompoundTag> sNbtSerializer;
    
    public JsonHoverEventSerializer_v1_20_5(final TextComponentCodec_v1_20_5 codec, final ITypedSerializer<JsonElement, ATextComponent> textSerializer, final SNbtSerializer<CompoundTag> sNbtSerializer) {
        super(codec, textSerializer, sNbtSerializer);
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
                contents.add("components", this.codec.convertItemComponents(itemHoverEvent.getNbt()));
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
                            final Identifier id = Identifier.of(this.requiredString(parsed, "id"));
                            this.verifyItem(id);
                            final Integer count = this.optionalInt(parsed, "count");
                            final CompoundTag components = this.optionalCompound(parsed, "components");
                            if (components != null) {
                                this.codec.verifyItemComponents(components);
                            }
                            return new ItemHoverEvent(action, id, (count == null) ? 1 : count, components);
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
                    final Identifier id2 = Identifier.of(obj.get("contents").getAsString());
                    this.verifyItem(id2);
                    return new ItemHoverEvent(action, id2, 1, null);
                }
                if (obj.has("contents") && this.isObject(obj.get("contents"))) {
                    final JsonObject contents = obj.getAsJsonObject("contents");
                    final Identifier id3 = Identifier.of(this.requiredString(contents, "id"));
                    this.verifyItem(id3);
                    final Integer count2 = this.optionalInt(contents, "count");
                    final JsonObject components2 = this.optionalObject(contents, "components");
                    return new ItemHoverEvent(action, id3, (count2 == null) ? 1 : count2, (components2 == null) ? null : this.codec.convertItemComponents(components2));
                }
                throw new IllegalArgumentException("Expected string or json array for 'contents' tag");
            }
            case SHOW_ENTITY: {
                final JsonObject contents = this.requiredObject(obj, "contents");
                final Identifier type2 = Identifier.of(this.requiredString(contents, "type"));
                this.codec.verifyEntity(type2);
                final UUID id4 = this.getUUID(contents.get("id"));
                ATextComponent name2;
                if (contents.has("name")) {
                    try {
                        name2 = this.textSerializer.deserialize(contents.get("name"));
                    }
                    catch (final Throwable t2) {
                        name2 = null;
                    }
                }
                else {
                    name2 = null;
                }
                return new EntityHoverEvent(action, type2, id4, name2);
            }
            default: {
                throw new IllegalArgumentException("Unknown hover event action: " + action);
            }
        }
    }
    
    protected void verifyItem(final Identifier id) {
        this.codec.verifyItem(id);
        if (id.equals(Identifier.of("minecraft:air"))) {
            throw new IllegalArgumentException("Item hover component id is 'minecraft:air'");
        }
    }
}
