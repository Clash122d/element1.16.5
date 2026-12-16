// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.nbtapi.utils;

import ru.elementcraft.commons.__libraries__.nbtapi.NbtApiException;
import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;

@Deprecated
public class GsonWrapper
{
    private static Gson gson;
    
    private GsonWrapper() {
    }
    
    public static String getString(final Object obj) {
        return GsonWrapper.gson.toJson(obj);
    }
    
    public static void overwriteGsonInstance(final Gson replacement) {
        GsonWrapper.gson = replacement;
    }
    
    public static <T> T deserializeJson(final String json, final Class<T> type) {
        try {
            if (json == null) {
                return null;
            }
            final T obj = GsonWrapper.gson.fromJson(json, type);
            return type.cast(obj);
        }
        catch (final Exception ex) {
            throw new NbtApiException("Error while converting json to " + type.getName(), ex);
        }
    }
    
    static {
        GsonWrapper.gson = new Gson();
    }
}
