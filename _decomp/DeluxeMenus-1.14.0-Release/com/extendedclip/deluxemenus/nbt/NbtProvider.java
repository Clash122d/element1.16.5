// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.nbt;

import com.extendedclip.deluxemenus.utils.VersionHelper;
import java.lang.reflect.InvocationTargetException;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

public final class NbtProvider
{
    private static boolean NBT_HOOKED;
    private static Method getStringMethod;
    private static Method setStringMethod;
    private static Method setBooleanMethod;
    private static Method setIntMethod;
    private static Method removeTagMethod;
    private static Method hasTagMethod;
    private static Method getTagMethod;
    private static Method setTagMethod;
    private static Method containsMethod;
    private static Method asNMSCopyMethod;
    private static Method asBukkitCopyMethod;
    private static Constructor<?> nbtCompoundConstructor;
    
    public static boolean isAvailable() {
        return NbtProvider.NBT_HOOKED;
    }
    
    public static ItemStack setString(final ItemStack itemStack, final String key, final String value) {
        if (itemStack == null) {
            return null;
        }
        if (itemStack.getType() == Material.AIR) {
            return itemStack;
        }
        final Object nmsItemStack = asNMSCopy(itemStack);
        final Object itemCompound = hasTag(nmsItemStack) ? getTag(nmsItemStack) : newNBTTagCompound();
        setString(itemCompound, key, value);
        setTag(nmsItemStack, itemCompound);
        return asBukkitCopy(nmsItemStack);
    }
    
    public static ItemStack setBoolean(final ItemStack itemStack, final String key, final boolean value) {
        if (itemStack == null) {
            return null;
        }
        if (itemStack.getType() == Material.AIR) {
            return itemStack;
        }
        final Object nmsItemStack = asNMSCopy(itemStack);
        final Object itemCompound = hasTag(nmsItemStack) ? getTag(nmsItemStack) : newNBTTagCompound();
        setBoolean(itemCompound, key, value);
        setTag(nmsItemStack, itemCompound);
        return asBukkitCopy(nmsItemStack);
    }
    
    public static String getString(final ItemStack itemStack, final String key) {
        if (itemStack == null) {
            return null;
        }
        if (itemStack.getType() == Material.AIR) {
            return null;
        }
        final Object nmsItemStack = asNMSCopy(itemStack);
        final Object itemCompound = hasTag(nmsItemStack) ? getTag(nmsItemStack) : newNBTTagCompound();
        return getString(itemCompound, key);
    }
    
    public static ItemStack setInt(final ItemStack itemStack, final String key, final int value) {
        if (itemStack == null) {
            return null;
        }
        if (itemStack.getType() == Material.AIR) {
            return null;
        }
        final Object nmsItemStack = asNMSCopy(itemStack);
        final Object itemCompound = hasTag(nmsItemStack) ? getTag(nmsItemStack) : newNBTTagCompound();
        setInt(itemCompound, key, value);
        setTag(nmsItemStack, itemCompound);
        return asBukkitCopy(nmsItemStack);
    }
    
    public static boolean hasKey(final ItemStack itemStack, final String key) {
        if (itemStack == null) {
            return false;
        }
        final Object nmsItemStack = asNMSCopy(itemStack);
        final Object itemCompound = hasTag(nmsItemStack) ? getTag(nmsItemStack) : newNBTTagCompound();
        try {
            return (boolean)NbtProvider.containsMethod.invoke(itemCompound, key);
        }
        catch (final IllegalAccessException | InvocationTargetException e) {
            return false;
        }
    }
    
    public static ItemStack removeKey(final ItemStack itemStack, final String key) {
        if (itemStack == null) {
            return null;
        }
        if (itemStack.getType() == Material.AIR) {
            return null;
        }
        final Object nmsItemStack = asNMSCopy(itemStack);
        if (!hasTag(nmsItemStack)) {
            return itemStack;
        }
        final Object itemCompound = hasTag(nmsItemStack) ? getTag(nmsItemStack) : newNBTTagCompound();
        removeTag(itemCompound, key);
        setTag(nmsItemStack, itemCompound);
        return asBukkitCopy(nmsItemStack);
    }
    
    private static void setString(final Object itemCompound, final String key, final String value) {
        try {
            NbtProvider.setStringMethod.invoke(itemCompound, key, value);
        }
        catch (final IllegalAccessException | InvocationTargetException ex) {}
    }
    
    private static void setBoolean(final Object itemCompound, final String key, final boolean value) {
        try {
            NbtProvider.setBooleanMethod.invoke(itemCompound, key, value);
        }
        catch (final IllegalAccessException | InvocationTargetException ex) {}
    }
    
    private static void setInt(final Object itemCompound, final String key, final int value) {
        try {
            NbtProvider.setIntMethod.invoke(itemCompound, key, value);
        }
        catch (final IllegalAccessException | InvocationTargetException ex) {}
    }
    
    private static String getString(final Object itemCompound, final String key) {
        try {
            return (String)NbtProvider.getStringMethod.invoke(itemCompound, key);
        }
        catch (final IllegalAccessException | InvocationTargetException e) {
            return null;
        }
    }
    
    private static boolean hasTag(final Object nmsItemStack) {
        try {
            return (boolean)NbtProvider.hasTagMethod.invoke(nmsItemStack, new Object[0]);
        }
        catch (final IllegalAccessException | InvocationTargetException e) {
            return false;
        }
    }
    
    public static Object getTag(final Object nmsItemStack) {
        try {
            return NbtProvider.getTagMethod.invoke(nmsItemStack, new Object[0]);
        }
        catch (final IllegalAccessException | InvocationTargetException e) {
            return null;
        }
    }
    
    private static void setTag(final Object nmsItemStack, final Object itemCompound) {
        try {
            NbtProvider.setTagMethod.invoke(nmsItemStack, itemCompound);
        }
        catch (final IllegalAccessException | InvocationTargetException ex) {}
    }
    
    private static void removeTag(final Object nmsItemStack, final Object itemCompound) {
        try {
            NbtProvider.removeTagMethod.invoke(nmsItemStack, itemCompound);
        }
        catch (final IllegalAccessException | InvocationTargetException ex) {}
    }
    
    private static Object newNBTTagCompound() {
        try {
            return NbtProvider.nbtCompoundConstructor.newInstance(new Object[0]);
        }
        catch (final IllegalAccessException | InstantiationException | InvocationTargetException e) {
            return null;
        }
    }
    
    public static Object asNMSCopy(final ItemStack itemStack) {
        try {
            return NbtProvider.asNMSCopyMethod.invoke(null, itemStack);
        }
        catch (final IllegalAccessException | InvocationTargetException e) {
            return null;
        }
    }
    
    public static ItemStack asBukkitCopy(final Object nmsItemStack) {
        try {
            return (ItemStack)NbtProvider.asBukkitCopyMethod.invoke(null, nmsItemStack);
        }
        catch (final IllegalAccessException | InvocationTargetException e) {
            return null;
        }
    }
    
    static {
        try {
            final Class<?> compoundClass = VersionHelper.getNMSClass("nbt", "NBTTagCompound");
            final Class<?> itemStackClass = VersionHelper.getNMSClass("world.item", "ItemStack");
            final Class<?> inventoryClass = VersionHelper.getCraftClass("inventory.CraftItemStack");
            NbtProvider.containsMethod = compoundClass.getMethod(VersionConstants.CONTAINS_METHOD_NAME, String.class);
            NbtProvider.getStringMethod = compoundClass.getMethod(VersionConstants.GET_STRING_METHOD_NAME, String.class);
            NbtProvider.setStringMethod = compoundClass.getMethod(VersionConstants.SET_STRING_METHOD_NAME, String.class, String.class);
            NbtProvider.setBooleanMethod = compoundClass.getMethod(VersionConstants.SET_BOOLEAN_METHOD_NAME, String.class, Boolean.TYPE);
            NbtProvider.setIntMethod = compoundClass.getMethod(VersionConstants.SET_INTEGER_METHOD_NAME, String.class, Integer.TYPE);
            NbtProvider.removeTagMethod = compoundClass.getMethod(VersionConstants.REMOVE_TAG_METHOD_NAME, String.class);
            NbtProvider.hasTagMethod = itemStackClass.getMethod(VersionConstants.HAS_TAG_METHOD_NAME, (Class<?>[])new Class[0]);
            NbtProvider.getTagMethod = itemStackClass.getMethod(VersionConstants.GET_TAG_METHOD_NAME, (Class<?>[])new Class[0]);
            NbtProvider.setTagMethod = itemStackClass.getMethod(VersionConstants.SET_TAG_METHOD_NAME, compoundClass);
            NbtProvider.nbtCompoundConstructor = compoundClass.getDeclaredConstructor((Class<?>[])new Class[0]);
            NbtProvider.asNMSCopyMethod = inventoryClass.getMethod("asNMSCopy", ItemStack.class);
            NbtProvider.asBukkitCopyMethod = inventoryClass.getMethod("asBukkitCopy", itemStackClass);
            NbtProvider.NBT_HOOKED = true;
        }
        catch (final NoSuchMethodException | ClassNotFoundException e) {
            NbtProvider.NBT_HOOKED = false;
        }
    }
    
    private static class VersionConstants
    {
        private static final String CONTAINS_METHOD_NAME;
        private static final String GET_STRING_METHOD_NAME;
        private static final String SET_STRING_METHOD_NAME;
        private static final String SET_BOOLEAN_METHOD_NAME;
        private static final String SET_INTEGER_METHOD_NAME;
        private static final String REMOVE_TAG_METHOD_NAME;
        private static final String HAS_TAG_METHOD_NAME;
        private static final String GET_TAG_METHOD_NAME;
        private static final String SET_TAG_METHOD_NAME;
        
        private static String getStringMethodName() {
            if (VersionHelper.HAS_OBFUSCATED_NAMES) {
                return "l";
            }
            return "getString";
        }
        
        private static String setStringMethodName() {
            if (VersionHelper.HAS_OBFUSCATED_NAMES) {
                return "a";
            }
            return "setString";
        }
        
        private static String setBooleanMethodName() {
            if (VersionHelper.HAS_OBFUSCATED_NAMES) {
                return "a";
            }
            return "setBoolean";
        }
        
        private static String setIntegerMethodName() {
            if (VersionHelper.HAS_OBFUSCATED_NAMES) {
                return "a";
            }
            return "setInt";
        }
        
        private static String hasTagMethodName() {
            if (VersionHelper.CURRENT_VERSION >= 1200) {
                return "u";
            }
            if (VersionHelper.CURRENT_VERSION >= 1190) {
                return "t";
            }
            if (VersionHelper.CURRENT_VERSION == 1182) {
                return "s";
            }
            if (VersionHelper.HAS_OBFUSCATED_NAMES) {
                return "r";
            }
            return "hasTag";
        }
        
        private static String getTagMethodName() {
            if (VersionHelper.CURRENT_VERSION >= 1200) {
                return "v";
            }
            if (VersionHelper.CURRENT_VERSION >= 1190) {
                return "u";
            }
            if (VersionHelper.CURRENT_VERSION == 1182) {
                return "t";
            }
            if (VersionHelper.HAS_OBFUSCATED_NAMES) {
                return "s";
            }
            return "getTag";
        }
        
        private static String containsMethodName() {
            if (VersionHelper.HAS_OBFUSCATED_NAMES) {
                return "e";
            }
            return "hasKey";
        }
        
        private static String setTagMethodName() {
            if (VersionHelper.HAS_OBFUSCATED_NAMES) {
                return "c";
            }
            return "setTag";
        }
        
        private static String removeTagMethodName() {
            if (VersionHelper.HAS_OBFUSCATED_NAMES) {
                return "r";
            }
            return "remove";
        }
        
        static {
            CONTAINS_METHOD_NAME = containsMethodName();
            GET_STRING_METHOD_NAME = getStringMethodName();
            SET_STRING_METHOD_NAME = setStringMethodName();
            SET_BOOLEAN_METHOD_NAME = setBooleanMethodName();
            SET_INTEGER_METHOD_NAME = setIntegerMethodName();
            REMOVE_TAG_METHOD_NAME = removeTagMethodName();
            HAS_TAG_METHOD_NAME = hasTagMethodName();
            GET_TAG_METHOD_NAME = getTagMethodName();
            SET_TAG_METHOD_NAME = setTagMethodName();
        }
    }
}
