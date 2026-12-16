// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_18_2_R2;

import java.util.List;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.NonNullList;
import net.minecraft.world.inventory.InventoryEnderChest;
import net.minecraft.world.inventory.Slot;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles;
import net.minecraft.server.level.EntityPlayer;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.InvocationTargetException;
import com.janboerman.invsee.utils.FuzzyReflection;
import java.io.File;
import net.minecraft.world.level.storage.WorldNBTStorage;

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
            final MethodHandles.Lookup lookup = MethodHandles.lookup();
            try {
                final MethodHandle methodHandle = lookup.findVirtual(nmsPlayer.getClass(), "nextContainerCounterInt", MethodType.methodType(Integer.TYPE));
                return methodHandle.invoke(nmsPlayer);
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
            return slot.a;
        }
        catch (final IllegalAccessError craftbukkitFieldIsActuallyPrivate) {
            try {
                return slot.g();
            }
            catch (final Throwable vanillaMethodNotFound) {
                try {
                    final MethodHandles.Lookup lookup = MethodHandles.lookup();
                    final MethodHandle methodHandle = lookup.findVirtual(slot.getClass(), "getSlotIndex", MethodType.methodType(Integer.TYPE));
                    return methodHandle.invoke(slot);
                }
                catch (final Throwable forgeMethodNotFound) {
                    final RuntimeException ex = new RuntimeException("No method known of getting the slot's inventory index");
                    ex.addSuppressed(craftbukkitFieldIsActuallyPrivate);
                    ex.addSuppressed(vanillaMethodNotFound);
                    ex.addSuppressed(forgeMethodNotFound);
                    throw ex;
                }
            }
        }
    }
    
    public static NonNullList<ItemStack> enderChestItems(final InventoryEnderChest enderChest) {
        try {
            return (NonNullList<ItemStack>)enderChest.c;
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
