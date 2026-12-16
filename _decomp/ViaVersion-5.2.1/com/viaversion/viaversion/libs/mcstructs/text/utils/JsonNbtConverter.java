// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.text.utils;

import java.math.BigDecimal;
import com.viaversion.nbt.tag.DoubleTag;
import com.viaversion.nbt.tag.FloatTag;
import com.viaversion.nbt.tag.ShortTag;
import com.viaversion.viaversion.libs.gson.JsonNull;
import java.util.List;
import com.viaversion.nbt.tag.LongTag;
import com.viaversion.nbt.tag.IntTag;
import com.viaversion.nbt.tag.ByteTag;
import java.util.ArrayList;
import java.util.Iterator;
import com.viaversion.nbt.tag.LongArrayTag;
import com.viaversion.nbt.tag.IntArrayTag;
import java.util.Map;
import com.viaversion.viaversion.libs.gson.JsonObject;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.nbt.tag.ListTag;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.viaversion.libs.gson.JsonArray;
import com.viaversion.nbt.tag.ByteArrayTag;
import com.viaversion.viaversion.libs.gson.JsonPrimitive;
import com.viaversion.nbt.tag.NumberTag;
import com.viaversion.viaversion.libs.gson.JsonElement;
import javax.annotation.Nullable;
import com.viaversion.nbt.tag.Tag;

public class JsonNbtConverter
{
    @Nullable
    public static JsonElement toJson(@Nullable final Tag tag) {
        if (tag == null) {
            return null;
        }
        if (tag instanceof NumberTag) {
            return new JsonPrimitive(((NumberTag)tag).getValue());
        }
        if (tag instanceof ByteArrayTag) {
            final JsonArray byteArray = new JsonArray();
            for (final byte b : ((ByteArrayTag)tag).getValue()) {
                byteArray.add(b);
            }
            return byteArray;
        }
        if (tag instanceof StringTag) {
            return new JsonPrimitive(((StringTag)tag).getValue());
        }
        if (tag instanceof ListTag) {
            final JsonArray list = new JsonArray();
            final ListTag<Tag> listTag = (ListTag<Tag>)tag;
            for (Tag tagInList : listTag.getValue()) {
                if (CompoundTag.class == listTag.getElementType()) {
                    final CompoundTag compound = (CompoundTag)tagInList;
                    if (compound.size() == 1) {
                        final Tag wrappedTag = compound.get("");
                        if (wrappedTag != null) {
                            tagInList = wrappedTag;
                        }
                    }
                }
                list.add(toJson(tagInList));
            }
            return list;
        }
        if (tag instanceof CompoundTag) {
            final JsonObject compound2 = new JsonObject();
            for (final Map.Entry<String, Tag> entry : ((CompoundTag)tag).getValue().entrySet()) {
                compound2.add(entry.getKey(), toJson(entry.getValue()));
            }
            return compound2;
        }
        if (tag instanceof IntArrayTag) {
            final JsonArray intArray = new JsonArray();
            for (final int i : ((IntArrayTag)tag).getValue()) {
                intArray.add(i);
            }
            return intArray;
        }
        if (tag instanceof LongArrayTag) {
            final JsonArray longArray = new JsonArray();
            for (final long l : ((LongArrayTag)tag).getValue()) {
                longArray.add(l);
            }
            return longArray;
        }
        throw new IllegalArgumentException("Unknown Nbt type: " + tag);
    }
    
    @Nullable
    public static Tag toNbt(@Nullable final JsonElement element) {
        if (element == null) {
            return null;
        }
        if (element instanceof JsonObject) {
            final JsonObject object = element.getAsJsonObject();
            final CompoundTag compound = new CompoundTag();
            for (final Map.Entry<String, JsonElement> entry : object.entrySet()) {
                compound.put(entry.getKey(), toNbt(entry.getValue()));
            }
            return compound;
        }
        if (element instanceof JsonArray) {
            final JsonArray array = element.getAsJsonArray();
            final List<Tag> nbtTags = new ArrayList<Tag>();
            Tag listType = null;
            boolean mixedList = false;
            for (final JsonElement arrayElement : array) {
                final Tag tag = toNbt(arrayElement);
                nbtTags.add(tag);
                listType = getListType(listType, tag);
                if (listType == null) {
                    mixedList = true;
                }
            }
            if (listType == null) {
                return new ListTag<Object>();
            }
            if (mixedList) {
                final ListTag<CompoundTag> list = new ListTag<CompoundTag>();
                for (final Tag tag : nbtTags) {
                    if (tag instanceof CompoundTag) {
                        list.add((CompoundTag)tag);
                    }
                    else {
                        final CompoundTag entries = new CompoundTag();
                        entries.put("", tag);
                        list.add(entries);
                    }
                }
                return list;
            }
            if (listType instanceof ByteTag) {
                final byte[] bytes = new byte[nbtTags.size()];
                for (int i = 0; i < nbtTags.size(); ++i) {
                    bytes[i] = nbtTags.get(i).asByte();
                }
                return new ByteArrayTag(bytes);
            }
            if (listType instanceof IntTag) {
                final int[] ints = new int[nbtTags.size()];
                for (int i = 0; i < nbtTags.size(); ++i) {
                    ints[i] = nbtTags.get(i).asInt();
                }
                return new IntArrayTag(ints);
            }
            if (listType instanceof LongTag) {
                final long[] longs = new long[nbtTags.size()];
                for (int i = 0; i < nbtTags.size(); ++i) {
                    longs[i] = nbtTags.get(i).asLong();
                }
                return new LongArrayTag(longs);
            }
            return new ListTag<Object>(nbtTags);
        }
        else {
            if (element instanceof JsonNull) {
                return null;
            }
            if (element instanceof JsonPrimitive) {
                final JsonPrimitive primitive = element.getAsJsonPrimitive();
                if (primitive.isString()) {
                    return new StringTag(primitive.getAsString());
                }
                if (primitive.isBoolean()) {
                    return new ByteTag(primitive.getAsBoolean());
                }
                final BigDecimal number = primitive.getAsBigDecimal();
                try {
                    final long l = number.longValueExact();
                    if ((byte)l == l) {
                        return new ByteTag((byte)l);
                    }
                    if ((short)l == l) {
                        return new ShortTag((short)l);
                    }
                    if ((int)l == l) {
                        return new IntTag((int)l);
                    }
                    return new LongTag(l);
                }
                catch (final ArithmeticException e) {
                    final double d = number.doubleValue();
                    if ((float)d == d) {
                        return new FloatTag((float)d);
                    }
                    return new DoubleTag(d);
                }
            }
            throw new IllegalArgumentException("Unknown JsonElement type: " + element.getClass().getName());
        }
    }
    
    private static Tag getListType(final Tag current, final Tag tag) {
        if (current == null) {
            return tag;
        }
        if (tag == null || current.getClass() != tag.getClass()) {
            return null;
        }
        return current;
    }
}
