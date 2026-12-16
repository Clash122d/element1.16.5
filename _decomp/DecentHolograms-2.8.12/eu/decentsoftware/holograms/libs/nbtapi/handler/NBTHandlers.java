// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.libs.nbtapi.handler;

import eu.decentsoftware.holograms.libs.nbtapi.NBT;
import eu.decentsoftware.holograms.libs.nbtapi.iface.ReadWriteNBT;
import eu.decentsoftware.holograms.libs.nbtapi.iface.ReadableNBT;
import org.bukkit.inventory.ItemStack;
import eu.decentsoftware.holograms.libs.nbtapi.iface.NBTHandler;

public class NBTHandlers
{
    public static final NBTHandler<ItemStack> ITEM_STACK;
    public static final NBTHandler<ReadableNBT> STORE_READABLE_TAG;
    public static final NBTHandler<ReadWriteNBT> STORE_READWRITE_TAG;
    
    static {
        ITEM_STACK = new NBTHandler<ItemStack>() {
            @Override
            public boolean fuzzyMatch(final Object obj) {
                return obj instanceof ItemStack;
            }
            
            @Override
            public void set(final ReadWriteNBT nbt, final String key, final ItemStack value) {
                nbt.removeKey(key);
                final ReadWriteNBT tag = nbt.getOrCreateCompound(key);
                tag.mergeCompound(NBT.itemStackToNBT(value));
            }
            
            @Override
            public ItemStack get(final ReadableNBT nbt, final String key) {
                final ReadableNBT tag = nbt.getCompound(key);
                if (tag != null) {
                    return NBT.itemStackFromNBT(tag);
                }
                return null;
            }
        };
        STORE_READABLE_TAG = new NBTHandler<ReadableNBT>() {
            @Override
            public boolean fuzzyMatch(final Object obj) {
                return obj instanceof ReadableNBT;
            }
            
            @Override
            public void set(final ReadWriteNBT nbt, final String key, final ReadableNBT value) {
                nbt.removeKey(key);
                nbt.getOrCreateCompound(key).mergeCompound(value);
            }
            
            @Override
            public ReadableNBT get(final ReadableNBT nbt, final String key) {
                final ReadableNBT tag = nbt.getCompound(key);
                if (tag != null) {
                    final ReadWriteNBT value = NBT.createNBTObject();
                    value.mergeCompound(tag);
                    return value;
                }
                return null;
            }
        };
        STORE_READWRITE_TAG = new NBTHandler<ReadWriteNBT>() {
            @Override
            public boolean fuzzyMatch(final Object obj) {
                return obj instanceof ReadWriteNBT;
            }
            
            @Override
            public void set(final ReadWriteNBT nbt, final String key, final ReadWriteNBT value) {
                nbt.removeKey(key);
                nbt.getOrCreateCompound(key).mergeCompound(value);
            }
            
            @Override
            public ReadWriteNBT get(final ReadableNBT nbt, final String key) {
                final ReadableNBT tag = nbt.getCompound(key);
                if (tag != null) {
                    final ReadWriteNBT value = NBT.createNBTObject();
                    value.mergeCompound(tag);
                    return value;
                }
                return null;
            }
        };
    }
}
