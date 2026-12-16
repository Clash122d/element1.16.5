// 
// Decompiled by Procyon v0.6.0
// 

package be.dieterblancke.configuration.json;

import java.lang.reflect.Field;
import be.dieterblancke.configuration.api.Utils;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonObject;
import java.util.Iterator;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonArray;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonPrimitive;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonElement;

public class JsonUtils
{
    public static Map<String, Object> readValues(final String prefix, final JsonElement element) {
        final Map<String, Object> values = new LinkedHashMap<String, Object>();
        if (element.isJsonPrimitive()) {
            final JsonPrimitive primitive = element.getAsJsonPrimitive();
            final Object value = getValue(primitive);
            values.put(prefix, value);
        }
        else if (element.isJsonArray()) {
            final JsonArray array = element.getAsJsonArray();
            final List<Object> list = new ArrayList<Object>();
            for (final JsonElement e : array) {
                if (e.isJsonPrimitive()) {
                    final Object value2 = getValue(e.getAsJsonPrimitive());
                    list.add(value2);
                }
                else if (e.isJsonObject()) {
                    list.add(readValues(prefix, (JsonElement)e.getAsJsonObject()));
                }
                else {
                    if (!e.isJsonArray()) {
                        continue;
                    }
                    list.add(readValues(prefix, (JsonElement)e.getAsJsonArray()));
                }
            }
            values.put(prefix, list);
        }
        else if (element.isJsonObject()) {
            final JsonObject obj = element.getAsJsonObject();
            for (final Map.Entry<String, JsonElement> entry : obj.entrySet()) {
                values.put(prefix, readValues(entry.getKey(), entry.getValue()));
            }
        }
        return values;
    }
    
    private static Object getValue(final JsonPrimitive primitive) {
        final Field field = Utils.getField(primitive.getClass(), "value");
        try {
            return field.get(primitive);
        }
        catch (final IllegalAccessException e) {
            e.printStackTrace();
            return null;
        }
    }
}
