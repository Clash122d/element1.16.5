// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.deserializers;

import ru.elementcraft.commons.__libraries__.com.google.gson.GsonBuilder;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;

public class GsonDeserializer
{
    private static final Gson mapper;
    
    public static <T> T deserialize(final String json, final Type modelType) {
        return GsonDeserializer.mapper.fromJson(json, modelType);
    }
    
    static {
        mapper = new GsonBuilder().setPrettyPrinting().create();
    }
}
