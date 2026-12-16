// 
// Decompiled by Procyon v0.6.0
// 

package com.saicone.rtag.tag;

import java.util.UUID;
import java.util.Objects;
import com.saicone.rtag.util.ServerInstance;
import java.util.HashMap;
import com.saicone.rtag.util.EasyLookup;
import java.util.List;
import com.saicone.rtag.RtagMirror;
import java.lang.invoke.MethodHandle;
import com.saicone.rtag.util.ThrowableFunction;
import java.util.Map;

public class TagBase
{
    private static final Class<?> NBT_BASE;
    private static final Map<Class<?>, ThrowableFunction<Object, Object>> newTagFunction;
    private static final Map<Class<?>, ThrowableFunction<Object, Object>> getValueFunction;
    private static final MethodHandle getTypeId;
    private static final MethodHandle tagByte;
    private static final MethodHandle asByte;
    private static final MethodHandle tagByteArray;
    private static final MethodHandle asByteArray;
    private static final MethodHandle tagDouble;
    private static final MethodHandle asDouble;
    private static final MethodHandle tagFloat;
    private static final MethodHandle asFloat;
    private static final MethodHandle tagInt;
    private static final MethodHandle asInt;
    private static final MethodHandle tagIntArray;
    private static final MethodHandle asIntArray;
    private static final MethodHandle tagLong;
    private static final MethodHandle asLong;
    private static final MethodHandle tagLongArray;
    private static final MethodHandle asLongArray;
    private static final MethodHandle tagShort;
    private static final MethodHandle asShort;
    private static final MethodHandle tagString;
    private static final MethodHandle asString;
    
    TagBase() {
    }
    
    private static void newFunction(final ThrowableFunction<Object, Object> function, final Class<?>... classes) {
        for (final Class<?> c : classes) {
            TagBase.newTagFunction.put(c, function);
        }
    }
    
    public static Object newTag(final Object object) throws IllegalArgumentException {
        if (object == null) {
            return null;
        }
        final ThrowableFunction<Object, Object> function = TagBase.newTagFunction.get(object.getClass());
        if (function == null) {
            throw new IllegalArgumentException("The object type " + object.getClass().getName() + " cannot be used to create NBTBase tag using TagBase class");
        }
        try {
            return function.apply(object);
        }
        catch (final Throwable t) {
            throw new RuntimeException("Cannot create NBTBase object from " + object.getClass().getName() + " object", t);
        }
    }
    
    public static Object newTag(final RtagMirror mirror, final Object object) throws IllegalArgumentException {
        try {
            return newTag(object);
        }
        catch (final IllegalArgumentException e) {
            if (object instanceof List) {
                return TagList.newTag(mirror, (List<Object>)object);
            }
            return TagCompound.newTag(mirror, object);
        }
    }
    
    public static boolean isTag(final Object object) {
        return TagBase.NBT_BASE.isInstance(object);
    }
    
    public static boolean isTypeOf(final Object tag, final byte type) {
        return getTypeId(tag) == type;
    }
    
    public static boolean isTypeOf(final Object tag1, final Object tag2) {
        return getTypeId(tag1) == getTypeId(tag2);
    }
    
    public static Object clone(final Object tag) {
        return newTag(getValue(tag));
    }
    
    public static byte getTypeId(final Object tag) {
        try {
            return TagBase.getTypeId.invoke(tag);
        }
        catch (final Throwable t) {
            throw new RuntimeException(t);
        }
    }
    
    public static Object getValue(final Object tag) throws IllegalArgumentException {
        if (tag == null) {
            return null;
        }
        final ThrowableFunction<Object, Object> function = TagBase.getValueFunction.get(tag.getClass());
        if (function == null) {
            throw new IllegalArgumentException("The object type " + tag.getClass().getName() + " is not supported by TagBase class");
        }
        try {
            return function.apply(tag);
        }
        catch (final Throwable t) {
            throw new RuntimeException("Cannot get java object from " + tag.getClass().getName() + " class", t);
        }
    }
    
    public static Object getValue(final RtagMirror mirror, final Object tag) throws IllegalArgumentException {
        try {
            return getValue(tag);
        }
        catch (final IllegalArgumentException e) {
            if (TagCompound.isTagCompound(tag)) {
                return TagCompound.getValue(mirror, tag);
            }
            if (TagList.isTagList(tag)) {
                return TagList.getValue(mirror, tag);
            }
            throw e;
        }
    }
    
    public static int size(final Object tag) {
        if (TagCompound.isTagCompound(tag)) {
            return TagCompound.getValue(tag).size();
        }
        if (TagList.isTagList(tag)) {
            return TagList.size(tag);
        }
        return -1;
    }
    
    public static void clear(final Object tag) {
        if (TagCompound.isTagCompound(tag)) {
            TagCompound.clear(tag);
        }
        else if (TagList.isTagList(tag)) {
            TagList.clear(tag);
        }
    }
    
    static {
        NBT_BASE = EasyLookup.classById("NBTBase");
        newTagFunction = new HashMap<Class<?>, ThrowableFunction<Object, Object>>();
        getValueFunction = new HashMap<Class<?>, ThrowableFunction<Object, Object>>();
        MethodHandle method$getTypeId = null;
        MethodHandle new$Byte = null;
        MethodHandle new$ByteArray = null;
        MethodHandle new$Double = null;
        MethodHandle new$Float = null;
        MethodHandle new$Int = null;
        MethodHandle new$IntArray = null;
        MethodHandle new$Long = null;
        MethodHandle new$LongArray = null;
        MethodHandle new$Short = null;
        MethodHandle new$String = null;
        MethodHandle get$Byte = null;
        MethodHandle get$ByteArray = null;
        MethodHandle get$Double = null;
        MethodHandle get$Float = null;
        MethodHandle get$Int = null;
        MethodHandle get$IntArray = null;
        MethodHandle get$Long = null;
        MethodHandle get$LongArray = null;
        MethodHandle get$Short = null;
        MethodHandle get$String = null;
        try {
            String getTypeId2 = "getTypeId";
            String asByte2;
            String asDouble2;
            String asFloat2;
            String data = asFloat2 = (asDouble2 = (asByte2 = "data"));
            String asLongArray2 = "b";
            String asString2 = data;
            if (ServerInstance.Type.MOJANG_MAPPED) {
                getTypeId2 = "getId";
                asLongArray2 = "data";
            }
            else if (ServerInstance.Release.UNIVERSAL) {
                if (ServerInstance.VERSION >= 19.02) {
                    getTypeId2 = "b";
                }
                else if (ServerInstance.MAJOR_VERSION >= 18) {
                    getTypeId2 = "a";
                }
                data = "c";
                asByte2 = "x";
                asDouble2 = "w";
                asFloat2 = "w";
                asLongArray2 = "c";
                asString2 = "A";
            }
            else if (ServerInstance.MAJOR_VERSION == 13 || ServerInstance.MAJOR_VERSION == 14) {
                asLongArray2 = "f";
            }
            method$getTypeId = EasyLookup.method(TagBase.NBT_BASE, getTypeId2, Byte.TYPE, new Object[0]);
            new$Byte = EasyLookup.unreflectConstructor("NBTTagByte", Byte.TYPE);
            get$Byte = EasyLookup.getter("NBTTagByte", asByte2, Byte.TYPE);
            new$ByteArray = EasyLookup.unreflectConstructor("NBTTagByteArray", byte[].class);
            get$ByteArray = EasyLookup.getter("NBTTagByteArray", data, byte[].class);
            new$Double = EasyLookup.unreflectConstructor("NBTTagDouble", Double.TYPE);
            get$Double = EasyLookup.getter("NBTTagDouble", asDouble2, Double.TYPE);
            new$Float = EasyLookup.unreflectConstructor("NBTTagFloat", Float.TYPE);
            get$Float = EasyLookup.getter("NBTTagFloat", asFloat2, Float.TYPE);
            new$Int = EasyLookup.unreflectConstructor("NBTTagInt", Integer.TYPE);
            get$Int = EasyLookup.getter("NBTTagInt", data, Integer.TYPE);
            new$IntArray = EasyLookup.unreflectConstructor("NBTTagIntArray", "int[]");
            get$IntArray = EasyLookup.getter("NBTTagIntArray", data, "int[]");
            new$Long = EasyLookup.unreflectConstructor("NBTTagLong", Long.TYPE);
            get$Long = EasyLookup.getter("NBTTagLong", data, Long.TYPE);
            if (ServerInstance.MAJOR_VERSION >= 12) {
                new$LongArray = EasyLookup.unreflectConstructor("NBTTagLongArray", "long[]");
                get$LongArray = EasyLookup.getter("NBTTagLongArray", asLongArray2, "long[]");
            }
            new$Short = EasyLookup.unreflectConstructor("NBTTagShort", Short.TYPE);
            get$Short = EasyLookup.getter("NBTTagShort", data, Short.TYPE);
            new$String = EasyLookup.unreflectConstructor("NBTTagString", String.class);
            get$String = EasyLookup.getter("NBTTagString", asString2, String.class);
        }
        catch (final NoSuchMethodException | IllegalAccessException | NoSuchFieldException e) {
            e.printStackTrace();
        }
        getTypeId = method$getTypeId;
        tagByte = new$Byte;
        tagByteArray = new$ByteArray;
        tagDouble = new$Double;
        tagFloat = new$Float;
        tagInt = new$Int;
        tagIntArray = new$IntArray;
        tagLong = new$Long;
        tagLongArray = new$LongArray;
        tagShort = new$Short;
        tagString = new$String;
        asByte = get$Byte;
        asByteArray = get$ByteArray;
        asDouble = get$Double;
        asFloat = get$Float;
        asInt = get$Int;
        asIntArray = get$IntArray;
        asLong = get$Long;
        asLongArray = get$LongArray;
        asShort = get$Short;
        asString = get$String;
        final MethodHandle tagByte2 = TagBase.tagByte;
        Objects.requireNonNull(tagByte2);
        newFunction(tagByte2::invoke, Byte.TYPE, Byte.class);
        newFunction(bool -> TagBase.tagByte.invoke((byte)(byte)(((boolean)bool) ? 1 : 0)), Boolean.TYPE, Boolean.class);
        final Map<Class<?>, ThrowableFunction<Object, Object>> getValueFunction2 = TagBase.getValueFunction;
        final Class<?> classById = EasyLookup.classById("NBTTagByte");
        final MethodHandle asByte3 = TagBase.asByte;
        Objects.requireNonNull(asByte3);
        getValueFunction2.put(classById, asByte3::invoke);
        final Map<Class<?>, ThrowableFunction<Object, Object>> newTagFunction2 = TagBase.newTagFunction;
        final Class<?> classById2 = EasyLookup.classById("byte[]");
        final MethodHandle tagByteArray2 = TagBase.tagByteArray;
        Objects.requireNonNull(tagByteArray2);
        newTagFunction2.put(classById2, tagByteArray2::invoke);
        final Map<Class<?>, ThrowableFunction<Object, Object>> getValueFunction3 = TagBase.getValueFunction;
        final Class<?> classById3 = EasyLookup.classById("NBTTagByteArray");
        final MethodHandle asByteArray2 = TagBase.asByteArray;
        Objects.requireNonNull(asByteArray2);
        getValueFunction3.put(classById3, asByteArray2::invoke);
        final MethodHandle tagDouble2 = TagBase.tagDouble;
        Objects.requireNonNull(tagDouble2);
        newFunction(tagDouble2::invoke, Double.TYPE, Double.class);
        final Map<Class<?>, ThrowableFunction<Object, Object>> getValueFunction4 = TagBase.getValueFunction;
        final Class<?> classById4 = EasyLookup.classById("NBTTagDouble");
        final MethodHandle asDouble3 = TagBase.asDouble;
        Objects.requireNonNull(asDouble3);
        getValueFunction4.put(classById4, asDouble3::invoke);
        final MethodHandle tagFloat2 = TagBase.tagFloat;
        Objects.requireNonNull(tagFloat2);
        newFunction(tagFloat2::invoke, Float.TYPE, Float.class);
        final Map<Class<?>, ThrowableFunction<Object, Object>> getValueFunction5 = TagBase.getValueFunction;
        final Class<?> classById5 = EasyLookup.classById("NBTTagFloat");
        final MethodHandle asFloat3 = TagBase.asFloat;
        Objects.requireNonNull(asFloat3);
        getValueFunction5.put(classById5, asFloat3::invoke);
        final MethodHandle tagInt2 = TagBase.tagInt;
        Objects.requireNonNull(tagInt2);
        newFunction(tagInt2::invoke, Integer.TYPE, Integer.class);
        final Map<Class<?>, ThrowableFunction<Object, Object>> getValueFunction6 = TagBase.getValueFunction;
        final Class<?> classById6 = EasyLookup.classById("NBTTagInt");
        final MethodHandle asInt2 = TagBase.asInt;
        Objects.requireNonNull(asInt2);
        getValueFunction6.put(classById6, asInt2::invoke);
        final Map<Class<?>, ThrowableFunction<Object, Object>> newTagFunction3 = TagBase.newTagFunction;
        final Class<?> classById7 = EasyLookup.classById("int[]");
        final MethodHandle tagIntArray2 = TagBase.tagIntArray;
        Objects.requireNonNull(tagIntArray2);
        newTagFunction3.put(classById7, tagIntArray2::invoke);
        final Map<Class<?>, ThrowableFunction<Object, Object>> getValueFunction7 = TagBase.getValueFunction;
        final Class<?> classById8 = EasyLookup.classById("NBTTagIntArray");
        final MethodHandle asIntArray2 = TagBase.asIntArray;
        Objects.requireNonNull(asIntArray2);
        getValueFunction7.put(classById8, asIntArray2::invoke);
        final MethodHandle tagLong2 = TagBase.tagLong;
        Objects.requireNonNull(tagLong2);
        newFunction(tagLong2::invoke, Long.TYPE, Long.class);
        final Map<Class<?>, ThrowableFunction<Object, Object>> getValueFunction8 = TagBase.getValueFunction;
        final Class<?> classById9 = EasyLookup.classById("NBTTagLong");
        final MethodHandle asLong2 = TagBase.asLong;
        Objects.requireNonNull(asLong2);
        getValueFunction8.put(classById9, asLong2::invoke);
        if (ServerInstance.MAJOR_VERSION >= 12) {
            final Map<Class<?>, ThrowableFunction<Object, Object>> newTagFunction4 = TagBase.newTagFunction;
            final Class<?> classById10 = EasyLookup.classById("long[]");
            final MethodHandle tagLongArray2 = TagBase.tagLongArray;
            Objects.requireNonNull(tagLongArray2);
            newTagFunction4.put(classById10, tagLongArray2::invoke);
            final Map<Class<?>, ThrowableFunction<Object, Object>> getValueFunction9 = TagBase.getValueFunction;
            final Class<?> classById11 = EasyLookup.classById("NBTTagLongArray");
            final MethodHandle asLongArray3 = TagBase.asLongArray;
            Objects.requireNonNull(asLongArray3);
            getValueFunction9.put(classById11, asLongArray3::invoke);
        }
        final MethodHandle tagShort2 = TagBase.tagShort;
        Objects.requireNonNull(tagShort2);
        newFunction(tagShort2::invoke, Short.TYPE, Short.class);
        final Map<Class<?>, ThrowableFunction<Object, Object>> getValueFunction10 = TagBase.getValueFunction;
        final Class<?> classById12 = EasyLookup.classById("NBTTagShort");
        final MethodHandle asShort2 = TagBase.asShort;
        Objects.requireNonNull(asShort2);
        getValueFunction10.put(classById12, asShort2::invoke);
        final Map<Class<?>, ThrowableFunction<Object, Object>> newTagFunction5 = TagBase.newTagFunction;
        final Class<String> clazz = String.class;
        final MethodHandle tagString2 = TagBase.tagString;
        Objects.requireNonNull(tagString2);
        newTagFunction5.put(clazz, tagString2::invoke);
        TagBase.newTagFunction.put(UUID.class, uuid -> TagBase.tagString.invoke(uuid.toString()));
        final Map<Class<?>, ThrowableFunction<Object, Object>> getValueFunction11 = TagBase.getValueFunction;
        final Class<?> classById13 = EasyLookup.classById("NBTTagString");
        final MethodHandle asString3 = TagBase.asString;
        Objects.requireNonNull(asString3);
        getValueFunction11.put(classById13, asString3::invoke);
    }
}
