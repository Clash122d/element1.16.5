// 
// Decompiled by Procyon v0.6.0
// 

package com.saicone.rtag;

import com.saicone.rtag.util.EasyLookup;
import com.saicone.rtag.util.ServerInstance;
import java.util.function.Predicate;
import com.saicone.rtag.util.ThrowableFunction;
import com.saicone.rtag.util.OptionalType;
import com.saicone.rtag.tag.TagBase;
import com.saicone.rtag.tag.TagCompound;
import java.util.Arrays;
import com.saicone.rtag.tag.TagList;
import java.util.HashMap;
import java.util.Map;
import org.jetbrains.annotations.ApiStatus;
import java.util.function.BiPredicate;

public class Rtag extends RtagMirror
{
    private static final BiPredicate<Integer, Object[]> addPredicate;
    private static final BiPredicate<Integer, Object[]> setPredicate;
    public static final Rtag INSTANCE;
    @ApiStatus.Experimental
    public static final Object UNIT;
    private static final Object REGISTRY;
    private final Map<String, RtagDeserializer<Object>> deserializers;
    private final Map<Class<?>, RtagSerializer<Object>> serializers;
    
    @ApiStatus.Experimental
    public static Object getMinecraftRegistry() {
        return Rtag.REGISTRY;
    }
    
    public Rtag() {
        this.deserializers = new HashMap<String, RtagDeserializer<Object>>();
        this.serializers = new HashMap<Class<?>, RtagSerializer<Object>>();
    }
    
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "1.6.0")
    public Rtag(final RtagMirror mirror) {
        this.deserializers = new HashMap<String, RtagDeserializer<Object>>();
        this.serializers = new HashMap<Class<?>, RtagSerializer<Object>>();
    }
    
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "1.6.0")
    public RtagMirror getMirror() {
        return this;
    }
    
    public <T> Rtag putDeserializer(final RtagDeserializer<T> deserializer) {
        this.deserializers.put(deserializer.getOutID(), (RtagDeserializer<Object>)deserializer);
        return this;
    }
    
    public <T> Rtag putSerializer(final Class<T> type, final RtagSerializer<T> serializer) {
        this.serializers.put(type, (RtagSerializer<Object>)serializer);
        return this;
    }
    
    public boolean add(final Object tag, final Object value, final Object... path) {
        if (path.length == 0) {
            return false;
        }
        final Object finalTag = this.getExactOrCreate(tag, path, Rtag.addPredicate);
        if (Rtag.TAG_LIST.isInstance(finalTag)) {
            final Object valueTag = this.newTag(value);
            if (valueTag != null) {
                TagList.add(finalTag, valueTag);
                return true;
            }
        }
        return false;
    }
    
    public boolean set(final Object tag, final Object value, final Object... path) {
        if (path.length == 0) {
            return false;
        }
        final int last = path.length - 1;
        final Object finalTag = this.getExactOrCreate(tag, Arrays.copyOf(path, last), (value == null) ? null : Rtag.setPredicate);
        if (finalTag == null) {
            return false;
        }
        if (value == null) {
            return this.removeExact(finalTag, path[last]);
        }
        return this.setExact(finalTag, value, path[last]);
    }
    
    public boolean setExact(final Object tag, final Object value, final Object key) {
        if (key instanceof Integer && Rtag.TAG_LIST.isInstance(tag)) {
            final Object valueTag = this.newTag(value);
            if (valueTag != null) {
                TagList.set(tag, (int)key, valueTag);
                return true;
            }
        }
        else if (Rtag.TAG_COMPOUND.isInstance(tag)) {
            final Object valueTag = this.newTag(value);
            if (valueTag != null) {
                TagCompound.set(tag, String.valueOf(key), valueTag);
                return true;
            }
        }
        return false;
    }
    
    public boolean merge(final Object tag, final Object value, final boolean replace, final Object... path) {
        return this.getExactOrCreate(tag, path, Rtag.setPredicate, finalTag -> TagCompound.merge(finalTag, this.newTag(value), replace));
    }
    
    public boolean deepMerge(final Object tag, final Object value, final boolean replace, final Object... path) {
        return this.getExactOrCreate(tag, path, Rtag.setPredicate, finalTag -> TagCompound.merge(finalTag, this.newTag(value), replace, true));
    }
    
    public boolean move(final Object tag, final Object[] from, final Object[] to) {
        return this.move(tag, from, to, true);
    }
    
    public boolean move(final Object tag, final Object[] from, final Object[] to, final boolean clear) {
        final Object value = this.getExact(tag, from);
        if (value == null) {
            return false;
        }
        final boolean result = this.set(tag, value, to);
        if (!result) {
            return false;
        }
        if (clear && from.length > 1) {
            Object[] path = from;
            for (int i = 1; i < from.length; ++i) {
                final Object[] copy = Arrays.copyOf(from, from.length - i);
                final int size = TagBase.size(this.getExact(tag, copy));
                if (size < 0) {
                    break;
                }
                if (size > 1) {
                    break;
                }
                path = copy;
            }
            this.set(tag, null, path);
        }
        else {
            this.set(tag, null, from);
        }
        return true;
    }
    
    public boolean removeExact(final Object tag, final Object key) {
        if (key instanceof Integer && Rtag.TAG_LIST.isInstance(tag)) {
            TagList.remove(tag, (int)key);
        }
        else {
            if (!Rtag.TAG_COMPOUND.isInstance(tag)) {
                return false;
            }
            TagCompound.remove(tag, String.valueOf(key));
        }
        return true;
    }
    
    public <T> T get(final Object tag, final Object... path) {
        return OptionalType.cast(this.getTagValue(this.getExact(tag, path)));
    }
    
    public OptionalType getOptional(final Object tag, final Object... path) {
        return OptionalType.of(this.getTagValue(this.getExact(tag, path)));
    }
    
    public Object getExact(final Object tag, final Object... path) {
        return this.getExactOrCreate(tag, path, null);
    }
    
    public Object getExactOrCreate(final Object tag, final Object[] path, final BiPredicate<Integer, Object[]> listPredicate) {
        Object finalTag = tag;
        for (int i = 0; i < path.length; ++i) {
            final Object key = path[i];
            if (key instanceof ThrowableFunction) {
                try {
                    finalTag = ((ThrowableFunction)key).apply(finalTag);
                }
                catch (final Throwable t) {
                    return null;
                }
                if (finalTag == null) {
                    return null;
                }
            }
            else {
                if (key instanceof Integer && Rtag.TAG_LIST.isInstance(finalTag)) {
                    if ((int)key >= 0) {
                        if (TagList.size(finalTag) <= (int)key) {
                            return null;
                        }
                    }
                    else if (TagList.size(finalTag) < Math.abs((int)key)) {
                        return null;
                    }
                    finalTag = TagList.get(finalTag, (int)key);
                    continue;
                }
                if (!Rtag.TAG_COMPOUND.isInstance(finalTag)) {
                    return null;
                }
                final String keyString = String.valueOf(key);
                if (listPredicate != null && TagCompound.notHasKey(finalTag, keyString)) {
                    TagCompound.set(finalTag, keyString, listPredicate.test(i + 1, path) ? TagList.newTag() : TagCompound.newTag());
                }
                finalTag = TagCompound.get(finalTag, keyString);
                if (finalTag == null) {
                    return null;
                }
            }
        }
        return finalTag;
    }
    
    public boolean getExactOrCreate(final Object tag, final Object[] path, final BiPredicate<Integer, Object[]> listPredicate, final Predicate<Object> predicate) {
        final Object finalTag = this.getExactOrCreate(tag, path, listPredicate);
        return finalTag != null && predicate.test(finalTag);
    }
    
    @Override
    public Object getTagValue(final Object tag) {
        final Object object = super.getTagValue(tag);
        if (object instanceof Map) {
            final Object type = ((Map)object).get("rtag==");
            if (type instanceof String && this.deserializers.containsKey(type)) {
                return this.deserializers.get(type).deserialize((Map<String, Object>)object);
            }
        }
        return object;
    }
    
    @Override
    public Object newTag(final Object object) {
        if (object == null) {
            return null;
        }
        if (this.serializers.containsKey(object.getClass())) {
            final RtagSerializer<Object> serializer = this.serializers.get(object.getClass());
            final Map<String, Object> map = serializer.serialize(object);
            map.put("rtag==", serializer.getInID());
            return this.newTag(map);
        }
        return super.newTag(object);
    }
    
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "1.6.0")
    public Object toTag(final Object object) {
        return this.newTag(object);
    }
    
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "1.6.0")
    public <T> T fromTag(final Object tag) {
        return OptionalType.cast(this.getTagValue(tag));
    }
    
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "1.6.0")
    public Object fromTagExact(final Object tag) {
        return this.getTagValue(tag);
    }
    
    static {
        addPredicate = ((index, path) -> path.length == index || path[index] instanceof Integer);
        setPredicate = ((index, path) -> path.length > index && path[index] instanceof Integer);
        INSTANCE = new Rtag();
        Object unit = new Object();
        Object registry = null;
        if (ServerInstance.MAJOR_VERSION >= 14) {
            try {
                unit = ((Object[])EasyLookup.addNMSClass("util.Unit").getDeclaredMethod("values", (Class<?>[])new Class[0]).invoke(null, new Object[0]))[0];
            }
            catch (final Throwable t) {
                t.printStackTrace();
            }
            if (ServerInstance.MAJOR_VERSION >= 20) {
                try {
                    registry = EasyLookup.addOBCClass("CraftRegistry").getDeclaredMethod("getMinecraftRegistry", (Class<?>[])new Class[0]).invoke(null, new Object[0]);
                }
                catch (final Throwable t) {
                    t.printStackTrace();
                }
            }
        }
        UNIT = unit;
        REGISTRY = registry;
    }
}
