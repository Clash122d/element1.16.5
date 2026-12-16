// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.dev.lone.fastnbt.nms.nbt;

import org.bukkit.inventory.ItemStack;
import dev.lone.fastnbt_benchmark.libs.org.jetbrains.annotations.ApiStatus;
import java.util.Set;
import dev.lone.fastnbt_benchmark.libs.org.jetbrains.annotations.Nullable;
import java.util.List;
import java.util.UUID;

public class NCompound
{
    protected ICompoundTag handler;
    protected Object handle;
    
    public NCompound() {
        this(NBT.compound.newInstance());
    }
    
    public NCompound(final Object handle) {
        this.handle = handle;
        this.handler = NBT.compound;
    }
    
    public static Object newNmsInstance() {
        return NBT.compound.newInstance();
    }
    
    public Object getInternal() {
        return this.handle;
    }
    
    public NCompound setByte(final String key, final byte param) {
        this.handler.setByte(this.handle, key, param);
        return this;
    }
    
    public NCompound setShort(final String key, final short param) {
        this.handler.setShort(this.handle, key, param);
        return this;
    }
    
    public NCompound setInt(final String key, final int param) {
        this.handler.setInt(this.handle, key, param);
        return this;
    }
    
    public NCompound setLong(final String key, final long param) {
        this.handler.setLong(this.handle, key, param);
        return this;
    }
    
    public NCompound setUUID(final String key, final UUID param) {
        this.handler.setUUID(this.handle, key, param);
        return this;
    }
    
    public NCompound setFloat(final String key, final float param) {
        this.handler.setFloat(this.handle, key, param);
        return this;
    }
    
    public NCompound setDouble(final String key, final double param) {
        this.handler.setDouble(this.handle, key, param);
        return this;
    }
    
    public NCompound setString(final String key, final String param) {
        this.handler.setString(this.handle, key, param);
        return this;
    }
    
    public NCompound setByteArray(final String key, final byte[] param) {
        this.handler.setByteArray(this.handle, key, param);
        return this;
    }
    
    public NCompound setIntArray(final String key, final int[] param) {
        this.handler.setIntArray(this.handle, key, param);
        return this;
    }
    
    public NCompound setIntegerList(final String key, final List<Integer> param) {
        this.handler.setIntegerList(this.handle, key, param);
        return this;
    }
    
    public NCompound setLongArray(final String key, final long[] param) {
        this.handler.setLongArray(this.handle, key, param);
        return this;
    }
    
    public NCompound setLongList(final String key, final List<Long> param) {
        this.handler.setLongList(this.handle, key, param);
        return this;
    }
    
    public NCompound setBoolean(final String key, final boolean param) {
        this.handler.setBoolean(this.handle, key, param);
        return this;
    }
    
    public boolean hasKey(final String key) {
        return this.handler.hasKey(this.handle, key);
    }
    
    public boolean hasUUID(final String key) {
        return this.handler.hasUUID(this.handle, key);
    }
    
    @Nullable
    public UUID getUUID(final String key) {
        return this.handler.getUUID(this.handle, key);
    }
    
    public byte getByte(final String key) {
        return this.handler.getByte(this.handle, key);
    }
    
    public short getShort(final String key) {
        return this.handler.getShort(this.handle, key);
    }
    
    public int getInt(final String key) {
        return this.handler.getInt(this.handle, key);
    }
    
    public long getLong(final String key) {
        return this.handler.getLong(this.handle, key);
    }
    
    public float getFloat(final String key) {
        return this.handler.getFloat(this.handle, key);
    }
    
    public double getDouble(final String key) {
        return this.handler.getDouble(this.handle, key);
    }
    
    public String getString(final String key) {
        return this.handler.getString(this.handle, key);
    }
    
    public byte[] getByteArray(final String key) {
        return this.handler.getByteArray(this.handle, key);
    }
    
    public int[] getIntArray(final String key) {
        return this.handler.getIntArray(this.handle, key);
    }
    
    public long[] getLongArray(final String key) {
        return this.handler.getLongArray(this.handle, key);
    }
    
    @Nullable
    public NCompound getCompound(final String key) {
        if (this.handler.hasKey(this.handle, key)) {
            return new NCompound(this.handler.getCompound(this.handle, key));
        }
        return null;
    }
    
    public NCompound getOrAddCompound(final String key) {
        return new NCompound(this.handler.getOrAddCompound(this.handle, key));
    }
    
    public NCompound addCompound(final String key) {
        this.remove(key);
        return this.getOrAddCompound(key);
    }
    
    public NCompound setCompound(final String key, final NCompound compound) {
        this.remove(key);
        this.putInternalTag(key, compound.handle);
        return compound;
    }
    
    @Nullable
    public NList getList(final String key, final NBTType type) {
        if (this.handler.hasKey(this.handle, key)) {
            return new NList(this.handler.getList(this.handle, key, type.id));
        }
        return null;
    }
    
    public NList getOrAddList(final String key, final NBTType type) {
        return new NList(this.handler.getOrAddList(this.handle, key, type.id));
    }
    
    public NList addList(final String key, final NBTType type) {
        this.remove(key);
        return this.getOrAddList(key, type);
    }
    
    public void setList(final String key, final NList list) {
        this.remove(key);
        this.putInternalTag(key, list.handle);
    }
    
    public boolean getBoolean(final String key) {
        return this.handler.getBoolean(this.handle, key);
    }
    
    public Set<String> getKeys() {
        return this.handler.getKeys(this.handle);
    }
    
    public boolean isEmpty() {
        return this.handler.isEmpty(this.handle);
    }
    
    public NCompound remove(final String key) {
        this.handler.remove(this.handle, key);
        return this;
    }
    
    public NCompound merge(final NCompound b) {
        this.handler.merge(this, b);
        return this;
    }
    
    @Override
    public String toString() {
        return this.handler.toString(this.handle);
    }
    
    @ApiStatus.Internal
    public void putInternalTag(final String key, final Object nmsTag) {
        this.handler.putTag(this.handle, key, nmsTag);
    }
    
    @Nullable
    public ItemStack toBukkitItem() {
        return NItem.compoundToBukkitItem(this);
    }
}
