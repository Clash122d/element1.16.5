// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_21_4.nbt;

import java.util.List;
import com.viaversion.nbt.tag.NumberTag;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.libs.mcstructs.text.Style;
import com.viaversion.viaversion.libs.mcstructs.text.events.hover.AHoverEvent;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.ITypedSerializer;
import java.util.function.Function;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_20_3.nbt.NbtStyleSerializer_v1_20_3;

public class NbtStyleSerializer_v1_21_4 extends NbtStyleSerializer_v1_20_3
{
    public NbtStyleSerializer_v1_21_4(final Function<NbtStyleSerializer_v1_20_3, ITypedSerializer<Tag, AHoverEvent>> hoverEventSerializer) {
        super(hoverEventSerializer);
    }
    
    @Override
    public Tag serialize(final Style object) {
        final CompoundTag out = (CompoundTag)super.serialize(object);
        if (object.getShadowColor() != null) {
            out.putInt("shadow_color", object.getShadowColor());
        }
        return out;
    }
    
    @Override
    public Style deserialize(final Tag object) {
        final Style style = super.deserialize(object);
        final CompoundTag tag = (CompoundTag)object;
        if (tag.contains("shadow_color")) {
            style.setShadowColor(this.getShadowColor(tag.get("shadow_color")));
        }
        return style;
    }
    
    protected int getShadowColor(final Tag tag) {
        if (tag instanceof NumberTag) {
            return ((NumberTag)tag).asInt();
        }
        final List<Number> numbers = this.asNumberStream(tag);
        if (numbers.size() != 4) {
            throw new IllegalArgumentException("Expected list with 4 values for 'shadow_color' tag");
        }
        final int r = (int)Math.floor(numbers.get(0).floatValue() * 255.0f);
        final int g = (int)Math.floor(numbers.get(1).floatValue() * 255.0f);
        final int b = (int)Math.floor(numbers.get(2).floatValue() * 255.0f);
        final int a = (int)Math.floor(numbers.get(3).floatValue() * 255.0f);
        return a << 24 | r << 16 | g << 8 | b;
    }
}
