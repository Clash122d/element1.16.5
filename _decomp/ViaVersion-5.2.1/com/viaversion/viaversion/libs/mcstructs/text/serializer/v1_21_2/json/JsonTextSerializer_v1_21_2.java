// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_21_2.json;

import com.viaversion.viaversion.libs.mcstructs.text.components.SelectorComponent;
import com.viaversion.viaversion.libs.mcstructs.text.ATextComponent;
import com.viaversion.viaversion.libs.gson.JsonElement;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.subtypes.IStyleSerializer;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_20_3.json.JsonTextSerializer_v1_20_3;
import java.util.function.Function;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_21_2.TextComponentCodec_v1_21_2;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_20_5.json.JsonTextSerializer_v1_20_5;

public class JsonTextSerializer_v1_21_2 extends JsonTextSerializer_v1_20_5
{
    private final TextComponentCodec_v1_21_2 codec;
    
    public JsonTextSerializer_v1_21_2(final TextComponentCodec_v1_21_2 codec, final Function<JsonTextSerializer_v1_20_3, IStyleSerializer<JsonElement>> styleSerializer) {
        super(styleSerializer);
        this.codec = codec;
    }
    
    @Override
    public ATextComponent deserialize(final JsonElement object) {
        final ATextComponent textComponent = super.deserialize(object);
        if (textComponent instanceof SelectorComponent) {
            final SelectorComponent selectorComponent = (SelectorComponent)textComponent;
            this.codec.verifyEntitySelector(selectorComponent.getSelector());
        }
        return textComponent;
    }
}
