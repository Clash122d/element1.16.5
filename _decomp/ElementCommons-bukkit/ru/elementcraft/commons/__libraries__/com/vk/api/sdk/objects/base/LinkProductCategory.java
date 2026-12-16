// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base;

import ru.elementcraft.commons.__libraries__.com.google.gson.JsonObject;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonParseException;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonDeserializationContext;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonElement;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonDeserializer;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.MarketCategoryNested;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.oneofs.StringOneOf;

public interface LinkProductCategory
{
    default StringOneOf getBaseLinkProductCategoryAsString() {
        return (StringOneOf)this;
    }
    
    default MarketCategoryNested getBaseLinkProductCategoryAsMarketCategoryNested() {
        return (MarketCategoryNested)this;
    }
    
    public static class Deserializer implements JsonDeserializer<LinkProductCategory>
    {
        @Override
        public LinkProductCategory deserialize(final JsonElement json, final Type typeOfT, final JsonDeserializationContext context) throws JsonParseException {
            String errorTrace = "";
            try {
                final String jsonValue = json.getAsString();
                final StringOneOf result = new StringOneOf();
                result.value = jsonValue;
                return result;
            }
            catch (final Exception e) {
                errorTrace = e.getLocalizedMessage();
                try {
                    final JsonObject data = json.getAsJsonObject();
                    return context.deserialize(data, MarketCategoryNested.class);
                }
                catch (final Exception e) {
                    errorTrace = e.getLocalizedMessage();
                    throw new JsonParseException("Failed to deserialize LinkProductCategory object from JSON" + errorTrace);
                }
            }
        }
    }
}
