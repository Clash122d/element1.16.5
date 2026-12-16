// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle;

import java.io.Reader;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonParser;
import java.io.InputStreamReader;
import java.util.Objects;
import java.io.InputStream;
import java.util.HashMap;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.utils.ReflectionUtils;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonArray;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonObject;
import java.util.Map;

public class ParticleMappings
{
    private static final Map<String, String> mappings;
    
    private static void processMapping(final JsonObject object, final double version) {
        if (version < object.get("min").getAsDouble() || version > object.get("max").getAsDouble()) {
            return;
        }
        final String name = object.get("name").getAsString();
        final JsonArray mappingsArray = object.get("mappings").getAsJsonArray();
        String bestMatch = null;
        final double lastVersion = 0.0;
        for (int i = 0; i < mappingsArray.size(); ++i) {
            final JsonObject mapping = mappingsArray.get(i).getAsJsonObject();
            final double from = mapping.get("from").getAsDouble();
            if (version >= from && from > lastVersion) {
                bestMatch = mapping.get("value").getAsString();
            }
        }
        if (bestMatch != null) {
            ParticleMappings.mappings.put(name, bestMatch);
        }
    }
    
    public static Class<?> getMappedClass(final String name) {
        if (!ParticleMappings.mappings.containsKey(name)) {
            return null;
        }
        return ReflectionUtils.getNMSClass(ParticleMappings.mappings.get(name));
    }
    
    public static Method getMappedMethod(final Class<?> targetClass, final String name, final Class<?>... parameterTypes) {
        if (!ParticleMappings.mappings.containsKey(name)) {
            return null;
        }
        return ReflectionUtils.getMethodOrNull(targetClass, ParticleMappings.mappings.get(name), parameterTypes);
    }
    
    public static Field getMappedField(final Class targetClass, final String name, final boolean declared) {
        if (!ParticleMappings.mappings.containsKey(name)) {
            return null;
        }
        return ReflectionUtils.getFieldOrNull(targetClass, ParticleMappings.mappings.get(name), declared);
    }
    
    static {
        mappings = new HashMap<String, String>();
        final double version = ReflectionUtils.MINECRAFT_VERSION;
        try (final InputStreamReader reader = new InputStreamReader(Objects.requireNonNull(ReflectionUtils.getResourceStreamSafe("mappings.json")))) {
            final JsonArray array = (version < 18.0) ? new JsonParser().parse(reader).getAsJsonArray() : JsonParser.parseReader(reader).getAsJsonArray();
            for (int i = 0; i < array.size(); ++i) {
                final JsonObject object = array.get(i).getAsJsonObject();
                processMapping(object, version);
            }
        }
        catch (final Exception ex) {
            throw new RuntimeException("Could not load mappings", ex);
        }
    }
}
