// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_20_5.nbt;

import java.util.UUID;
import com.viaversion.viaversion.libs.mcstructs.core.Identifier;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.viaversion.libs.mcstructs.text.events.hover.HoverEventAction;
import com.viaversion.nbt.tag.IntArrayTag;
import com.viaversion.viaversion.libs.mcstructs.text.events.hover.impl.EntityHoverEvent;
import com.viaversion.viaversion.libs.mcstructs.text.events.hover.impl.ItemHoverEvent;
import com.viaversion.viaversion.libs.mcstructs.text.events.hover.impl.TextHoverEvent;
import com.viaversion.viaversion.libs.mcstructs.text.events.hover.AHoverEvent;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.TextComponentCodec;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.libs.mcstructs.snbt.SNbtSerializer;
import com.viaversion.viaversion.libs.mcstructs.text.ATextComponent;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.ITypedSerializer;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_20_5.TextComponentCodec_v1_20_5;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_20_3.nbt.NbtHoverEventSerializer_v1_20_3;

public class NbtHoverEventSerializer_v1_20_5 extends NbtHoverEventSerializer_v1_20_3
{
    private static final String ACTION = "action";
    private static final String CONTENTS = "contents";
    private static final String VALUE = "value";
    private final TextComponentCodec_v1_20_5 codec;
    private final ITypedSerializer<Tag, ATextComponent> textSerializer;
    private final SNbtSerializer<CompoundTag> sNbtSerializer;
    
    public NbtHoverEventSerializer_v1_20_5(final TextComponentCodec_v1_20_5 codec, final ITypedSerializer<Tag, ATextComponent> textSerializer, final SNbtSerializer<CompoundTag> sNbtSerializer) {
        super(codec, textSerializer, sNbtSerializer);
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
                contents.put("components", itemHoverEvent.getNbt());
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
                            return this.parseItemHoverEvent(action, this.sNbtSerializer.deserialize(value.asUnformattedString()));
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
                    final Identifier id = Identifier.of((tag.get("contents") instanceof StringTag) ? ((StringTag)tag.get("contents")).getValue() : "");
                    this.verifyItem(id);
                    return new ItemHoverEvent(action, id, 1, null);
                }
                if (tag.get("contents") instanceof CompoundTag) {
                    return this.parseItemHoverEvent(action, (tag.get("contents") instanceof CompoundTag) ? ((CompoundTag)tag.get("contents")) : new CompoundTag());
                }
                throw new IllegalArgumentException("Expected string or compound tag for 'contents' tag");
            }
            case SHOW_ENTITY: {
                final CompoundTag contents = this.requiredCompound(tag, "contents");
                final Identifier type2 = Identifier.of(this.requiredString(contents, "type"));
                this.codec.verifyEntity(type2);
                final UUID id2 = this.getUUID(contents.get("id"));
                ATextComponent name2;
                if (contents.contains("name")) {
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
                return new EntityHoverEvent(action, type2, id2, name2);
            }
            default: {
                throw new IllegalArgumentException("Unknown hover event action: " + action);
            }
        }
    }
    
    protected ItemHoverEvent parseItemHoverEvent(final HoverEventAction action, final CompoundTag tag) {
        final Identifier id = Identifier.of(this.requiredString(tag, "id"));
        this.verifyItem(id);
        final Integer count = this.optionalInt(tag, "count");
        final CompoundTag components = this.optionalCompound(tag, "components");
        if (components != null) {
            this.codec.verifyItemComponents(components);
        }
        return new ItemHoverEvent(action, id, (count == null) ? 1 : count, components);
    }
    
    protected void verifyItem(final Identifier id) {
        this.codec.verifyItem(id);
        if (id.equals(Identifier.of("minecraft:air"))) {
            throw new IllegalArgumentException("Item hover component id is 'minecraft:air'");
        }
    }
}
