// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_20_5.json;

import com.viaversion.viaversion.libs.gson.JsonPrimitive;
import com.viaversion.viaversion.libs.gson.JsonObject;
import javax.annotation.Nullable;
import com.viaversion.viaversion.libs.gson.JsonElement;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.subtypes.IStyleSerializer;
import java.util.function.Function;
import javax.annotation.ParametersAreNonnullByDefault;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_20_3.json.JsonTextSerializer_v1_20_3;

@ParametersAreNonnullByDefault
public class JsonTextSerializer_v1_20_5 extends JsonTextSerializer_v1_20_3
{
    public JsonTextSerializer_v1_20_5(final Function<JsonTextSerializer_v1_20_3, IStyleSerializer<JsonElement>> styleSerializer) {
        super(styleSerializer);
    }
    
    @Override
    public boolean isNumber(@Nullable final JsonElement element) {
        return element != null && element.isJsonPrimitive() && element.getAsJsonPrimitive().isNumber();
    }
    
    @Override
    public boolean requiredBoolean(final JsonObject obj, final String name) {
        if (!obj.has(name)) {
            throw new IllegalArgumentException("Missing boolean for '" + name + "' tag");
        }
        final JsonElement element = obj.get(name);
        if (!element.isJsonPrimitive()) {
            throw new IllegalArgumentException("Expected boolean for '" + name + "' tag");
        }
        final JsonPrimitive primitive = element.getAsJsonPrimitive();
        if (primitive.isBoolean()) {
            return primitive.getAsBoolean();
        }
        throw new IllegalArgumentException("Expected boolean for '" + name + "' tag");
    }
    
    @Override
    public int requiredInt(final JsonObject obj, final String name) {
        if (!obj.has(name)) {
            throw new IllegalArgumentException("Missing int for '" + name + "' tag");
        }
        final JsonElement element = obj.get(name);
        if (!element.isJsonPrimitive()) {
            throw new IllegalArgumentException("Expected int for '" + name + "' tag");
        }
        final JsonPrimitive primitive = element.getAsJsonPrimitive();
        if (primitive.isNumber()) {
            return primitive.getAsInt();
        }
        throw new IllegalArgumentException("Expected int for '" + name + "' tag");
    }
}
