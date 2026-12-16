// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.gson.converter;

import javax.annotation.Nullable;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.Set;
import java.util.List;
import com.google.gson.JsonArray;
import java.util.Map;
import com.google.gson.JsonObject;
import me.lucko.helper.utils.annotation.NonnullByDefault;

@NonnullByDefault
public interface GsonConverter
{
    Map<String, Object> unwrapObject(final JsonObject p0);
    
    List<Object> unwrapArray(final JsonArray p0);
    
    Set<Object> unwrapArrayToSet(final JsonArray p0);
    
    Object unwarpPrimitive(final JsonPrimitive p0);
    
    @Nullable
    Object unwrapElement(final JsonElement p0);
    
    JsonElement wrap(final Object p0);
}
