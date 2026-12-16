// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_21_4.json;

import java.util.List;
import com.viaversion.viaversion.libs.gson.JsonObject;
import com.viaversion.viaversion.libs.mcstructs.text.Style;
import com.viaversion.viaversion.libs.mcstructs.text.events.hover.AHoverEvent;
import com.viaversion.viaversion.libs.gson.JsonElement;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.ITypedSerializer;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_20_3.json.JsonStyleSerializer_v1_20_3;
import java.util.function.Function;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_20_5.json.JsonStyleSerializer_v1_20_5;

public class JsonStyleSerializer_v1_21_4 extends JsonStyleSerializer_v1_20_5
{
    public JsonStyleSerializer_v1_21_4(final Function<JsonStyleSerializer_v1_20_3, ITypedSerializer<JsonElement, AHoverEvent>> hoverEventSerializer) {
        super(hoverEventSerializer);
    }
    
    @Override
    public JsonElement serialize(final Style object) {
        final JsonObject out = super.serialize(object).getAsJsonObject();
        if (object.getShadowColor() != null) {
            out.addProperty("shadow_color", object.getShadowColor());
        }
        return out;
    }
    
    @Override
    public Style deserialize(final JsonElement object) {
        final Style style = super.deserialize(object);
        final JsonObject obj = object.getAsJsonObject();
        if (obj.has("shadow_color")) {
            Integer shadowColor = this.optionalInt(obj, "shadow_color");
            if (shadowColor == null) {
                final List<Number> numbers = this.asNumberStream(obj.get("shadow_color"));
                if (numbers.size() != 4) {
                    throw new IllegalArgumentException("Expected list with 4 values for 'shadow_color' tag");
                }
                final int r = (int)Math.floor(numbers.get(0).floatValue() * 255.0f);
                final int g = (int)Math.floor(numbers.get(1).floatValue() * 255.0f);
                final int b = (int)Math.floor(numbers.get(2).floatValue() * 255.0f);
                final int a = (int)Math.floor(numbers.get(3).floatValue() * 255.0f);
                shadowColor = (a << 24 | r << 16 | g << 8 | b);
            }
            style.setShadowColor(shadowColor);
        }
        return style;
    }
}
