// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_20_3.nbt;

import java.util.List;
import com.viaversion.nbt.tag.NumberTag;
import com.viaversion.nbt.tag.ListTag;
import java.util.UUID;
import com.viaversion.nbt.tag.ByteTag;
import com.viaversion.viaversion.libs.mcstructs.core.Identifier;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.viaversion.libs.mcstructs.text.events.hover.HoverEventAction;
import com.viaversion.nbt.tag.IntArrayTag;
import com.viaversion.viaversion.libs.mcstructs.text.events.hover.impl.EntityHoverEvent;
import com.viaversion.viaversion.libs.mcstructs.snbt.exceptions.SNbtSerializeException;
import com.viaversion.viaversion.libs.mcstructs.text.events.hover.impl.ItemHoverEvent;
import com.viaversion.viaversion.libs.mcstructs.text.events.hover.impl.TextHoverEvent;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.libs.mcstructs.snbt.SNbtSerializer;
import com.viaversion.viaversion.libs.mcstructs.text.ATextComponent;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.TextComponentCodec;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_20_3.CodecUtils_v1_20_3;
import com.viaversion.viaversion.libs.mcstructs.text.events.hover.AHoverEvent;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.ITypedSerializer;

public class NbtHoverEventSerializer_v1_20_3 implements ITypedSerializer<Tag, AHoverEvent>, CodecUtils_v1_20_3
{
    private static final String ACTION = "action";
    private static final String CONTENTS = "contents";
    private static final String VALUE = "value";
    private final TextComponentCodec codec;
    private final ITypedSerializer<Tag, ATextComponent> textSerializer;
    private final SNbtSerializer<CompoundTag> sNbtSerializer;
    
    public NbtHoverEventSerializer_v1_20_3(final TextComponentCodec codec, final ITypedSerializer<Tag, ATextComponent> textSerializer, final SNbtSerializer<CompoundTag> sNbtSerializer) {
        this.codec = codec;
        this.textSerializer = textSerializer;
        this.sNbtSerializer = sNbtSerializer;
    }
    
    @Override
    public Tag serialize(final AHoverEvent object) {
        final CompoundTag out = new CompoundTag();
        out.putString("action", object.getAction().getName());
        if (object instanceof TextHoverEvent) {
            final TextHoverEvent textHoverEvent = (TextHoverEvent)object;
            out.put("contents", this.textSerializer.serialize(textHoverEvent.getText()));
        }
        else if (object instanceof ItemHoverEvent) {
            final ItemHoverEvent itemHoverEvent = (ItemHoverEvent)object;
            final CompoundTag contents = new CompoundTag();
            contents.putString("id", itemHoverEvent.getItem().get());
            if (itemHoverEvent.getCount() != 1) {
                contents.putInt("count", itemHoverEvent.getCount());
            }
            if (itemHoverEvent.getNbt() != null) {
                try {
                    contents.putString("tag", this.sNbtSerializer.serialize(itemHoverEvent.getNbt()));
                }
                catch (final SNbtSerializeException e) {
                    throw new IllegalStateException("Failed to serialize nbt", e);
                }
            }
            out.put("contents", contents);
        }
        else {
            if (!(object instanceof EntityHoverEvent)) {
                throw new IllegalArgumentException("Unknown hover event type: " + object.getClass().getName());
            }
            final EntityHoverEvent entityHoverEvent = (EntityHoverEvent)object;
            final CompoundTag contents = new CompoundTag();
            contents.putString("type", entityHoverEvent.getEntityType().get());
            contents.put("id", new IntArrayTag(new int[] { (int)(entityHoverEvent.getUuid().getMostSignificantBits() >> 32), (int)(entityHoverEvent.getUuid().getMostSignificantBits() & 0xFFFFFFFFL), (int)(entityHoverEvent.getUuid().getLeastSignificantBits() >> 32), (int)(entityHoverEvent.getUuid().getLeastSignificantBits() & 0xFFFFFFFFL) }));
            if (entityHoverEvent.getName() != null) {
                contents.put("name", this.textSerializer.serialize(entityHoverEvent.getName()));
            }
            out.put("contents", contents);
        }
        return out;
    }
    
    @Override
    public AHoverEvent deserialize(final Tag object) {
        if (!(object instanceof CompoundTag)) {
            throw new IllegalArgumentException("Nbt tag is not a compound tag");
        }
        final CompoundTag tag = (CompoundTag)object;
        final HoverEventAction action = HoverEventAction.getByName(this.requiredString(tag, "action"), false);
        if (action == null) {
            throw new IllegalArgumentException("Unknown hover event action: " + ((tag.get("action") instanceof StringTag) ? ((StringTag)tag.get("action")).getValue() : ""));
        }
        if (!action.isUserDefinable()) {
            throw new IllegalArgumentException("Hover event action is not user definable: " + action);
        }
        if (!tag.contains("contents")) {
            if (tag.contains("value")) {
                final ATextComponent value = this.textSerializer.deserialize(tag.get("value"));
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
                return new TextHoverEvent(action, this.textSerializer.deserialize(tag.get("contents")));
            }
            case SHOW_ITEM: {
                if (tag.get("contents") instanceof StringTag) {
                    return new ItemHoverEvent(action, Identifier.of((tag.get("contents") instanceof StringTag) ? ((StringTag)tag.get("contents")).getValue() : ""), 1, null);
                }
                if (tag.get("contents") instanceof CompoundTag) {
                    final CompoundTag contents = (CompoundTag)((tag.get("contents") instanceof CompoundTag) ? tag.get("contents") : new CompoundTag());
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
                throw new IllegalArgumentException("Expected string or compound tag for 'contents' tag");
            }
            case SHOW_ENTITY: {
                final CompoundTag contents = this.requiredCompound(tag, "contents");
                final Identifier type2 = Identifier.of(this.requiredString(contents, "type"));
                final UUID id3 = this.getUUID(contents.get("id"));
                final ATextComponent name2 = contents.contains("name") ? this.textSerializer.deserialize(contents.get("name")) : null;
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
    
    protected UUID getUUID(final Tag tag) {
        if (!(tag instanceof IntArrayTag) && !(tag instanceof ListTag) && !(tag instanceof StringTag)) {
            throw new IllegalArgumentException("Expected int array, list or string tag for 'id' tag");
        }
        if (tag instanceof StringTag) {
            return UUID.fromString(((StringTag)tag).getValue());
        }
        int[] value;
        if (tag instanceof IntArrayTag) {
            value = ((IntArrayTag)tag).getValue();
            if (value.length != 4) {
                throw new IllegalArgumentException("Expected int array with 4 values for 'id' tag");
            }
        }
        else {
            final ListTag<?> list = (ListTag<?>)tag;
            if (list.size() != 4) {
                throw new IllegalArgumentException("Expected list with 4 values for 'id' tag");
            }
            if (!list.getElementType().isAssignableFrom(NumberTag.class)) {
                throw new IllegalArgumentException("Expected list with number values for 'id' tag");
            }
            final List<Tag> values = this.unwrapMarkers(list);
            value = new int[4];
            for (int i = 0; i < 4; ++i) {
                value[i] = values.get(i).asInt();
            }
        }
        return new UUID((long)value[0] << 32 | ((long)value[1] & 0xFFFFFFFFL), (long)value[2] << 32 | ((long)value[3] & 0xFFFFFFFFL));
    }
}
