// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.utils;

import fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.NbtApiException;
import com.google.gson.Gson;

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
            final T obj = (T)GsonWrapper.gson.fromJson(json, (Class)type);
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
