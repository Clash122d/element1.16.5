// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.dev.lone.fastnbt.nms.nbt;

import org.apache.commons.lang.reflect.FieldUtils;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.server.v1_16_R3.MojangsonParser;
import java.util.Set;
import java.util.List;
import java.util.UUID;
import dev.lone.fastnbt_benchmark.libs.org.jetbrains.annotations.Nullable;
import org.bukkit.inventory.ItemStack;
import java.lang.reflect.Field;
import lonelibs.dev.lone.fastnbt.nms.Version;
import lonelibs.dev.lone.fastnbt.nms.Implementation;
import org.bukkit.craftbukkit.v1_16_R3.inventory.CraftItemStack;
import net.minecraft.server.v1_16_R3.NBTTagCompound;
import net.minecraft.server.v1_16_R3.NBTTagList;

@Implementation.CyclicDependency(type = ICraftItemStack.class, version = Version.v1_16_R3)
public class CraftItemStack_v1_16_R3 implements ICraftItemStack<NBTTagList, NBTTagCompound, CraftItemStack>
{
    public static Field FIELD_HANDLE;
    
    @Override
    public NBTTagCompound newInstance() {
        return new NBTTagCompound();
    }
    
    @Override
    public CraftItemStack convertToCraft(final ItemStack itemStack) {
        if (itemStack instanceof CraftItemStack) {
            return (CraftItemStack)itemStack;
        }
        return CraftItemStack.asCraftCopy(itemStack);
    }
    
    @Override
    public boolean hasNBT(final ItemStack itemStack) {
        if (!NBT.isInstanceOfCraftItemStack(itemStack)) {
            return itemStack != null && itemStack.hasItemMeta();
        }
        final net.minecraft.server.v1_16_R3.ItemStack handle = this.getHandle(this.castToCraftItemStack(itemStack));
        return handle != null && handle.hasTag();
    }
    
    @Override
    public void merge(final ItemStack itemStack, final ItemStack otherItem) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        final CraftItemStack other = this.castToCraftItemStack(otherItem);
        this.merge(this.getHandle(craftItemStack).getOrCreateTag(), this.getHandle(other).getOrCreateTag());
    }
    
    @Nullable
    private net.minecraft.server.v1_16_R3.ItemStack getHandle(final CraftItemStack craftItemStack) {
        try {
            return (net.minecraft.server.v1_16_R3.ItemStack)CraftItemStack_v1_16_R3.FIELD_HANDLE.get(craftItemStack);
        }
        catch (final IllegalAccessException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    private CraftItemStack castToCraftItemStack(final ItemStack itemStack) {
        return (CraftItemStack)itemStack;
    }
    
    @Override
    public void setByte(final ItemStack itemStack, final String key, final byte param) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        NBT.compound.setByte(this.getHandle(craftItemStack).getOrCreateTag(), key, param);
    }
    
    @Override
    public void setShort(final ItemStack itemStack, final String key, final short param) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        NBT.compound.setShort(this.getHandle(craftItemStack).getOrCreateTag(), key, param);
    }
    
    @Override
    public void setInt(final ItemStack itemStack, final String key, final int param) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        NBT.compound.setInt(this.getHandle(craftItemStack).getOrCreateTag(), key, param);
    }
    
    @Override
    public void setLong(final ItemStack itemStack, final String key, final long param) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        NBT.compound.setLong(this.getHandle(craftItemStack).getOrCreateTag(), key, param);
    }
    
    @Override
    public void setUUID(final ItemStack itemStack, final String key, final UUID param) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        NBT.compound.setUUID(this.getHandle(craftItemStack).getOrCreateTag(), key, param);
    }
    
    @Override
    public void setFloat(final ItemStack itemStack, final String key, final float param) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        NBT.compound.setFloat(this.getHandle(craftItemStack).getOrCreateTag(), key, param);
    }
    
    @Override
    public void setDouble(final ItemStack itemStack, final String key, final double param) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        NBT.compound.setDouble(this.getHandle(craftItemStack).getOrCreateTag(), key, param);
    }
    
    @Override
    public void setString(final ItemStack itemStack, final String key, final String param) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        NBT.compound.setString(this.getHandle(craftItemStack).getOrCreateTag(), key, param);
    }
    
    @Override
    public void setByteArray(final ItemStack itemStack, final String key, final byte[] param) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        NBT.compound.setByteArray(this.getHandle(craftItemStack).getOrCreateTag(), key, param);
    }
    
    @Override
    public void setIntArray(final ItemStack itemStack, final String key, final int[] param) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        NBT.compound.setIntArray(this.getHandle(craftItemStack).getOrCreateTag(), key, param);
    }
    
    @Override
    public void setIntegerList(final ItemStack itemStack, final String key, final List<Integer> param) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        NBT.compound.setIntegerList(this.getHandle(craftItemStack).getOrCreateTag(), key, param);
    }
    
    @Override
    public void setLongArray(final ItemStack itemStack, final String key, final long[] param) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        NBT.compound.setLongArray(this.getHandle(craftItemStack).getOrCreateTag(), key, param);
    }
    
    @Override
    public void setLongList(final ItemStack itemStack, final String key, final List<Long> param) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        NBT.compound.setLongList(this.getHandle(craftItemStack).getOrCreateTag(), key, param);
    }
    
    @Override
    public void setBoolean(final ItemStack itemStack, final String key, final boolean param) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        NBT.compound.setBoolean(this.getHandle(craftItemStack).getOrCreateTag(), key, param);
    }
    
    @Override
    public boolean hasKey(final ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return this.getHandle(craftItemStack).hasTag() && NBT.compound.hasKey(this.getHandle(craftItemStack).getTag(), key);
    }
    
    @Override
    public boolean hasUUID(final ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return this.getHandle(craftItemStack).hasTag() && NBT.compound.hasUUID(this.getHandle(craftItemStack).getTag(), key);
    }
    
    @Nullable
    @Override
    public UUID getUUID(final ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return NBT.compound.getUUID(this.getHandle(craftItemStack).getOrCreateTag(), key);
    }
    
    @Override
    public byte getByte(final ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return NBT.compound.getByte(this.getHandle(craftItemStack).getOrCreateTag(), key);
    }
    
    @Override
    public short getShort(final ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return NBT.compound.getShort(this.getHandle(craftItemStack).getOrCreateTag(), key);
    }
    
    @Override
    public int getInt(final ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return NBT.compound.getInt(this.getHandle(craftItemStack).getOrCreateTag(), key);
    }
    
    @Override
    public long getLong(final ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return NBT.compound.getLong(this.getHandle(craftItemStack).getOrCreateTag(), key);
    }
    
    @Override
    public float getFloat(final ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return NBT.compound.getFloat(this.getHandle(craftItemStack).getOrCreateTag(), key);
    }
    
    @Override
    public double getDouble(final ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return NBT.compound.getDouble(this.getHandle(craftItemStack).getOrCreateTag(), key);
    }
    
    @Override
    public String getString(final ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return NBT.compound.getString(this.getHandle(craftItemStack).getOrCreateTag(), key);
    }
    
    @Override
    public byte[] getByteArray(final ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return NBT.compound.getByteArray(this.getHandle(craftItemStack).getOrCreateTag(), key);
    }
    
    @Override
    public int[] getIntArray(final ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return NBT.compound.getIntArray(this.getHandle(craftItemStack).getOrCreateTag(), key);
    }
    
    @Override
    public long[] getLongArray(final ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return NBT.compound.getLongArray(this.getHandle(craftItemStack).getOrCreateTag(), key);
    }
    
    @Override
    public NBTTagCompound getCompound(final ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return NBT.compound.getCompound(this.getHandle(craftItemStack).getOrCreateTag(), key);
    }
    
    @Override
    public NBTTagCompound getOrAddCompound(final ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return NBT.compound.getOrAddCompound(this.getHandle(craftItemStack).getOrCreateTag(), key);
    }
    
    @Override
    public NBTTagList getList(final ItemStack itemStack, final String key, final int typeID) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return NBT.compound.getList(this.getHandle(craftItemStack).getOrCreateTag(), key, typeID);
    }
    
    @Override
    public NBTTagList getOrAddList(final ItemStack itemStack, final String key, final int typeID) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return NBT.compound.getOrAddList(this.getHandle(craftItemStack).getOrCreateTag(), key, typeID);
    }
    
    @Override
    public void putTag(final ItemStack itemStack, final String key, final Object value) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        NBT.compound.putTag(this.getHandle(craftItemStack).getOrCreateTag(), key, value);
    }
    
    @Override
    public boolean getBoolean(final ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return NBT.compound.getBoolean(this.getHandle(craftItemStack).getOrCreateTag(), key);
    }
    
    @Override
    public Set<String> getKeys(final ItemStack itemStack) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return this.getHandle(craftItemStack).getOrCreateTag().getKeys();
    }
    
    @Override
    public boolean isEmpty(final ItemStack itemStack) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return !this.getHandle(craftItemStack).hasTag() || NBT.compound.isEmpty(this.getHandle(craftItemStack).getTag());
    }
    
    @Override
    public void remove(final ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        if (!this.getHandle(craftItemStack).hasTag()) {
            return;
        }
        NBT.compound.remove(this.getHandle(craftItemStack).getTag(), key);
    }
    
    @Override
    public void merge(final NBTTagCompound handle, final NBTTagCompound otherHandle) {
        handle.a(otherHandle);
    }
    
    @Override
    public ItemStack asCraftMirror(final ItemStack itemStack) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return (ItemStack)CraftItemStack.asCraftMirror(this.getHandle(craftItemStack));
    }
    
    @Override
    public net.minecraft.server.v1_16_R3.ItemStack asNmsCopy(final ItemStack itemStack) {
        return CraftItemStack.asNMSCopy(itemStack);
    }
    
    @Override
    public ItemStack compoundToItemStack(final NBTTagCompound compound) {
        return (ItemStack)CraftItemStack.asCraftMirror(net.minecraft.server.v1_16_R3.ItemStack.a(compound));
    }
    
    @Override
    public NBTTagCompound itemStackToCompound(final ItemStack itemStack) {
        final NBTTagCompound nbtTagCompound = new NBTTagCompound();
        final net.minecraft.server.v1_16_R3.ItemStack nmsCopy = this.asNmsCopy(itemStack);
        nmsCopy.save(nbtTagCompound);
        return nbtTagCompound;
    }
    
    @Override
    public ItemStack compoundStrToBukkit(final String json) {
        try {
            return this.compoundToItemStack(MojangsonParser.parse(json));
        }
        catch (final CommandSyntaxException ex) {
            return null;
        }
    }
    
    @Override
    public boolean isInstanceOfCraftItemStack(final ItemStack bukkitItem) {
        return bukkitItem instanceof CraftItemStack;
    }
    
    @Override
    public String toString(final ItemStack itemStack) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        final net.minecraft.server.v1_16_R3.ItemStack handle = this.getHandle(craftItemStack);
        if (handle == null || !handle.hasTag()) {
            return null;
        }
        final NBTTagCompound nbt = new NBTTagCompound();
        handle.save(nbt);
        return NBT.compound.toString(nbt);
    }
    
    static {
        CraftItemStack_v1_16_R3.FIELD_HANDLE = FieldUtils.getField(CraftItemStack.class, "handle", true);
    }
}
