// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.gson.typeadapters;

import me.lucko.helper.datatree.GsonDataTree;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonParseException;
import com.google.gson.JsonDeserializationContext;
import java.lang.reflect.Type;
import com.google.gson.JsonElement;
import com.google.gson.JsonDeserializer;
import me.lucko.helper.datatree.DataTree;
import com.google.gson.JsonSerializer;

public final class JsonElementTreeSerializer implements JsonSerializer<DataTree>, JsonDeserializer<DataTree>
{
    public static final JsonElementTreeSerializer INSTANCE;
    
    private JsonElementTreeSerializer() {
    }
    
    public DataTree deserialize(final JsonElement json, final Type typeOfT, final JsonDeserializationContext context) throws JsonParseException {
        return DataTree.from(json);
    }
    
    public JsonElement serialize(final DataTree src, final Type typeOfSrc, final JsonSerializationContext context) {
        return ((GsonDataTree)src).getElement();
    }
    
    static {
        INSTANCE = new JsonElementTreeSerializer();
    }
}
