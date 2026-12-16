// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.util;

import java.util.Iterator;
import java.util.Map;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.nbt.tag.NumberTag;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.nbt.tag.ListTag;
import com.viaversion.nbt.tag.CompoundTag;

public final class TagUtil
{
    public static ListTag<CompoundTag> getRegistryEntries(final CompoundTag tag, final String key) {
        return getRegistryEntries(tag, key, null);
    }
    
    public static ListTag<CompoundTag> getRegistryEntries(final CompoundTag tag, final String key, final ListTag<CompoundTag> defaultValue) {
        final CompoundTag registry = getNamespacedCompoundTag(tag, key);
        if (registry == null) {
            return defaultValue;
        }
        return registry.getListTag("value", CompoundTag.class);
    }
    
    public static ListTag<CompoundTag> removeRegistryEntries(final CompoundTag tag, final String key) {
        return removeRegistryEntries(tag, key, null);
    }
    
    public static ListTag<CompoundTag> removeRegistryEntries(final CompoundTag tag, final String key, final ListTag<CompoundTag> defaultValue) {
        String currentKey = Key.namespaced(key);
        CompoundTag registry = tag.getCompoundTag(currentKey);
        if (registry == null) {
            currentKey = Key.stripMinecraftNamespace(key);
            registry = tag.getCompoundTag(currentKey);
            if (registry == null) {
                return defaultValue;
            }
        }
        tag.remove(currentKey);
        return registry.getListTag("value", CompoundTag.class);
    }
    
    public static boolean removeNamespaced(final CompoundTag tag, final String key) {
        return tag.remove(Key.namespaced(key)) != null || tag.remove(Key.stripMinecraftNamespace(key)) != null;
    }
    
    public static boolean containsNamespaced(final CompoundTag tag, final String key) {
        return tag.contains(Key.namespaced(key)) || tag.contains(Key.stripMinecraftNamespace(key));
    }
    
    public static CompoundTag getNamespacedCompoundTag(final CompoundTag tag, final String key) {
        final CompoundTag compoundTag = tag.getCompoundTag(Key.namespaced(key));
        return (compoundTag != null) ? compoundTag : tag.getCompoundTag(Key.stripMinecraftNamespace(key));
    }
    
    public static ListTag<CompoundTag> getNamespacedCompoundTagList(final CompoundTag tag, final String key) {
        final ListTag<CompoundTag> listTag = tag.getListTag(Key.namespaced(key), CompoundTag.class);
        return (listTag != null) ? listTag : tag.getListTag(Key.stripMinecraftNamespace(key), CompoundTag.class);
    }
    
    public static StringTag getNamespacedStringTag(final CompoundTag tag, final String key) {
        final StringTag stringTag = tag.getStringTag(Key.namespaced(key));
        return (stringTag != null) ? stringTag : tag.getStringTag(Key.stripMinecraftNamespace(key));
    }
    
    public static NumberTag getNamespacedNumberTag(final CompoundTag tag, final String key) {
        final NumberTag numberTag = tag.getNumberTag(Key.namespaced(key));
        return (numberTag != null) ? numberTag : tag.getNumberTag(Key.stripMinecraftNamespace(key));
    }
    
    public static Tag handleDeep(final Tag tag, final TagUpdater consumer) {
        return handleDeep(null, tag, consumer);
    }
    
    private static Tag handleDeep(final String key, final Tag tag, final TagUpdater consumer) {
        if (tag instanceof final CompoundTag compoundTag) {
            for (final Map.Entry<String, Tag> entry : compoundTag.entrySet()) {
                final Tag updatedTag = handleDeep(entry.getKey(), entry.getValue(), consumer);
                entry.setValue(updatedTag);
            }
        }
        else if (tag instanceof ListTag) {
            final ListTag<?> listTag = (ListTag<?>)tag;
            handleListTag(listTag, consumer);
        }
        return consumer.update(key, tag);
    }
    
    private static <T extends Tag> void handleListTag(final ListTag<T> listTag, final TagUpdater consumer) {
        listTag.getValue().replaceAll(t -> handleDeep(null, t, consumer));
    }
    
    @FunctionalInterface
    public interface TagUpdater
    {
        Tag update(final String p0, final Tag p1);
    }
}
