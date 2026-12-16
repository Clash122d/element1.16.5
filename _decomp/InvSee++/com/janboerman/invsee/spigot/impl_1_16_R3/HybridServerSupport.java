// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_16_R3;

import java.util.List;
import net.minecraft.server.v1_16_R3.ItemStack;
import net.minecraft.server.v1_16_R3.NonNullList;
import net.minecraft.server.v1_16_R3.InventoryEnderChest;
import net.minecraft.server.v1_16_R3.Slot;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles;
import net.minecraft.server.v1_16_R3.EntityPlayer;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.InvocationTargetException;
import com.janboerman.invsee.utils.FuzzyReflection;
import java.io.File;
import net.minecraft.server.v1_16_R3.WorldNBTStorage;

public class HybridServerSupport
{
    private HybridServerSupport() {
    }
    
    public static File getPlayerDir(final WorldNBTStorage worldNBTStorage) {
        try {
            return worldNBTStorage.getPlayerDir();
        }
        catch (final NoSuchMethodError craftbukkitMethodNotFound) {
            try {
                final Method method = worldNBTStorage.getClass().getMethod("getPlayerDataFolder", (Class<?>[])new Class[0]);
                return (File)method.invoke(worldNBTStorage, new Object[0]);
            }
            catch (final NoSuchMethodException | InvocationTargetException | IllegalAccessException forgeMethodNotFound) {
                final Field[] fieldOfType;
                final Field[] fields = fieldOfType = FuzzyReflection.getFieldOfType(WorldNBTStorage.class, File.class);
                final int length = fieldOfType.length;
                final int n = 0;
                if (n < length) {
                    final Field field = fieldOfType[n];
                    try {
                        return (File)field.get(worldNBTStorage);
                    }
                    catch (final IllegalAccessException e) {
                        throw new RuntimeException("Could not access player data folder field from PlayerDataStorage", e);
                    }
                }
                final RuntimeException ex = new RuntimeException("No method known of getting the player directory");
                ex.addSuppressed(craftbukkitMethodNotFound);
                ex.addSuppressed(forgeMethodNotFound);
                throw ex;
            }
        }
    }
    
    public static int nextContainerCounter(final EntityPlayer nmsPlayer) {
        try {
            return nmsPlayer.nextContainerCounter();
        }
        catch (final NoSuchMethodError craftbukkitMethodNotFound) {
            MethodHandles.Lookup lookup = MethodHandles.lookup();
            try {
                final MethodHandle nextContainerCounter = lookup.findVirtual(EntityPlayer.class, "func_71117_bO", MethodType.methodType(Void.TYPE));
                nextContainerCounter.invoke(nmsPlayer);
                lookup = MethodHandles.privateLookupIn(EntityPlayer.class, lookup);
                final MethodHandle containerCounter = lookup.findGetter(EntityPlayer.class, "field_71139_cq", Integer.TYPE);
                return containerCounter.invoke(nmsPlayer);
            }
            catch (final Throwable magmaMethodNotFound) {
                final RuntimeException ex = new RuntimeException("No method known of incrementing the player's container counter");
                ex.addSuppressed(craftbukkitMethodNotFound);
                ex.addSuppressed(magmaMethodNotFound);
                throw ex;
            }
        }
    }
    
    public static int slot(final Slot slot) {
        try {
            return slot.index;
        }
        catch (final NoSuchFieldError | IllegalAccessError craftbukkitFieldIsActuallyPrivate) {
            try {
                final MethodHandles.Lookup lookup = MethodHandles.lookup();
                final MethodHandle methodHandle = lookup.findVirtual(slot.getClass(), "getSlotIndex", MethodType.methodType(Integer.TYPE));
                return methodHandle.invoke(slot);
            }
            catch (final Throwable forgeMethodNotFound) {
                final RuntimeException ex = new RuntimeException("No method known of getting the slot's inventory index");
                ex.addSuppressed(craftbukkitFieldIsActuallyPrivate);
                ex.addSuppressed(forgeMethodNotFound);
                throw ex;
            }
        }
    }
    
    public static NonNullList<ItemStack> enderChestItems(final InventoryEnderChest enderChest) {
        try {
            return (NonNullList<ItemStack>)enderChest.items;
        }
        catch (final NoSuchFieldError | IllegalAccessError craftbukkitFieldIsActuallyPrivate) {
            try {
                final MethodHandles.Lookup lookup = MethodHandles.lookup();
                final MethodHandle methodHandle = lookup.findVirtual(enderChest.getClass(), "getContents", MethodType.methodType(List.class));
                return (NonNullList<ItemStack>)methodHandle.invoke(enderChest);
            }
            catch (final Throwable forgeMethodNotFound) {
                final RuntimeException ex = new RuntimeException("No method known of getting the enderchest items");
                ex.addSuppressed(craftbukkitFieldIsActuallyPrivate);
                ex.addSuppressed(forgeMethodNotFound);
                throw ex;
            }
        }
    }
}
