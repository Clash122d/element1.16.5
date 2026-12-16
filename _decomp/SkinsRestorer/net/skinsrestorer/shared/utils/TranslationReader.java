// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.utils;

import java.util.Iterator;
import net.skinsrestorer.shadow.google.gson.JsonElement;
import java.util.LinkedHashMap;
import java.io.Reader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import net.skinsrestorer.shadow.google.gson.JsonObject;
import java.util.Map;
import java.io.InputStream;
import net.skinsrestorer.shadow.google.gson.Gson;

public class TranslationReader
{
    private static final Gson gson;
    
    public static Map<String, String> readJsonTranslation(final InputStream is) {
        final JsonObject jsonObject = TranslationReader.gson.fromJson(new InputStreamReader(is, StandardCharsets.UTF_8), JsonObject.class);
        final Map<String, String> map = new LinkedHashMap<String, String>();
        for (final Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
            map.put(entry.getKey(), entry.getValue().getAsString());
        }
        return map;
    }
    
    static {
        gson = new Gson();
    }
}
