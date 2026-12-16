// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_21_2.nbt;

import com.viaversion.viaversion.libs.mcstructs.text.components.SelectorComponent;
import com.viaversion.viaversion.libs.mcstructs.text.ATextComponent;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.subtypes.IStyleSerializer;
import java.util.function.Function;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_21_2.TextComponentCodec_v1_21_2;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_20_3.nbt.NbtTextSerializer_v1_20_3;

public class NbtTextSerializer_v1_21_2 extends NbtTextSerializer_v1_20_3
{
    private final TextComponentCodec_v1_21_2 codec;
    
    public NbtTextSerializer_v1_21_2(final TextComponentCodec_v1_21_2 codec, final Function<NbtTextSerializer_v1_20_3, IStyleSerializer<Tag>> styleSerializer) {
        super(styleSerializer);
        this.codec = codec;
    }
    
    @Override
    public ATextComponent deserialize(final Tag object) {
        final ATextComponent textComponent = super.deserialize(object);
        if (textComponent instanceof SelectorComponent) {
            final SelectorComponent selectorComponent = (SelectorComponent)textComponent;
            this.codec.verifyEntitySelector(selectorComponent.getSelector());
        }
        return textComponent;
    }
}
