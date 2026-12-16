// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.deserializers;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonObject;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.GroupAuthResponse;
import java.util.Map;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonParseException;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonDeserializationContext;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonElement;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonDeserializer;

public class GroupAuthResponseDeserializer implements JsonDeserializer
{
    private static final String ACCESS_TOKEN_PREFIX = "access_token_";
    
    @Override
    public Object deserialize(final JsonElement json, final Type typeOfT, final JsonDeserializationContext context) throws JsonParseException {
        if (!json.isJsonObject()) {
            throw new JsonParseException("invalid json");
        }
        final JsonObject jsonObject = json.getAsJsonObject();
        final Map<Integer, String> accessTokens = new HashMap<Integer, String>();
        for (final Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
            if (!entry.getKey().startsWith("access_token_")) {
                continue;
            }
            final Integer groupId = Integer.parseInt(entry.getKey().substring("access_token_".length()));
            accessTokens.put(groupId, entry.getValue().getAsString());
        }
        String error = null;
        if (jsonObject.has("error")) {
            error = jsonObject.get("error").getAsString();
        }
        return new GroupAuthResponse(accessTokens, jsonObject.get("expires_in").getAsInt(), error);
    }
}
