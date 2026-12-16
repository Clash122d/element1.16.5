// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.text.events.hover.impl;

import com.viaversion.viaversion.libs.mcstructs.core.utils.ToString;
import java.util.Objects;
import com.viaversion.viaversion.libs.mcstructs.snbt.exceptions.SNbtSerializeException;
import com.viaversion.viaversion.libs.mcstructs.text.ATextComponent;
import com.viaversion.viaversion.libs.mcstructs.text.components.StringComponent;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.viaversion.libs.mcstructs.snbt.SNbtSerializer;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.TextComponentSerializer;
import com.viaversion.viaversion.libs.mcstructs.text.events.hover.HoverEventAction;
import javax.annotation.Nullable;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.libs.mcstructs.core.Identifier;
import com.viaversion.viaversion.libs.mcstructs.text.events.hover.AHoverEvent;

public class ItemHoverEvent extends AHoverEvent
{
    private Identifier item;
    private int count;
    @Nullable
    private CompoundTag nbt;
    
    public ItemHoverEvent(final Identifier item, final int count, final CompoundTag nbt) {
        this(HoverEventAction.SHOW_ITEM, item, count, nbt);
    }
    
    public ItemHoverEvent(final HoverEventAction action, final Identifier item, final int count, @Nullable final CompoundTag nbt) {
        super(action);
        this.item = item;
        this.count = count;
        this.nbt = nbt;
    }
    
    public Identifier getItem() {
        return this.item;
    }
    
    public ItemHoverEvent setItem(final Identifier item) {
        this.item = item;
        return this;
    }
    
    public int getCount() {
        return this.count;
    }
    
    public ItemHoverEvent setCount(final int count) {
        this.count = count;
        return this;
    }
    
    @Nullable
    public CompoundTag getNbt() {
        return this.nbt;
    }
    
    public ItemHoverEvent setNbt(@Nullable final CompoundTag nbt) {
        this.nbt = nbt;
        return this;
    }
    
    @Override
    public TextHoverEvent toLegacy(final TextComponentSerializer textComponentSerializer, final SNbtSerializer<?> sNbtSerializer) {
        final CompoundTag tag = new CompoundTag();
        tag.putString("id", this.item.getValue());
        tag.putByte("Count", (byte)this.count);
        if (this.nbt != null) {
            tag.put("tag", this.nbt);
        }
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
        final ItemHoverEvent that = (ItemHoverEvent)o;
        return this.count == that.count && this.getAction() == that.getAction() && Objects.equals(this.item, that.item) && Objects.equals(this.nbt, that.nbt);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.getAction(), this.item, this.count, this.nbt);
    }
    
    @Override
    public String toString() {
        return ToString.of(this).add("action", this.action).add("item", this.item).add("count", this.count, count -> count != 1).add("nbt", this.nbt, Objects::nonNull).toString();
    }
}
