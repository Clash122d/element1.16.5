// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.text.events.hover.impl;

import com.viaversion.viaversion.libs.mcstructs.core.utils.ToString;
import java.util.Objects;
import com.viaversion.viaversion.libs.mcstructs.snbt.exceptions.SNbtSerializeException;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.viaversion.libs.mcstructs.text.components.StringComponent;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.libs.mcstructs.snbt.SNbtSerializer;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.TextComponentSerializer;
import com.viaversion.viaversion.libs.mcstructs.text.events.hover.HoverEventAction;
import javax.annotation.Nullable;
import com.viaversion.viaversion.libs.mcstructs.text.ATextComponent;
import java.util.UUID;
import com.viaversion.viaversion.libs.mcstructs.core.Identifier;
import com.viaversion.viaversion.libs.mcstructs.text.events.hover.AHoverEvent;

public class EntityHoverEvent extends AHoverEvent
{
    private Identifier entityType;
    private UUID uuid;
    @Nullable
    private ATextComponent name;
    
    public EntityHoverEvent(final HoverEventAction action, final Identifier entityType, final UUID uuid, @Nullable final ATextComponent name) {
        super(action);
        this.entityType = entityType;
        this.uuid = uuid;
        this.name = name;
    }
    
    public Identifier getEntityType() {
        return this.entityType;
    }
    
    public EntityHoverEvent setEntityType(final Identifier entityType) {
        this.entityType = entityType;
        return this;
    }
    
    public UUID getUuid() {
        return this.uuid;
    }
    
    public EntityHoverEvent setUuid(final UUID uuid) {
        this.uuid = uuid;
        return this;
    }
    
    @Nullable
    public ATextComponent getName() {
        return this.name;
    }
    
    public EntityHoverEvent setName(@Nullable final ATextComponent name) {
        this.name = name;
        return this;
    }
    
    @Override
    public TextHoverEvent toLegacy(final TextComponentSerializer textComponentSerializer, final SNbtSerializer<?> sNbtSerializer) {
        final CompoundTag tag = new CompoundTag();
        tag.putString("type", this.entityType.getValue());
        tag.putString("id", this.uuid.toString());
        tag.putString("name", textComponentSerializer.serialize((this.name == null) ? new StringComponent("") : this.name));
        try {
            return new TextHoverEvent(this.getAction(), new StringComponent(sNbtSerializer.serialize(tag)));
        }
        catch (final SNbtSerializeException e) {
            throw new RuntimeException("This should never happen! Please report to the developer immediately!", e);
        }
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final EntityHoverEvent that = (EntityHoverEvent)o;
        return Objects.equals(this.entityType, that.entityType) && Objects.equals(this.uuid, that.uuid) && Objects.equals(this.name, that.name);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.entityType, this.uuid, this.name);
    }
    
    @Override
    public String toString() {
        return ToString.of(this).add("action", this.action).add("entityType", this.entityType).add("uuid", this.uuid).add("name", this.name, Objects::nonNull).toString();
    }
}
