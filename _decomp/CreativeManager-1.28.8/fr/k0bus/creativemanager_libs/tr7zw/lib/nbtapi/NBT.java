// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi;

import com.mojang.authlib.GameProfile;
import fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.iface.ReadWriteNBT;
import java.util.function.Consumer;
import fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.iface.ReadWriteItemNBT;
import org.bukkit.block.BlockState;
import org.bukkit.entity.Entity;
import fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.iface.ReadableNBT;
import java.util.function.Function;
import org.bukkit.inventory.ItemStack;

public class NBT
{
    private NBT() {
    }
    
    public static <T> T get(final ItemStack item, final Function<ReadableNBT, T> getter) {
        return getter.apply(new NBTItem(item));
    }
    
    public static <T> T get(final Entity entity, final Function<ReadableNBT, T> getter) {
        return getter.apply(new NBTEntity(entity));
    }
    
    public static <T> T get(final BlockState blockState, final Function<ReadableNBT, T> getter) {
        return getter.apply(new NBTTileEntity(blockState));
    }
    
    public static <T> T getPersistentData(final Entity entity, final Function<ReadableNBT, T> getter) {
        return getter.apply(new NBTEntity(entity).getPersistentDataContainer());
    }
    
    public static <T> T getPersistentData(final BlockState blockState, final Function<ReadableNBT, T> getter) {
        return getter.apply(new NBTTileEntity(blockState).getPersistentDataContainer());
    }
    
    public static <T> T modify(final ItemStack item, final Function<ReadWriteItemNBT, T> function) {
        final NBTItem nbti = new NBTItem(item, true);
        final T val = function.apply(nbti);
        nbti.applyNBT(item);
        return val;
    }
    
    public static void modify(final ItemStack item, final Consumer<ReadWriteItemNBT> consumer) {
        final NBTItem nbti = new NBTItem(item, true);
        consumer.accept(nbti);
        nbti.applyNBT(item);
    }
    
    public static <T> T modify(final Entity entity, final Function<ReadWriteNBT, T> function) {
        return function.apply(new NBTEntity(entity));
    }
    
    public static void modify(final Entity entity, final Consumer<ReadWriteNBT> consumer) {
        consumer.accept(new NBTEntity(entity));
    }
    
    public static <T> T modifyPersistentData(final Entity entity, final Function<ReadWriteNBT, T> function) {
        return function.apply(new NBTEntity(entity).getPersistentDataContainer());
    }
    
    public static void modifyPersistentData(final Entity entity, final Consumer<ReadWriteNBT> consumer) {
        consumer.accept(new NBTEntity(entity).getPersistentDataContainer());
    }
    
    public static <T> T modify(final BlockState blockState, final Function<ReadWriteNBT, T> function) {
        return function.apply(new NBTTileEntity(blockState));
    }
    
    public static void modify(final BlockState blockState, final Consumer<ReadWriteNBT> consumer) {
        consumer.accept(new NBTTileEntity(blockState));
    }
    
    public static <T> T modifyPersistentData(final BlockState blockState, final Function<ReadWriteNBT, T> function) {
        return function.apply(new NBTTileEntity(blockState).getPersistentDataContainer());
    }
    
    public static void modifyPersistentData(final BlockState blockState, final Consumer<ReadWriteNBT> consumer) {
        consumer.accept(new NBTTileEntity(blockState).getPersistentDataContainer());
    }
    
    public static ReadWriteNBT gameProfileToNBT(final GameProfile profile) {
        return NBTGameProfile.toNBT(profile);
    }
    
    public static GameProfile gameProfileFromNBT(final ReadableNBT compound) {
        return NBTGameProfile.fromNBT((NBTCompound)compound);
    }
    
    public static ReadWriteNBT itemStackToNBT(final ItemStack itemStack) {
        return NBTItem.convertItemtoNBT(itemStack);
    }
    
    public static ItemStack itemStackFromNBT(final ReadableNBT compound) {
        return NBTItem.convertNBTtoItem((NBTCompound)compound);
    }
    
    public static ReadWriteNBT itemStackArrayToNBT(final ItemStack[] itemStacks) {
        return NBTItem.convertItemArraytoNBT(itemStacks);
    }
    
    public static ItemStack[] itemStackArrayFromNBT(final ReadableNBT compound) {
        return NBTItem.convertNBTtoItemArray((NBTCompound)compound);
    }
    
    public static ReadWriteNBT createNBTObject() {
        return new NBTContainer();
    }
    
    public static ReadWriteNBT parseNBT(final String nbtString) {
        return new NBTContainer(nbtString);
    }
}
