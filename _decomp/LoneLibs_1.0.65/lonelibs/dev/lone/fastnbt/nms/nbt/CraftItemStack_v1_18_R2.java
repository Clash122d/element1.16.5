// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.dev.lone.fastnbt.nms.nbt;

import java.lang.reflect.Modifier;
import org.apache.commons.lang.reflect.FieldUtils;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.nbt.MojangsonParser;
import java.util.Set;
import java.util.List;
import java.util.UUID;
import dev.lone.fastnbt_benchmark.libs.org.jetbrains.annotations.Nullable;
import net.minecraft.world.item.ItemStack;
import java.lang.reflect.Field;
import lonelibs.dev.lone.fastnbt.nms.Version;
import lonelibs.dev.lone.fastnbt.nms.Implementation;
import org.bukkit.craftbukkit.v1_18_R2.inventory.CraftItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;

@Implementation.CyclicDependency(type = ICraftItemStack.class, version = Version.v1_18_R2)
public class CraftItemStack_v1_18_R2 implements ICraftItemStack<NBTTagList, NBTTagCompound, CraftItemStack>
{
    public static final Field FIELD_HANDLE;
    private static final boolean IS_FIELD_HANDLE_PUBLIC;
    
    @Nullable
    public static ItemStack getHandle(final CraftItemStack craftItemStack) {
        if (CraftItemStack_v1_18_R2.IS_FIELD_HANDLE_PUBLIC) {
            return craftItemStack.handle;
        }
        try {
            return (ItemStack)CraftItemStack_v1_18_R2.FIELD_HANDLE.get(craftItemStack);
        }
        catch (final IllegalAccessException e) {
            new RuntimeException("Error reading handle field of CraftItemStack.", e).printStackTrace();
            return null;
        }
    }
    
    private CraftItemStack castToCraftItemStack(final org.bukkit.inventory.ItemStack itemStack) {
        return (CraftItemStack)itemStack;
    }
    
    @Override
    public NBTTagCompound newInstance() {
        return new NBTTagCompound();
    }
    
    @Override
    public CraftItemStack convertToCraft(final org.bukkit.inventory.ItemStack itemStack) {
        if (itemStack instanceof final CraftItemStack craftItemStack) {
            return craftItemStack;
        }
        return CraftItemStack.asCraftCopy(itemStack);
    }
    
    @Override
    public boolean hasNBT(final org.bukkit.inventory.ItemStack itemStack) {
        if (!NBT.isInstanceOfCraftItemStack(itemStack)) {
            return itemStack != null && itemStack.hasItemMeta();
        }
        final ItemStack handle = getHandle(this.castToCraftItemStack(itemStack));
        return handle != null && handle.s();
    }
    
    @Override
    public void merge(final org.bukkit.inventory.ItemStack itemStack, final org.bukkit.inventory.ItemStack otherItem) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        final CraftItemStack other = this.castToCraftItemStack(otherItem);
        this.merge(getHandle(craftItemStack).u(), getHandle(other).u());
    }
    
    @Override
    public void setByte(final org.bukkit.inventory.ItemStack itemStack, final String key, final byte param) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        NBT.compound.setByte(getHandle(craftItemStack).u(), key, param);
    }
    
    @Override
    public void setShort(final org.bukkit.inventory.ItemStack itemStack, final String key, final short param) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        NBT.compound.setShort(getHandle(craftItemStack).u(), key, param);
    }
    
    @Override
    public void setInt(final org.bukkit.inventory.ItemStack itemStack, final String key, final int param) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        NBT.compound.setInt(getHandle(craftItemStack).u(), key, param);
    }
    
    @Override
    public void setLong(final org.bukkit.inventory.ItemStack itemStack, final String key, final long param) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        NBT.compound.setLong(getHandle(craftItemStack).u(), key, param);
    }
    
    @Override
    public void setUUID(final org.bukkit.inventory.ItemStack itemStack, final String key, final UUID param) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        NBT.compound.setUUID(getHandle(craftItemStack).u(), key, param);
    }
    
    @Override
    public void setFloat(final org.bukkit.inventory.ItemStack itemStack, final String key, final float param) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        NBT.compound.setFloat(getHandle(craftItemStack).u(), key, param);
    }
    
    @Override
    public void setDouble(final org.bukkit.inventory.ItemStack itemStack, final String key, final double param) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        NBT.compound.setDouble(getHandle(craftItemStack).u(), key, param);
    }
    
    @Override
    public void setString(final org.bukkit.inventory.ItemStack itemStack, final String key, final String param) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        NBT.compound.setString(getHandle(craftItemStack).u(), key, param);
    }
    
    @Override
    public void setByteArray(final org.bukkit.inventory.ItemStack itemStack, final String key, final byte[] param) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        NBT.compound.setByteArray(getHandle(craftItemStack).u(), key, param);
    }
    
    @Override
    public void setIntArray(final org.bukkit.inventory.ItemStack itemStack, final String key, final int[] param) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        NBT.compound.setIntArray(getHandle(craftItemStack).u(), key, param);
    }
    
    @Override
    public void setIntegerList(final org.bukkit.inventory.ItemStack itemStack, final String key, final List<Integer> param) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        NBT.compound.setIntegerList(getHandle(craftItemStack).u(), key, param);
    }
    
    @Override
    public void setLongArray(final org.bukkit.inventory.ItemStack itemStack, final String key, final long[] param) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        NBT.compound.setLongArray(getHandle(craftItemStack).u(), key, param);
    }
    
    @Override
    public void setLongList(final org.bukkit.inventory.ItemStack itemStack, final String key, final List<Long> param) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        NBT.compound.setLongList(getHandle(craftItemStack).u(), key, param);
    }
    
    @Override
    public void setBoolean(final org.bukkit.inventory.ItemStack itemStack, final String key, final boolean param) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        NBT.compound.setBoolean(getHandle(craftItemStack).u(), key, param);
    }
    
    @Override
    public boolean hasKey(final org.bukkit.inventory.ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return getHandle(craftItemStack).s() && NBT.compound.hasKey(getHandle(craftItemStack).t(), key);
    }
    
    @Override
    public boolean hasUUID(final org.bukkit.inventory.ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return getHandle(craftItemStack).s() && NBT.compound.hasUUID(getHandle(craftItemStack).t(), key);
    }
    
    @Nullable
    @Override
    public UUID getUUID(final org.bukkit.inventory.ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return NBT.compound.getUUID(getHandle(craftItemStack).u(), key);
    }
    
    @Override
    public byte getByte(final org.bukkit.inventory.ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return NBT.compound.getByte(getHandle(craftItemStack).u(), key);
    }
    
    @Override
    public short getShort(final org.bukkit.inventory.ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return NBT.compound.getShort(getHandle(craftItemStack).u(), key);
    }
    
    @Override
    public int getInt(final org.bukkit.inventory.ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return NBT.compound.getInt(getHandle(craftItemStack).u(), key);
    }
    
    @Override
    public long getLong(final org.bukkit.inventory.ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return NBT.compound.getLong(getHandle(craftItemStack).u(), key);
    }
    
    @Override
    public float getFloat(final org.bukkit.inventory.ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return NBT.compound.getFloat(getHandle(craftItemStack).u(), key);
    }
    
    @Override
    public double getDouble(final org.bukkit.inventory.ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return NBT.compound.getDouble(getHandle(craftItemStack).u(), key);
    }
    
    @Override
    public String getString(final org.bukkit.inventory.ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return NBT.compound.getString(getHandle(craftItemStack).u(), key);
    }
    
    @Override
    public byte[] getByteArray(final org.bukkit.inventory.ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return NBT.compound.getByteArray(getHandle(craftItemStack).u(), key);
    }
    
    @Override
    public int[] getIntArray(final org.bukkit.inventory.ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return NBT.compound.getIntArray(getHandle(craftItemStack).u(), key);
    }
    
    @Override
    public long[] getLongArray(final org.bukkit.inventory.ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return NBT.compound.getLongArray(getHandle(craftItemStack).u(), key);
    }
    
    @Override
    public NBTTagCompound getCompound(final org.bukkit.inventory.ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return NBT.compound.getCompound(getHandle(craftItemStack).u(), key);
    }
    
    @Override
    public NBTTagCompound getOrAddCompound(final org.bukkit.inventory.ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return NBT.compound.getOrAddCompound(getHandle(craftItemStack).u(), key);
    }
    
    @Override
    public NBTTagList getList(final org.bukkit.inventory.ItemStack itemStack, final String key, final int typeID) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return NBT.compound.getList(getHandle(craftItemStack).u(), key, typeID);
    }
    
    @Override
    public NBTTagList getOrAddList(final org.bukkit.inventory.ItemStack itemStack, final String key, final int typeID) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return NBT.compound.getOrAddList(getHandle(craftItemStack).u(), key, typeID);
    }
    
    @Override
    public void putTag(final org.bukkit.inventory.ItemStack itemStack, final String key, final Object value) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        NBT.compound.putTag(getHandle(craftItemStack).u(), key, value);
    }
    
    @Override
    public boolean getBoolean(final org.bukkit.inventory.ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return NBT.compound.getBoolean(getHandle(craftItemStack).u(), key);
    }
    
    @Override
    public Set<String> getKeys(final org.bukkit.inventory.ItemStack itemStack) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return getHandle(craftItemStack).u().d();
    }
    
    @Override
    public boolean isEmpty(final org.bukkit.inventory.ItemStack itemStack) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return !getHandle(craftItemStack).s() || NBT.compound.isEmpty(getHandle(craftItemStack).t());
    }
    
    @Override
    public void remove(final org.bukkit.inventory.ItemStack itemStack, final String key) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        if (!getHandle(craftItemStack).s()) {
            return;
        }
        NBT.compound.remove(getHandle(craftItemStack).t(), key);
    }
    
    @Override
    public void merge(final NBTTagCompound handle, final NBTTagCompound otherHandle) {
        handle.a(otherHandle);
    }
    
    @Override
    public org.bukkit.inventory.ItemStack asCraftMirror(final org.bukkit.inventory.ItemStack itemStack) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        return (org.bukkit.inventory.ItemStack)CraftItemStack.asCraftMirror(getHandle(craftItemStack));
    }
    
    @Override
    public ItemStack asNmsCopy(final org.bukkit.inventory.ItemStack itemStack) {
        return CraftItemStack.asNMSCopy(itemStack);
    }
    
    @Override
    public org.bukkit.inventory.ItemStack compoundToItemStack(final NBTTagCompound compound) {
        return (org.bukkit.inventory.ItemStack)CraftItemStack.asCraftMirror(ItemStack.a(compound));
    }
    
    @Override
    public NBTTagCompound itemStackToCompound(final org.bukkit.inventory.ItemStack itemStack) {
        final NBTTagCompound nbtTagCompound = new NBTTagCompound();
        final ItemStack nmsCopy = this.asNmsCopy(itemStack);
        nmsCopy.b(nbtTagCompound);
        return nbtTagCompound;
    }
    
    @Override
    public org.bukkit.inventory.ItemStack compoundStrToBukkit(final String json) {
        try {
            return this.compoundToItemStack(MojangsonParser.a(json));
        }
        catch (final CommandSyntaxException ex) {
            return null;
        }
    }
    
    @Override
    public boolean isInstanceOfCraftItemStack(final org.bukkit.inventory.ItemStack bukkitItem) {
        return bukkitItem instanceof CraftItemStack;
    }
    
    @Override
    public String toString(final org.bukkit.inventory.ItemStack itemStack) {
        final CraftItemStack craftItemStack = this.castToCraftItemStack(itemStack);
        final ItemStack handle = getHandle(craftItemStack);
        if (handle == null || !handle.s()) {
            return null;
        }
        final NBTTagCompound nbt = new NBTTagCompound();
        handle.b(nbt);
        return NBT.compound.toString(nbt);
    }
    
    static {
        FIELD_HANDLE = FieldUtils.getField(CraftItemStack.class, "handle", true);
        IS_FIELD_HANDLE_PUBLIC = Modifier.isPublic(CraftItemStack_v1_18_R2.FIELD_HANDLE.getModifiers());
    }
}
