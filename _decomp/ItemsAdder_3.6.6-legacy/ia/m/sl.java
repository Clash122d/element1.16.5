// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import com.google.gson.GsonBuilder;
import java.util.Iterator;
import java.util.Map;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.Gson;

public class sl
{
    public static final Gson UW;
    public static final Gson UX;
    
    public static JsonObject es(final String s) {
        return (JsonObject)G.W.fromJson(s, (Class)JsonObject.class);
    }
    
    public static String a(final JsonObject jsonObject, final boolean b, final boolean b2) {
        final String s = b2 ? sl.UW.toJson((JsonElement)jsonObject) : sl.UX.toJson((JsonElement)jsonObject);
        return b ? aS.ar(s) : s;
    }
    
    public static <T extends JsonElement> T a(final T t) {
        return (T)G.W.fromJson(t.toString(), (Class)t.getClass());
    }
    
    public static String a(final JsonObject jsonObject) {
        return G.W.toJson((JsonElement)jsonObject);
    }
    
    public static void a(final JsonObject jsonObject, final JsonObject jsonObject2) {
        for (final Map.Entry<String, V> entry : jsonObject2.entrySet()) {
            jsonObject.add((String)entry.getKey(), (JsonElement)entry.getValue());
        }
    }
    
    static {
        UW = new GsonBuilder().disableHtmlEscaping().create();
        UX = new GsonBuilder().disableHtmlEscaping().setPrettyPrinting().create();
    }
}
