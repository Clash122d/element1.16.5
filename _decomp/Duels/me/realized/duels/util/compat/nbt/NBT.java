// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.util.compat.nbt;

import me.realized.duels.util.reflect.ReflectionUtil;
import org.bukkit.inventory.ItemStack;
import java.lang.reflect.Method;

public final class NBT
{
    private static final Method AS_NMS_COPY;
    private static final Method AS_BUKKIT_COPY;
    private static final Class<?> TAG_COMPOUND;
    private static final Method GET_TAG;
    private static final Method SET_TAG;
    private static final Method SET_STRING;
    private static final Method REMOVE;
    private static final Method HAS_KEY;
    
    private NBT() {
    }
    
    public static ItemStack setItemString(final ItemStack item, final String key, final Object value) {
        try {
            final Object nmsItem = NBT.AS_NMS_COPY.invoke(null, item);
            Object tag = NBT.GET_TAG.invoke(nmsItem, new Object[0]);
            if (tag == null) {
                tag = NBT.TAG_COMPOUND.newInstance();
            }
            NBT.SET_STRING.invoke(tag, key, value.toString());
            NBT.SET_TAG.invoke(nmsItem, tag);
            return (ItemStack)NBT.AS_BUKKIT_COPY.invoke(null, nmsItem);
        }
        catch (final Exception ex) {
            ex.printStackTrace();
            return item;
        }
    }
    
    public static ItemStack removeItemTag(final ItemStack item, final String key) {
        try {
            final Object nmsItem = NBT.AS_NMS_COPY.invoke(null, item);
            final Object tag = NBT.GET_TAG.invoke(nmsItem, new Object[0]);
            if (tag == null) {
                return item;
            }
            NBT.REMOVE.invoke(tag, key);
            NBT.SET_TAG.invoke(nmsItem, tag);
            return (ItemStack)NBT.AS_BUKKIT_COPY.invoke(null, nmsItem);
        }
        catch (final Exception ex) {
            ex.printStackTrace();
            return item;
        }
    }
    
    public static boolean hasItemKey(final ItemStack item, final String key) {
        try {
            final Object nmsItem = NBT.AS_NMS_COPY.invoke(null, item);
            if (nmsItem == null) {
                return false;
            }
            final Object tag = NBT.GET_TAG.invoke(nmsItem, new Object[0]);
            return tag != null && (boolean)NBT.HAS_KEY.invoke(tag, key);
        }
        catch (final Exception ex) {
            ex.printStackTrace();
            return false;
        }
    }
    
    static {
        final Class<?> CB_ITEMSTACK = ReflectionUtil.getCBClass("inventory.CraftItemStack");
        final Class<?> NMS_ITEMSTACK = ReflectionUtil.getNMSClass("ItemStack");
        AS_NMS_COPY = ReflectionUtil.getMethod(CB_ITEMSTACK, "asNMSCopy", ItemStack.class);
        AS_BUKKIT_COPY = ReflectionUtil.getMethod(CB_ITEMSTACK, "asBukkitCopy", NMS_ITEMSTACK);
        TAG_COMPOUND = ReflectionUtil.getNMSClass("NBTTagCompound");
        GET_TAG = ReflectionUtil.getMethod(NMS_ITEMSTACK, "getTag", (Class<?>[])new Class[0]);
        SET_TAG = ReflectionUtil.getMethod(NMS_ITEMSTACK, "setTag", NBT.TAG_COMPOUND);
        SET_STRING = ReflectionUtil.getMethod(NBT.TAG_COMPOUND, "setString", String.class, String.class);
        REMOVE = ReflectionUtil.getMethod(NBT.TAG_COMPOUND, "remove", String.class);
        HAS_KEY = ReflectionUtil.getMethod(NBT.TAG_COMPOUND, "hasKey", String.class);
    }
}
