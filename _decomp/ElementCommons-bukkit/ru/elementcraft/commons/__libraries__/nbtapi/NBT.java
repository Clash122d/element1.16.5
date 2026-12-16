// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.nbtapi;

import ru.elementcraft.commons.__libraries__.nbtapi.wrapper.ProxyBuilder;
import ru.elementcraft.commons.__libraries__.nbtapi.wrapper.NBTProxy;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.NBTFileHandle;
import java.io.File;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.javax.annotation.Nullable;
import com.mojang.authlib.GameProfile;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadWriteNBT;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadWriteItemNBT;
import org.bukkit.block.BlockState;
import org.bukkit.entity.Entity;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadableNBTList;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadableItemNBT;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadableNBT;
import org.bukkit.inventory.ItemStack;
import java.util.logging.Level;
import ru.elementcraft.commons.__libraries__.nbtapi.utils.nmsmappings.ReflectionMethod;
import ru.elementcraft.commons.__libraries__.nbtapi.utils.nmsmappings.ClassWrapper;
import ru.elementcraft.commons.__libraries__.nbtapi.utils.MinecraftVersion;

public class NBT
{
    private NBT() {
    }
    
    public static boolean preloadApi() {
        try {
            if (MinecraftVersion.getVersion() == MinecraftVersion.UNKNOWN) {
                NbtApiException.confirmedBroken = true;
                return false;
            }
            for (final ClassWrapper c : ClassWrapper.values()) {
                if (c.isEnabled() && c.getClazz() == null) {
                    NbtApiException.confirmedBroken = true;
                    return false;
                }
            }
            for (final ReflectionMethod method : ReflectionMethod.values()) {
                if (method.isCompatible() && !method.isLoaded()) {
                    NbtApiException.confirmedBroken = true;
                    return false;
                }
            }
            return true;
        }
        catch (final Exception ex) {
            NbtApiException.confirmedBroken = true;
            MinecraftVersion.getLogger().log(Level.WARNING, "[NBTAPI] Error during the selfcheck!", ex);
            return false;
        }
    }
    
    public static ReadableNBT readNbt(final ItemStack item) {
        return new NBTItem(item.clone(), false, true, false);
    }
    
    public static <T> T get(final ItemStack item, final Function<ReadableItemNBT, T> getter) {
        final NBTItem nbt = new NBTItem(item, false, true, false);
        final T ret = getter.apply(nbt);
        if (ret instanceof ReadableNBT || ret instanceof ReadableNBTList) {
            throw new NbtApiException("Tried returning part of the NBT to outside of the NBT scope!");
        }
        nbt.setClosed();
        return ret;
    }
    
    public static void get(final ItemStack item, final Consumer<ReadableItemNBT> getter) {
        final NBTItem nbt = new NBTItem(item, false, true, false);
        getter.accept(nbt);
        nbt.setClosed();
    }
    
    public static <T> T get(final Entity entity, final Function<ReadableNBT, T> getter) {
        final NBTEntity nbt = new NBTEntity(entity, true);
        final T ret = getter.apply(nbt);
        if (ret instanceof ReadableNBT || ret instanceof ReadableNBTList) {
            throw new NbtApiException("Tried returning part of the NBT to outside of the NBT scope!");
        }
        nbt.setClosed();
        return ret;
    }
    
    public static void get(final Entity entity, final Consumer<ReadableNBT> getter) {
        final NBTEntity nbt = new NBTEntity(entity, true);
        getter.accept(nbt);
        nbt.setClosed();
    }
    
    public static <T> T get(final BlockState blockState, final Function<ReadableNBT, T> getter) {
        final NBTTileEntity nbt = new NBTTileEntity(blockState, true);
        final T ret = getter.apply(nbt);
        if (ret instanceof ReadableNBT || ret instanceof ReadableNBTList) {
            throw new NbtApiException("Tried returning part of the NBT to outside of the NBT scope!");
        }
        nbt.setClosed();
        return ret;
    }
    
    public static void get(final BlockState blockState, final Consumer<ReadableNBT> getter) {
        final NBTTileEntity nbt = new NBTTileEntity(blockState, true);
        getter.accept(nbt);
        nbt.setClosed();
    }
    
    public static <T> T getPersistentData(final Entity entity, final Function<ReadableNBT, T> getter) {
        final T ret = getter.apply(new NBTEntity(entity).getPersistentDataContainer());
        if (ret instanceof ReadableNBT || ret instanceof ReadableNBTList) {
            throw new NbtApiException("Tried returning part of the NBT to outside of the NBT scope!");
        }
        return ret;
    }
    
    public static <T> T getPersistentData(final BlockState blockState, final Function<ReadableNBT, T> getter) {
        final T ret = getter.apply(new NBTTileEntity(blockState).getPersistentDataContainer());
        if (ret instanceof ReadableNBT || ret instanceof ReadableNBTList) {
            throw new NbtApiException("Tried returning part of the NBT to outside of the NBT scope!");
        }
        return ret;
    }
    
    public static <T> T modify(final ItemStack item, final Function<ReadWriteItemNBT, T> function) {
        final NBTItem nbti = new NBTItem(item, false, false, true);
        final T val = function.apply(nbti);
        nbti.finalizeChanges();
        if (val instanceof ReadableNBT || val instanceof ReadableNBTList) {
            throw new NbtApiException("Tried returning part of the NBT to outside of the NBT scope!");
        }
        nbti.setClosed();
        return val;
    }
    
    public static void modify(final ItemStack item, final Consumer<ReadWriteItemNBT> consumer) {
        final NBTItem nbti = new NBTItem(item, false, false, true);
        consumer.accept(nbti);
        nbti.finalizeChanges();
        nbti.setClosed();
    }
    
    public static <T> T modify(final Entity entity, final Function<ReadWriteNBT, T> function) {
        final NBTEntity nbtEnt = new NBTEntity(entity);
        final NBTContainer cont = new NBTContainer(nbtEnt.getCompound());
        final T ret = function.apply(cont);
        nbtEnt.setCompound(cont.getCompound());
        if (ret instanceof ReadableNBT || ret instanceof ReadableNBTList) {
            throw new NbtApiException("Tried returning part of the NBT to outside of the NBT scope!");
        }
        nbtEnt.setClosed();
        return ret;
    }
    
    public static void modifyComponents(final ItemStack item, final Consumer<ReadWriteNBT> consumer) {
        if (!MinecraftVersion.isAtLeastVersion(MinecraftVersion.MC1_20_R4)) {
            throw new NbtApiException("This method only works for 1.20.5+!");
        }
        final ReadWriteNBT nbti = itemStackToNBT(item);
        consumer.accept(nbti.getOrCreateCompound("components"));
        final ItemStack tmp = itemStackFromNBT(nbti);
        item.setItemMeta(tmp.getItemMeta());
    }
    
    public static <T> T modifyComponents(final ItemStack item, final Function<ReadWriteNBT, T> function) {
        if (!MinecraftVersion.isAtLeastVersion(MinecraftVersion.MC1_20_R4)) {
            throw new NbtApiException("This method only works for 1.20.5+!");
        }
        final ReadWriteNBT nbti = itemStackToNBT(item);
        final T ret = function.apply(nbti.getOrCreateCompound("components"));
        final ItemStack tmp = itemStackFromNBT(nbti);
        item.setItemMeta(tmp.getItemMeta());
        return ret;
    }
    
    public static void getComponents(final ItemStack item, final Consumer<ReadableNBT> consumer) {
        if (!MinecraftVersion.isAtLeastVersion(MinecraftVersion.MC1_20_R4)) {
            throw new NbtApiException("This method only works for 1.20.5+!");
        }
        final ReadWriteNBT nbti = itemStackToNBT(item);
        consumer.accept(nbti.getOrCreateCompound("components"));
    }
    
    public static <T> T getComponents(final ItemStack item, final Function<ReadableNBT, T> function) {
        if (!MinecraftVersion.isAtLeastVersion(MinecraftVersion.MC1_20_R4)) {
            throw new NbtApiException("This method only works for 1.20.5+!");
        }
        final ReadWriteNBT nbti = itemStackToNBT(item);
        return function.apply(nbti.getOrCreateCompound("components"));
    }
    
    public static void modify(final Entity entity, final Consumer<ReadWriteNBT> consumer) {
        final NBTEntity nbtEnt = new NBTEntity(entity);
        final NBTContainer cont = new NBTContainer(nbtEnt.getCompound());
        consumer.accept(cont);
        nbtEnt.setCompound(cont.getCompound());
        nbtEnt.setClosed();
    }
    
    public static <T> T modifyPersistentData(final Entity entity, final Function<ReadWriteNBT, T> function) {
        final T ret = function.apply(new NBTEntity(entity).getPersistentDataContainer());
        if (ret instanceof ReadableNBT || ret instanceof ReadableNBTList) {
            throw new NbtApiException("Tried returning part of the NBT to outside of the NBT scope!");
        }
        return ret;
    }
    
    public static void modifyPersistentData(final Entity entity, final Consumer<ReadWriteNBT> consumer) {
        consumer.accept(new NBTEntity(entity).getPersistentDataContainer());
    }
    
    public static <T> T modify(final BlockState blockState, final Function<ReadWriteNBT, T> function) {
        final NBTTileEntity blockEnt = new NBTTileEntity(blockState);
        final NBTContainer cont = new NBTContainer(blockEnt.getCompound());
        final T ret = function.apply(cont);
        blockEnt.setCompound(cont.getCompound());
        if (ret instanceof ReadableNBT || ret instanceof ReadableNBTList) {
            throw new NbtApiException("Tried returning part of the NBT to outside of the NBT scope!");
        }
        blockEnt.setClosed();
        return ret;
    }
    
    public static void modify(final BlockState blockState, final Consumer<ReadWriteNBT> consumer) {
        final NBTTileEntity blockEnt = new NBTTileEntity(blockState);
        final NBTContainer cont = new NBTContainer(blockEnt.getCompound());
        consumer.accept(cont);
        blockEnt.setCompound(cont.getCompound());
        blockEnt.setClosed();
    }
    
    public static <T> T modifyPersistentData(final BlockState blockState, final Function<ReadWriteNBT, T> function) {
        final T ret = function.apply(new NBTTileEntity(blockState).getPersistentDataContainer());
        if (ret instanceof ReadableNBT || ret instanceof ReadableNBTList) {
            throw new NbtApiException("Tried returning part of the NBT to outside of the NBT scope!");
        }
        return ret;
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
    
    @Nullable
    public static ItemStack itemStackFromNBT(final ReadableNBT compound) {
        return NBTItem.convertNBTtoItem((NBTCompound)compound);
    }
    
    public static ReadWriteNBT itemStackArrayToNBT(final ItemStack[] itemStacks) {
        return NBTItem.convertItemArraytoNBT(itemStacks);
    }
    
    @Nullable
    public static ItemStack[] itemStackArrayFromNBT(final ReadableNBT compound) {
        return NBTItem.convertNBTtoItemArray((NBTCompound)compound);
    }
    
    public static ReadWriteNBT createNBTObject() {
        return new NBTContainer();
    }
    
    public static ReadWriteNBT parseNBT(final String nbtString) {
        return new NBTContainer(nbtString);
    }
    
    public static ReadWriteNBT readNBT(final InputStream stream) {
        return new NBTContainer(stream);
    }
    
    public static ReadWriteNBT wrapNMSTag(final Object nmsNbtTag) {
        return new NBTContainer(nmsNbtTag);
    }
    
    public static NBTFileHandle getFileHandle(final File file) throws IOException {
        return new NBTFile(file);
    }
    
    public static ReadWriteNBT readFile(final File file) throws IOException {
        return NBTFile.readFrom(file);
    }
    
    public static void writeFile(final File file, final ReadWriteNBT nbt) throws IOException {
        NBTFile.saveTo(file, (NBTCompound)nbt);
    }
    
    public static <T extends NBTProxy> T readNbt(final ItemStack item, final Class<T> wrapper) {
        return new ProxyBuilder<T>(new NBTItem(item, false, true, false), wrapper).readOnly().build();
    }
    
    public static <T extends NBTProxy> T readNbt(final Entity entity, final Class<T> wrapper) {
        return new ProxyBuilder<T>(new NBTEntity(entity, true), wrapper).readOnly().build();
    }
    
    public static <T extends NBTProxy> T readNbt(final BlockState blockState, final Class<T> wrapper) {
        return new ProxyBuilder<T>(new NBTTileEntity(blockState, true), wrapper).readOnly().build();
    }
    
    public static <T, X extends NBTProxy> T modify(final ItemStack item, final Class<X> wrapper, final Function<X, T> function) {
        final NBTItem nbti = new NBTItem(item, false, false, true);
        final T val = function.apply(new ProxyBuilder<X>(nbti, wrapper).build());
        nbti.finalizeChanges();
        if (val instanceof ReadableNBT || val instanceof ReadableNBTList) {
            throw new NbtApiException("Tried returning part of the NBT to outside of the NBT scope!");
        }
        nbti.setClosed();
        return val;
    }
    
    public static <X extends NBTProxy> void modify(final ItemStack item, final Class<X> wrapper, final Consumer<X> consumer) {
        final NBTItem nbti = new NBTItem(item, false, false, true);
        consumer.accept(new ProxyBuilder<X>(nbti, wrapper).build());
        nbti.finalizeChanges();
        nbti.setClosed();
    }
    
    public static <X extends NBTProxy> void modify(final Entity entity, final Class<X> wrapper, final Consumer<X> consumer) {
        final NBTEntity nbtEnt = new NBTEntity(entity);
        final NBTContainer cont = new NBTContainer(nbtEnt.getCompound());
        consumer.accept(new ProxyBuilder<X>(cont, wrapper).build());
        nbtEnt.setCompound(cont.getCompound());
        cont.setClosed();
    }
    
    public static <T, X extends NBTProxy> T modify(final Entity entity, final Class<X> wrapper, final Function<X, T> function) {
        final NBTEntity nbtEnt = new NBTEntity(entity);
        final NBTContainer cont = new NBTContainer(nbtEnt.getCompound());
        final T val = function.apply(new ProxyBuilder<X>(cont, wrapper).build());
        nbtEnt.setCompound(cont.getCompound());
        cont.setClosed();
        return val;
    }
    
    public static <X extends NBTProxy> void modify(final BlockState blockState, final Class<X> wrapper, final Consumer<X> consumer) {
        final NBTTileEntity blockEnt = new NBTTileEntity(blockState);
        final NBTContainer cont = new NBTContainer(blockEnt.getCompound());
        consumer.accept(new ProxyBuilder<X>(cont, wrapper).build());
        blockEnt.setCompound(cont);
        cont.setClosed();
    }
    
    public static <T, X extends NBTProxy> T modify(final BlockState blockState, final Class<X> wrapper, final Function<X, T> function) {
        final NBTTileEntity blockEnt = new NBTTileEntity(blockState);
        final NBTContainer cont = new NBTContainer(blockEnt.getCompound());
        final T val = function.apply(new ProxyBuilder<X>(cont, wrapper).build());
        blockEnt.setCompound(cont);
        cont.setClosed();
        return val;
    }
}
