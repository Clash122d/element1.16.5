// 
// Decompiled by Procyon v0.6.0
// 

package com.saicone.rtag.tag;

import com.saicone.rtag.util.EasyLookup;
import java.util.function.BiPredicate;
import java.util.Iterator;
import com.saicone.rtag.RtagMirror;
import com.saicone.rtag.util.ServerInstance;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.lang.invoke.MethodHandle;

public class TagList
{
    private static final Class<?> NBT_LIST;
    private static final MethodHandle newEmpty;
    private static final MethodHandle newList;
    private static final MethodHandle clone;
    private static final MethodHandle getTypeField;
    private static final MethodHandle setTypeField;
    private static final MethodHandle setListField;
    private static final MethodHandle getListField;
    
    TagList() {
    }
    
    public static Object newTag() {
        try {
            return TagList.newEmpty.invoke();
        }
        catch (final Throwable t) {
            throw new RuntimeException(t);
        }
    }
    
    public static <T> Object newTag(final List<T> list) {
        if (list == null || list.isEmpty()) {
            return newTag();
        }
        try {
            list.addAll((Collection<? extends T>)List.of());
        }
        catch (final UnsupportedOperationException e) {
            return newTag(new ArrayList<Object>(list));
        }
        return newUncheckedTag((List<Object>)list);
    }
    
    public static <T> Object newUncheckedTag(final List<T> list) {
        final byte type = TagBase.getTypeId(list.get(0));
        try {
            if (ServerInstance.MAJOR_VERSION >= 15) {
                return TagList.newList.invoke((List)list, type);
            }
            final Object tag = newTag();
            TagList.setTypeField.invoke(tag, type);
            try {
                TagList.setListField.invoke(tag, (List)list);
            }
            catch (final ClassCastException e) {
                getValue(tag).addAll(list);
            }
            return tag;
        }
        catch (final Throwable t) {
            throw new RuntimeException(t);
        }
    }
    
    public static <T> Object newTag(final RtagMirror mirror, final List<T> list) {
        if (list == null || list.isEmpty()) {
            return newTag();
        }
        final List<Object> tags = new ArrayList<Object>();
        for (final Object value : list) {
            tags.add(mirror.newTag(value));
        }
        return newUncheckedTag(tags);
    }
    
    public static boolean isTagList(final Object object) {
        return TagList.NBT_LIST.isInstance(object);
    }
    
    public static Object clone(final Object tag) {
        try {
            return TagList.clone.invoke(tag);
        }
        catch (final Throwable t) {
            throw new RuntimeException(t);
        }
    }
    
    public static Object clone(final Object tag, final BiPredicate<Object, Integer> filter) {
        final List<Object> list = getValue(tag);
        if (list.isEmpty()) {
            return newTag();
        }
        final List<Object> listCopy = new ArrayList<Object>();
        for (int i = 0; i < list.size(); ++i) {
            final Object o = list.get(i);
            if (filter.test(o, i)) {
                listCopy.add(o);
            }
        }
        return newUncheckedTag(listCopy);
    }
    
    public static List<Object> getValue(final Object tag) {
        try {
            return TagList.getListField.invoke(tag);
        }
        catch (final Throwable t) {
            throw new RuntimeException(t);
        }
    }
    
    public static List<Object> getValue(final RtagMirror mirror, final Object tag) {
        final List<Object> list = new ArrayList<Object>();
        if (tag != null) {
            for (final Object object : getValue(tag)) {
                list.add(mirror.getTagValue(object));
            }
        }
        return list;
    }
    
    public static byte getType(final Object tag) {
        try {
            return TagList.getTypeField.invoke(tag);
        }
        catch (final Throwable t) {
            throw new RuntimeException(t);
        }
    }
    
    public static int size(final Object tag) {
        return getValue(tag).size();
    }
    
    public static boolean contains(final Object listTag, final Object tag) {
        return getValue(listTag).contains(tag);
    }
    
    public static void add(final Object listTag, final Object tag) {
        final byte listType = getType(listTag);
        if (listType == 0) {
            setType(listTag, TagBase.getTypeId(tag));
        }
        else if (!TagBase.isTypeOf(tag, listType)) {
            return;
        }
        getValue(listTag).add(tag);
    }
    
    public static void add(final Object listTag, final Object... tags) {
        final byte listType = getType(listTag);
        if (listType == 0) {
            setType(listTag, TagBase.getTypeId(tags[0]));
        }
        else if (!TagBase.isTypeOf(tags[0], getType(listTag))) {
            return;
        }
        final List<Object> list = getValue(listTag);
        for (final Object tag : tags) {
            list.add(tag);
        }
    }
    
    public static Object remove(final Object tag, final int index) {
        return getValue(tag).remove(index);
    }
    
    public static void set(final Object listTag, final int index, final Object tag) {
        getValue(listTag).set(index, tag);
    }
    
    public static void setType(final Object tag, final byte type) {
        try {
            TagList.setTypeField.invoke(tag, type);
        }
        catch (final Throwable t) {
            throw new RuntimeException(t);
        }
    }
    
    public static void setValue(final Object tag, final List<Object> list) {
        if (list.isEmpty()) {
            clear(tag);
        }
        else {
            final byte type = TagBase.getTypeId(list.get(0));
            try {
                TagList.setTypeField.invoke(tag, type);
                TagList.setListField.invoke(tag, (List)list);
            }
            catch (final Throwable t) {
                throw new RuntimeException(t);
            }
        }
    }
    
    public static Object get(final Object tag, final int index) {
        final List<Object> value = getValue(tag);
        return value.get((index >= 0) ? index : (value.size() + index));
    }
    
    public static void clear(final Object tag) {
        getValue(tag).clear();
        setType(tag, (byte)0);
    }
    
    static {
        NBT_LIST = EasyLookup.classById("NBTTagList");
        MethodHandle new$EmptyList = null;
        MethodHandle new$List = null;
        MethodHandle method$clone = null;
        MethodHandle get$type = null;
        MethodHandle get$list = null;
        MethodHandle set$type = null;
        MethodHandle set$list = null;
        try {
            String clone2 = "clone";
            String type = "type";
            String list = "list";
            if (ServerInstance.Type.MOJANG_MAPPED) {
                clone2 = "copy";
            }
            else if (ServerInstance.Release.UNIVERSAL) {
                list = "c";
                type = "w";
                if (ServerInstance.VERSION >= 19.03) {
                    clone2 = "e";
                }
                else if (ServerInstance.MAJOR_VERSION >= 18) {
                    clone2 = "d";
                }
            }
            else if (ServerInstance.MAJOR_VERSION >= 10 && ServerInstance.MAJOR_VERSION <= 13) {
                clone2 = "d";
            }
            new$EmptyList = EasyLookup.constructor(TagList.NBT_LIST, new Object[0]);
            if (ServerInstance.MAJOR_VERSION >= 15) {
                new$List = EasyLookup.constructor(TagList.NBT_LIST, List.class, Byte.TYPE);
            }
            method$clone = EasyLookup.method(TagList.NBT_LIST, clone2, TagList.NBT_LIST, new Object[0]);
            get$type = EasyLookup.getter(TagList.NBT_LIST, type, Byte.TYPE);
            set$type = EasyLookup.setter(TagList.NBT_LIST, type, Byte.TYPE);
            get$list = EasyLookup.getter(TagList.NBT_LIST, list, List.class);
            set$list = EasyLookup.setter(TagList.NBT_LIST, list, List.class);
        }
        catch (final NoSuchMethodException | IllegalAccessException | NoSuchFieldException e) {
            e.printStackTrace();
        }
        newEmpty = new$EmptyList;
        newList = new$List;
        clone = method$clone;
        setTypeField = set$type;
        getTypeField = get$type;
        setListField = set$list;
        getListField = get$list;
    }
}
