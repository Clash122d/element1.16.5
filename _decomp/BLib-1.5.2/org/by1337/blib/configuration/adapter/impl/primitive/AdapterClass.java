// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.configuration.adapter.impl.primitive;

import org.by1337.blib.util.NameKey;
import org.bukkit.Particle;
import org.bukkit.Material;
import org.bukkit.Color;
import java.util.HashMap;
import org.jetbrains.annotations.NotNull;
import java.util.Iterator;
import java.util.Map;
import org.by1337.blib.configuration.adapter.PrimitiveAdapter;

public class AdapterClass implements PrimitiveAdapter<Class<?>>
{
    private static final Map<String, Class<?>> aliases;
    
    @Override
    public Object serialize(final Class<?> obj) {
        return getAliasOrClassName(obj);
    }
    
    @Override
    public Class<?> deserialize(final Object src) {
        try {
            final String s = String.valueOf(src);
            if (AdapterClass.aliases.containsKey(s)) {
                return AdapterClass.aliases.get(s);
            }
            return Class.forName(s);
        }
        catch (final ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
    
    public static String getAliasOrClassName(final Class<?> clazz) {
        for (final Map.Entry<String, Class<?>> entry : AdapterClass.aliases.entrySet()) {
            if (entry.getValue().equals(clazz)) {
                return entry.getKey();
            }
        }
        return clazz.getName();
    }
    
    public static void registerAlias(@NotNull final String alias, @NotNull final Class<?> clazz) {
        if (AdapterClass.aliases.containsKey(alias)) {
            throw new IllegalStateException("Alias '" + alias + "' is already registered.");
        }
        AdapterClass.aliases.put(alias, clazz);
    }
    
    public static void unregisterAlias(@NotNull final String alias) {
        AdapterClass.aliases.remove(alias);
    }
    
    static {
        aliases = new HashMap<String, Class<?>>();
        registerAlias("color", Color.class);
        registerAlias("int", Integer.class);
        registerAlias("string", String.class);
        registerAlias("material", Material.class);
        registerAlias("double", Double.class);
        registerAlias("float", Float.class);
        registerAlias("long", Long.class);
        registerAlias("particle", Particle.class);
        registerAlias("name-key", NameKey.class);
        registerAlias("short", Short.class);
        registerAlias("byte", Byte.class);
    }
}
