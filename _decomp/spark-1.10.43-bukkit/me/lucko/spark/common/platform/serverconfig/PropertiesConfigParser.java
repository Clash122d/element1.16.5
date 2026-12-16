// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.common.platform.serverconfig;

import java.util.HashMap;
import java.io.Reader;
import java.util.Properties;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.Map;
import java.nio.file.Paths;
import com.google.gson.JsonElement;
import com.google.gson.Gson;

public enum PropertiesConfigParser implements ConfigParser
{
    INSTANCE;
    
    private static final Gson GSON;
    
    @Override
    public JsonElement load(final String file, final ExcludedConfigFilter filter) throws IOException {
        final Map<String, Object> values = this.parse(Paths.get(file, new String[0]));
        if (values == null) {
            return null;
        }
        return filter.apply(PropertiesConfigParser.GSON.toJsonTree((Object)values));
    }
    
    @Override
    public Map<String, Object> parse(final BufferedReader reader) throws IOException {
        final Properties properties = new Properties();
        properties.load(reader);
        final Map<String, Object> values = new HashMap<String, Object>();
        properties.forEach((k, v) -> {
            final String key = k.toString();
            final String value = v.toString();
            if ("true".equals(value) || "false".equals(value)) {
                values.put(key, Boolean.parseBoolean(value));
            }
            else if (value.matches("\\d+")) {
                try {
                    values.put(key, Long.parseLong(value));
                }
                catch (final NumberFormatException e) {
                    values.put(key, value);
                }
            }
            else {
                values.put(key, value);
            }
            return;
        });
        return values;
    }
    
    static {
        GSON = new Gson();
    }
}
