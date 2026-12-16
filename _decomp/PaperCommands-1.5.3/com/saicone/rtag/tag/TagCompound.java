// 
// Decompiled by Procyon v0.6.0
// 

package com.saicone.rtag.tag;

import com.saicone.rtag.util.EasyLookup;
import java.lang.reflect.Type;
import com.google.gson.reflect.TypeToken;
import com.google.gson.Gson;
import java.util.Iterator;
import com.saicone.rtag.util.OptionalType;
import com.saicone.rtag.RtagMirror;
import com.saicone.rtag.util.ServerInstance;
import java.util.HashMap;
import java.util.Map;
import java.lang.invoke.MethodHandle;
import org.jetbrains.annotations.ApiStatus;
import com.saicone.rtag.stream.TStream;

public class TagCompound
{
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "1.6.0")
    public static final TStream<Object> DATA;
    private static final Class<?> NBT_COMPOUND;
    private static final MethodHandle newEmpty;
    private static final MethodHandle newCompound;
    private static final MethodHandle setMapField;
    private static final MethodHandle getMapField;
    private static final MethodHandle parse;
    private static final MethodHandle clone;
    
    TagCompound() {
    }
    
    public static Object newTag() {
        try {
            return TagCompound.newEmpty.invoke();
        }
        catch (final Throwable t) {
            throw new RuntimeException(t);
        }
    }
    
    public static Object newTag(final String snbt) {
        try {
            return TagCompound.parse.invoke(snbt);
        }
        catch (final Throwable t) {
            throw new RuntimeException(t);
        }
    }
    
    public static Object newTag(final Map<String, Object> map) {
        if (map == null || map.isEmpty()) {
            return newTag();
        }
        try {
            map.putAll(Map.of());
        }
        catch (final UnsupportedOperationException e) {
            return newTag(new HashMap<String, Object>(map));
        }
        return newUncheckedTag(map);
    }
    
    public static Object newUncheckedTag(final Map<String, Object> map) {
        if (ServerInstance.MAJOR_VERSION >= 15) {
            try {
                return TagCompound.newCompound.invoke((Map)map);
            }
            catch (final Throwable t) {
                throw new RuntimeException(t);
            }
        }
        final Object tag = newTag();
        try {
            TagCompound.setMapField.invoke(tag, (Map)map);
        }
        catch (final ClassCastException e) {
            getValue(tag).putAll(map);
        }
        catch (final Throwable t2) {
            throw new RuntimeException(t2);
        }
        return tag;
    }
    
    public static Object newTag(final RtagMirror mirror, final Object object) {
        final Map<String, Object> map = OptionalType.of(object).as(Map.class);
        if (map == null) {
            throw new IllegalArgumentException("The object type " + object.getClass().getName() + " cannot be used to create NBTTagCompound tag using TagCompound class");
        }
        return newTag(mirror, map);
    }
    
    public static Object newTag(final RtagMirror mirror, final Map<String, Object> map) {
        if (map.isEmpty()) {
            return newTag();
        }
        final Map<String, Object> tags = new HashMap<String, Object>();
        for (final Map.Entry<String, Object> entry : map.entrySet()) {
            tags.put(entry.getKey(), mirror.newTag(entry.getValue()));
        }
        return newUncheckedTag(tags);
    }
    
    public static boolean isTagCompound(final Object object) {
        return TagCompound.NBT_COMPOUND.isInstance(object);
    }
    
    public static Object clone(final Object tag) {
        try {
            return TagCompound.clone.invoke(tag);
        }
        catch (final Throwable t) {
            throw new RuntimeException(t);
        }
    }
    
    public static Object safeClone(final Object tag) {
        try {
            return TagCompound.clone.invoke(tag);
        }
        catch (final Throwable t) {
            t.printStackTrace();
            return null;
        }
    }
    
    public static Map<String, Object> getValue(final Object tag) {
        try {
            return TagCompound.getMapField.invoke(tag);
        }
        catch (final Throwable t) {
            throw new RuntimeException(t);
        }
    }
    
    public static Map<String, Object> getValue(final RtagMirror mirror, final Object tag) {
        final Map<String, Object> map = new HashMap<String, Object>();
        for (final Map.Entry<String, Object> entry : getValue(tag).entrySet()) {
            map.put(entry.getKey(), mirror.getTagValue(entry.getValue()));
        }
        return map;
    }
    
    public static String getJson(final Object tag) {
        return getJson(new Gson(), tag);
    }
    
    public static String getJson(final Gson gson, final Object tag) {
        final Type type = new TypeToken() {}.getType();
        return gson.toJson((Object)getValue(RtagMirror.INSTANCE, tag), type);
    }
    
    public static boolean notHasKey(final Object tag, final String key) {
        try {
            return !hasKey(tag, key);
        }
        catch (final Throwable t) {
            throw new RuntimeException(t);
        }
    }
    
    public static boolean hasKey(final Object tag, final String key) {
        return getValue(tag).containsKey(key);
    }
    
    public static Object remove(final Object tag, final String key) {
        return getValue(tag).remove(key);
    }
    
    public static Object set(final Object tag, final String key, final Object value) {
        return getValue(tag).put(key, value);
    }
    
    public static void setValue(final Object tag, final Map<String, Object> map) {
        if (map.isEmpty()) {
            clear(tag);
        }
        else {
            try {
                TagCompound.setMapField.invoke(tag, (Map)map);
            }
            catch (final Throwable t) {
                throw new RuntimeException(t);
            }
        }
    }
    
    public static boolean merge(final Object tag, final Object value, final boolean replace) {
        return merge(tag, value, replace, false);
    }
    
    public static boolean merge(final Object tag, final Object value, final boolean replace, final boolean deep) {
        if (!isTagCompound(value)) {
            return false;
        }
        final Map<String, Object> from = getValue(value);
        final Map<String, Object> to = getValue(tag);
        boolean merged = false;
        for (final Map.Entry<String, Object> entry : from.entrySet()) {
            if (!to.containsKey(entry.getKey())) {
                to.put(entry.getKey(), entry.getValue());
                merged = true;
            }
            else {
                final Object tempValue;
                if (deep && isTagCompound(entry.getValue()) && isTagCompound(tempValue = to.get(entry.getKey()))) {
                    final boolean result = merge(tempValue, entry.getValue(), replace, true);
                    if (merged || !result) {
                        continue;
                    }
                    merged = true;
                }
                else {
                    if (!replace) {
                        continue;
                    }
                    to.put(entry.getKey(), entry.getValue());
                    merged = true;
                }
            }
        }
        return merged;
    }
    
    public static Object get(final Object tag, final String key) {
        return getValue(tag).get(key);
    }
    
    public static void clear(final Object tag) {
        getValue(tag).clear();
    }
    
    static {
        DATA = TStream.COMPOUND;
        NBT_COMPOUND = EasyLookup.classById("NBTTagCompound");
        MethodHandle new$EmptyCompound = null;
        MethodHandle new$Compound = null;
        MethodHandle get$map = null;
        MethodHandle set$map = null;
        MethodHandle method$parse = null;
        MethodHandle method$clone = null;
        try {
            EasyLookup.addNMSClass("nbt.MojangsonParser", "TagParser");
            String map = "map";
            String parse2 = "parse";
            String clone2 = "clone";
            if (ServerInstance.Type.MOJANG_MAPPED) {
                map = "tags";
                parse2 = "parseTag";
                clone2 = "copy";
            }
            else if (ServerInstance.Release.UNIVERSAL) {
                map = "x";
                if (ServerInstance.MAJOR_VERSION >= 18) {
                    parse2 = "a";
                    if (ServerInstance.VERSION >= 19.03) {
                        clone2 = "h";
                    }
                    else {
                        clone2 = "g";
                    }
                }
            }
            else if (ServerInstance.MAJOR_VERSION >= 10) {
                clone2 = "g";
            }
            new$EmptyCompound = EasyLookup.constructor(TagCompound.NBT_COMPOUND, new Object[0]);
            if (ServerInstance.MAJOR_VERSION >= 15) {
                new$Compound = EasyLookup.constructor(TagCompound.NBT_COMPOUND, Map.class);
            }
            get$map = EasyLookup.getter(TagCompound.NBT_COMPOUND, map, Map.class);
            set$map = EasyLookup.setter(TagCompound.NBT_COMPOUND, map, Map.class);
            method$parse = EasyLookup.staticMethod("MojangsonParser", parse2, TagCompound.NBT_COMPOUND, String.class);
            method$clone = EasyLookup.method(TagCompound.NBT_COMPOUND, clone2, TagCompound.NBT_COMPOUND, new Object[0]);
        }
        catch (final NoSuchMethodException | IllegalAccessException | NoSuchFieldException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        newEmpty = new$EmptyCompound;
        newCompound = new$Compound;
        setMapField = set$map;
        getMapField = get$map;
        parse = method$parse;
        clone = method$clone;
    }
}
