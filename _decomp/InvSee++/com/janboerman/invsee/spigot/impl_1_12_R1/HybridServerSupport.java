// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_12_R1;

import net.minecraft.server.v1_12_R1.ItemStack;
import net.minecraft.server.v1_12_R1.NonNullList;
import net.minecraft.server.v1_12_R1.InventoryEnderChest;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles;
import net.minecraft.server.v1_12_R1.Slot;
import net.minecraft.server.v1_12_R1.EntityPlayer;
import java.io.File;
import net.minecraft.server.v1_12_R1.WorldNBTStorage;

public class HybridServerSupport
{
    private HybridServerSupport() {
    }
    
    public static File getPlayerDir(final WorldNBTStorage worldNBTStorage) {
        try {
            return worldNBTStorage.getPlayerDir();
        }
        catch (final NoSuchMethodError craftbukkitMethodNotFound) {
            final RuntimeException ex = new RuntimeException("No method known of getting the player directory");
            ex.addSuppressed(craftbukkitMethodNotFound);
            throw ex;
        }
    }
    
    public static int nextContainerCounter(final EntityPlayer nmsPlayer) {
        try {
            return nmsPlayer.nextContainerCounter();
        }
        catch (final NoSuchMethodError craftbukkitMethodNotFound) {
            final RuntimeException ex = new RuntimeException("No method known of incrementing the player's container counter");
            ex.addSuppressed(craftbukkitMethodNotFound);
            throw ex;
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
                return (NonNullList<ItemStack>)enderChest.getContents();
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
