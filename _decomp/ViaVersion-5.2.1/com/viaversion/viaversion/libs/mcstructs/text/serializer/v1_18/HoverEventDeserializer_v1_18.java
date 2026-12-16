// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_18;

import com.viaversion.viaversion.libs.mcstructs.text.events.hover.impl.EntityHoverEvent;
import java.util.UUID;
import com.viaversion.viaversion.libs.mcstructs.core.Identifier;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.libs.mcstructs.text.events.hover.AHoverEvent;
import com.viaversion.viaversion.libs.mcstructs.text.ATextComponent;
import com.viaversion.viaversion.libs.mcstructs.text.events.hover.HoverEventAction;
import com.viaversion.viaversion.libs.mcstructs.snbt.SNbtSerializer;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.TextComponentSerializer;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_16.HoverEventDeserializer_v1_16;

public class HoverEventDeserializer_v1_18 extends HoverEventDeserializer_v1_16
{
    public HoverEventDeserializer_v1_18(final TextComponentSerializer textComponentSerializer, final SNbtSerializer<?> sNbtSerializer) {
        super(textComponentSerializer, sNbtSerializer);
    }
    
    @Override
    protected AHoverEvent deserializeLegacy(final HoverEventAction action, final ATextComponent text) {
        if (action == HoverEventAction.SHOW_ENTITY) {
            try {
                final CompoundTag rawEntity = (CompoundTag)this.sNbtSerializer.deserialize(text.asUnformattedString());
                final ATextComponent name = this.textComponentSerializer.deserialize((rawEntity.get("name") instanceof StringTag) ? ((StringTag)rawEntity.get("name")).getValue() : "");
                final Identifier entityType = Identifier.of((rawEntity.get("type") instanceof StringTag) ? ((StringTag)rawEntity.get("type")).getValue() : "");
                final UUID uuid = UUID.fromString((rawEntity.get("id") instanceof StringTag) ? ((StringTag)rawEntity.get("id")).getValue() : "");
                return new EntityHoverEvent(action, entityType, uuid, name);
            }
            catch (final Exception ignored) {
                return null;
            }
        }
        return super.deserializeLegacy(action, text);
    }
}
