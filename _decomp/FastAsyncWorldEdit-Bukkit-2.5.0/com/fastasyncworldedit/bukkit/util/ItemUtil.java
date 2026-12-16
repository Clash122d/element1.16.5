// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.bukkit.util;

import com.sk89q.worldedit.bukkit.fastutil.ints.Int2ObjectMap;
import com.sk89q.jnbt.CompoundTag;
import com.fastasyncworldedit.core.util.ReflectionUtils;
import org.bukkit.inventory.ItemStack;
import com.google.gson.internal.$Gson$Preconditions;
import com.sk89q.worldedit.bukkit.WorldEditPlugin;
import com.sk89q.jnbt.Tag;
import java.lang.ref.WeakReference;
import com.sk89q.worldedit.bukkit.fastutil.ints.Int2ObjectOpenHashMap;
import java.lang.ref.SoftReference;
import com.sk89q.worldedit.bukkit.adapter.BukkitImplAdapter;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class ItemUtil
{
    private final Method methodAsNMSCopy;
    private final Method methodGetTag;
    private final Method methodHasTag;
    private final Method methodSetTag;
    private final Method methodAsBukkitCopy;
    private final Field fieldHandle;
    private final BukkitImplAdapter adapter;
    private SoftReference<Int2ObjectOpenHashMap<WeakReference<Tag>>> hashToNMSTag;
    
    public ItemUtil() throws Exception {
        this.hashToNMSTag = new SoftReference<Int2ObjectOpenHashMap<WeakReference<Tag>>>(new Int2ObjectOpenHashMap<WeakReference<Tag>>());
        $Gson$Preconditions.checkNotNull((Object)(this.adapter = WorldEditPlugin.getInstance().getBukkitImplAdapter()));
        final Class<?> classCraftItemStack = BukkitReflectionUtils.getCbClass("inventory.CraftItemStack");
        final Class<?> classNMSItem = BukkitReflectionUtils.getNmsClass("ItemStack");
        this.methodAsNMSCopy = ReflectionUtils.setAccessible(classCraftItemStack.getDeclaredMethod("asNMSCopy", ItemStack.class));
        this.methodHasTag = ReflectionUtils.setAccessible(classNMSItem.getDeclaredMethod("hasTag", (Class<?>[])new Class[0]));
        this.methodGetTag = ReflectionUtils.setAccessible(classNMSItem.getDeclaredMethod("getTag", (Class<?>[])new Class[0]));
        this.fieldHandle = ReflectionUtils.setAccessible(classCraftItemStack.getDeclaredField("handle"));
        final Class<?> classNBTTagCompound = BukkitReflectionUtils.getNmsClass("NBTTagCompound");
        this.methodSetTag = ReflectionUtils.setAccessible(classNMSItem.getDeclaredMethod("setTag", classNBTTagCompound));
        this.methodAsBukkitCopy = ReflectionUtils.setAccessible(classCraftItemStack.getDeclaredMethod("asBukkitCopy", classNMSItem));
    }
    
    public Object getNMSItem(final ItemStack item) {
        try {
            Object nmsItem = this.fieldHandle.get(item);
            if (nmsItem == null) {
                nmsItem = this.methodAsNMSCopy.invoke(null, item);
            }
            return nmsItem;
        }
        catch (final Throwable e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public CompoundTag getNBT(final ItemStack item) {
        try {
            if (!item.hasItemMeta()) {
                return null;
            }
            Object nmsItem = this.fieldHandle.get(item);
            if (nmsItem == null) {
                nmsItem = this.methodAsNMSCopy.invoke(null, item);
            }
            if (this.methodHasTag.invoke(nmsItem, new Object[0]).equals(true)) {
                final Object nmsTag = this.methodGetTag.invoke(nmsItem, new Object[0]);
                if (nmsTag == null) {
                    return null;
                }
                Int2ObjectOpenHashMap<WeakReference<Tag>> map = this.hashToNMSTag.get();
                if (map == null) {
                    map = new Int2ObjectOpenHashMap<WeakReference<Tag>>();
                    this.hashToNMSTag = new SoftReference<Int2ObjectOpenHashMap<WeakReference<Tag>>>(new Int2ObjectOpenHashMap<WeakReference<Tag>>(map));
                }
                final WeakReference<Tag> nativeTagRef = map.get(nmsTag.hashCode());
                if (nativeTagRef != null) {
                    final Tag nativeTag = nativeTagRef.get();
                    if (nativeTag != null) {
                        return (CompoundTag)nativeTag;
                    }
                }
                final Tag nativeTag = this.adapter.toNative(nmsTag);
                map.put(nmsTag.hashCode(), new WeakReference<Tag>(nativeTag));
                return null;
            }
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
        return null;
    }
    
    public ItemStack setNBT(final ItemStack item, final CompoundTag tag) {
        try {
            Object nmsItem = this.fieldHandle.get(item);
            boolean copy = false;
            if (nmsItem == null) {
                copy = true;
                nmsItem = this.methodAsNMSCopy.invoke(null, item);
            }
            final Object nmsTag = this.adapter.fromNative(tag);
            this.methodSetTag.invoke(nmsItem, nmsTag);
            if (copy) {
                return (ItemStack)this.methodAsBukkitCopy.invoke(null, nmsItem);
            }
            return item;
        }
        catch (final Throwable e) {
            e.printStackTrace();
            return null;
        }
    }
}
