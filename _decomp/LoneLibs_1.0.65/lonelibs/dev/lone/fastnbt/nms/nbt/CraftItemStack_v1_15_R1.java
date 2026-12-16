// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.dev.lone.fastnbt.nms.nbt;

import org.apache.commons.lang.reflect.FieldUtils;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.server.v1_15_R1.MojangsonParser;
import java.util.Set;
import java.util.List;
import java.util.UUID;
import dev.lone.fastnbt_benchmark.libs.org.jetbrains.annotations.Nullable;
import org.bukkit.inventory.ItemStack;
import java.lang.reflect.Field;
import lonelibs.dev.lone.fastnbt.nms.Version;
import lonelibs.dev.lone.fastnbt.nms.Implementation;
import org.bukkit.craftbukkit.v1_15_R1.inventory.CraftItemStack;
import net.minecraft.server.v1_15_R1.NBTTagCompound;
import net.minecraft.server.v1_15_R1.NBTTagList;

@Implementation.CyclicDependency(type = ICraftItemStack.class, version = Version.v1_15_R1)
public class CraftItemStack_v1_15_R1 implements ICraftItemStack<NBTTagList, NBTTagCompound, CraftItemStack>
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
        final net.minecraft.server.v1_15_R1.ItemStack handle = getHandle(this.castToCraftItemStack(itemStack));
        return handle != null && handle.hasTag();
    }
    
    @Override
    public void merge(final ItemStack itemStack, final ItemStack otherItem) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        final CraftItemStack other = this.castToCraftItemStack(otherItem);
        this.merge(getHandle(craftItemStack).getOrCreateTag(), getHandle(other).getOrCreateTag());
    }
    
    @Nullable
    public static net.minecraft.server.v1_15_R1.ItemStack getHandle(final CraftItemStack craftItemStack) {
        try {
            return (net.minecraft.server.v1_15_R1.ItemStack)CraftItemStack_v1_15_R1.FIELD_HANDLE.get(craftItemStack);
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
        NBT.compound.setByte(getHandle(craftItemStack).getOrCreateTag(), key, param);
    }
    
    @Override
    public void setShort(final ItemStack itemStack, final String key, final short param) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        NBT.compound.setShort(getHandle(craftItemStack).getOrCreateTag(), key, param);
    }
    
    @Override
    public void setInt(final ItemStack itemStack, final String key, final int param) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        NBT.compound.setInt(getHandle(craftItemStack).getOrCreateTag(), key, param);
    }
    
    @Override
    public void setLong(final ItemStack itemStack, final String key, final long param) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        NBT.compound.setLong(getHandle(craftItemStack).getOrCreateTag(), key, param);
    }
    
    @Override
    public void setUUID(final ItemStack itemStack, final String key, final UUID param) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        NBT.compound.setUUID(getHandle(craftItemStack).getOrCreateTag(), key, param);
    }
    
    @Override
    public void setFloat(final ItemStack itemStack, final String key, final float param) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        NBT.compound.setFloat(getHandle(craftItemStack).getOrCreateTag(), key, param);
    }
    
    @Override
    public void setDouble(final ItemStack itemStack, final String key, final double param) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        NBT.compound.setDouble(getHandle(craftItemStack).getOrCreateTag(), key, param);
    }
    
    @Override
    public void setString(final ItemStack itemStack, final String key, final String param) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        NBT.compound.setString(getHandle(craftItemStack).getOrCreateTag(), key, param);
    }
    
    @Override
    public void setByteArray(final ItemStack itemStack, final String key, final byte[] param) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        NBT.compound.setByteArray(getHandle(craftItemStack).getOrCreateTag(), key, param);
    }
    
    @Override
    public void setIntArray(final ItemStack itemStack, final String key, final int[] param) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        NBT.compound.setIntArray(getHandle(craftItemStack).getOrCreateTag(), key, param);
    }
    
    @Override
    public void setIntegerList(final ItemStack itemStack, final String key, final List<Integer> param) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        NBT.compound.setIntegerList(getHandle(craftItemStack).getOrCreateTag(), key, param);
    }
    
    @Override
    public void setLongArray(final ItemStack itemStack, final String key, final long[] param) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        NBT.compound.setLongArray(getHandle(craftItemStack).getOrCreateTag(), key, param);
    }
    
    @Override
    public void setLongList(final ItemStack itemStack, final String key, final List<Long> param) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        NBT.compound.setLongList(getHandle(craftItemStack).getOrCreateTag(), key, param);
    }
    
    @Override
    public void setBoolean(final ItemStack itemStack, final String key, final boolean param) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        NBT.compound.setBoolean(getHandle(craftItemStack).getOrCreateTag(), key, param);
    }
    
    @Override
    public boolean hasKey(final ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return getHandle(craftItemStack).hasTag() && NBT.compound.hasKey(getHandle(craftItemStack).getTag(), key);
    }
    
    @Override
    public boolean hasUUID(final ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return getHandle(craftItemStack).hasTag() && NBT.compound.hasUUID(getHandle(craftItemStack).getTag(), key);
    }
    
    @Nullable
    @Override
    public UUID getUUID(final ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return NBT.compound.getUUID(getHandle(craftItemStack).getOrCreateTag(), key);
    }
    
    @Override
    public byte getByte(final ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return NBT.compound.getByte(getHandle(craftItemStack).getOrCreateTag(), key);
    }
    
    @Override
    public short getShort(final ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return NBT.compound.getShort(getHandle(craftItemStack).getOrCreateTag(), key);
    }
    
    @Override
    public int getInt(final ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return NBT.compound.getInt(getHandle(craftItemStack).getOrCreateTag(), key);
    }
    
    @Override
    public long getLong(final ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return NBT.compound.getLong(getHandle(craftItemStack).getOrCreateTag(), key);
    }
    
    @Override
    public float getFloat(final ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return NBT.compound.getFloat(getHandle(craftItemStack).getOrCreateTag(), key);
    }
    
    @Override
    public double getDouble(final ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return NBT.compound.getDouble(getHandle(craftItemStack).getOrCreateTag(), key);
    }
    
    @Override
    public String getString(final ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return NBT.compound.getString(getHandle(craftItemStack).getOrCreateTag(), key);
    }
    
    @Override
    public byte[] getByteArray(final ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return NBT.compound.getByteArray(getHandle(craftItemStack).getOrCreateTag(), key);
    }
    
    @Override
    public int[] getIntArray(final ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return NBT.compound.getIntArray(getHandle(craftItemStack).getOrCreateTag(), key);
    }
    
    @Override
    public long[] getLongArray(final ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return NBT.compound.getLongArray(getHandle(craftItemStack).getOrCreateTag(), key);
    }
    
    @Override
    public NBTTagCompound getCompound(final ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return NBT.compound.getCompound(getHandle(craftItemStack).getOrCreateTag(), key);
    }
    
    @Override
    public NBTTagCompound getOrAddCompound(final ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return NBT.compound.getOrAddCompound(getHandle(craftItemStack).getOrCreateTag(), key);
    }
    
    @Override
    public NBTTagList getList(final ItemStack itemStack, final String key, final int typeID) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return NBT.compound.getList(getHandle(craftItemStack).getOrCreateTag(), key, typeID);
    }
    
    @Override
    public NBTTagList getOrAddList(final ItemStack itemStack, final String key, final int typeID) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return NBT.compound.getOrAddList(getHandle(craftItemStack).getOrCreateTag(), key, typeID);
    }
    
    @Override
    public void putTag(final ItemStack itemStack, final String key, final Object value) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        NBT.compound.putTag(getHandle(craftItemStack).getOrCreateTag(), key, value);
    }
    
    @Override
    public boolean getBoolean(final ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return NBT.compound.getBoolean(getHandle(craftItemStack).getOrCreateTag(), key);
    }
    
    @Override
    public Set<String> getKeys(final ItemStack itemStack) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return getHandle(craftItemStack).getOrCreateTag().getKeys();
    }
    
    @Override
    public boolean isEmpty(final ItemStack itemStack) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return !getHandle(craftItemStack).hasTag() || NBT.compound.isEmpty(getHandle(craftItemStack).getTag());
    }
    
    @Override
    public void remove(final ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        if (!getHandle(craftItemStack).hasTag()) {
            return;
        }
        NBT.compound.remove(getHandle(craftItemStack).getTag(), key);
    }
    
    @Override
    public void merge(final NBTTagCompound handle, final NBTTagCompound otherHandle) {
        handle.a(otherHandle);
    }
    
    @Override
    public ItemStack asCraftMirror(final ItemStack itemStack) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return (ItemStack)CraftItemStack.asCraftMirror(getHandle(craftItemStack));
    }
    
    @Override
    public net.minecraft.server.v1_15_R1.ItemStack asNmsCopy(final ItemStack itemStack) {
        return CraftItemStack.asNMSCopy(itemStack);
    }
    
    @Override
    public ItemStack compoundToItemStack(final NBTTagCompound compound) {
        return (ItemStack)CraftItemStack.asCraftMirror(net.minecraft.server.v1_15_R1.ItemStack.a(compound));
    }
    
    @Override
    public NBTTagCompound itemStackToCompound(final ItemStack itemStack) {
        final NBTTagCompound nbtTagCompound = new NBTTagCompound();
        final net.minecraft.server.v1_15_R1.ItemStack nmsCopy = this.asNmsCopy(itemStack);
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
        final net.minecraft.server.v1_15_R1.ItemStack handle = getHandle(craftItemStack);
        if (handle == null || !handle.hasTag()) {
            return null;
        }
        final NBTTagCompound nbt = new NBTTagCompound();
        handle.save(nbt);
        return NBT.compound.toString(nbt);
    }
    
    static {
        CraftItemStack_v1_15_R1.FIELD_HANDLE = FieldUtils.getField(CraftItemStack.class, "handle", true);
    }
}
