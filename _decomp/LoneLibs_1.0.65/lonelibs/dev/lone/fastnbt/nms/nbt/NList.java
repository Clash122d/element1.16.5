// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.dev.lone.fastnbt.nms.nbt;

import java.util.Collections;
import java.util.function.Function;
import dev.lone.fastnbt_benchmark.libs.org.jetbrains.annotations.NotNull;
import dev.lone.fastnbt_benchmark.libs.org.jetbrains.annotations.Nullable;
import dev.lone.fastnbt_benchmark.libs.org.jetbrains.annotations.ApiStatus;
import java.util.Iterator;
import org.bukkit.inventory.ItemStack;
import java.util.List;

public class NList
{
    protected IListTag handler;
    protected Object handle;
    
    public NList() {
        this(newInstance());
    }
    
    public NList(final Object handle) {
        this.handle = handle;
        this.handler = NBT.list;
    }
    
    public static Object newInstance() {
        return NBT.list.newNmsInstance();
    }
    
    public static NList ofItemStackList(final List<ItemStack> list) {
        final NList nList = new NList(newInstance());
        for (final ItemStack e : list) {
            nList.addItemStack(e);
        }
        return nList;
    }
    
    public static NList ofShortList(final List<Short> list) {
        final NList nList = new NList(newInstance());
        for (final Short e : list) {
            nList.addShort(e);
        }
        return nList;
    }
    
    public static NList ofIntList(final List<Integer> list) {
        final NList nList = new NList(newInstance());
        for (final Integer e : list) {
            nList.addInt(e);
        }
        return nList;
    }
    
    public static NList ofIntArrayList(final List<int[]> list) {
        final NList nList = new NList(newInstance());
        for (final int[] e : list) {
            nList.addIntArray(e);
        }
        return nList;
    }
    
    public static NList ofLongArrayList(final List<long[]> list) {
        final NList nList = new NList(newInstance());
        for (final long[] e : list) {
            nList.addLongArray(e);
        }
        return nList;
    }
    
    public static NList ofDouble(final List<Double> list) {
        final NList nList = new NList(newInstance());
        for (final Double e : list) {
            nList.addDouble(e);
        }
        return nList;
    }
    
    public static NList ofFloat(final List<Float> list) {
        final NList nList = new NList(newInstance());
        for (final Float e : list) {
            nList.addFloat(e);
        }
        return nList;
    }
    
    public static NList ofString(final List<String> list) {
        final NList nList = new NList(newInstance());
        for (final String e : list) {
            nList.addString(e);
        }
        return nList;
    }
    
    public Object getInternal() {
        return this.handle;
    }
    
    public int size() {
        return this.handler.size(this.handle);
    }
    
    @ApiStatus.Internal
    public Object getRaw(final int i) {
        return this.handler.get(this.handle, i);
    }
    
    @Nullable
    public NCompound getCompound(final int i) {
        final Object handle = this.handler.getCompoundAt(this.handle, i);
        if (handle == null) {
            return null;
        }
        return new NCompound(handle);
    }
    
    public NCompound getOrAddCompound(final int i) {
        final Object handle = this.handler.getCompoundAt(this.handle, i);
        if (handle != null) {
            return new NCompound(handle);
        }
        return this.addCompound(i);
    }
    
    @Nullable
    public ItemStack getItemStack(final int i) {
        final String string = this.getString(i);
        if (string.isEmpty()) {
            return null;
        }
        return NItem.compoundStrToBukkitItem(string);
    }
    
    @Nullable
    public NList getList(final int i) {
        final Object handle = this.handler.getListAt(this.handle, i);
        if (handle == null) {
            return null;
        }
        return new NList(handle);
    }
    
    public NList getOrAddList(final int i) {
        final Object handle = this.handler.getListAt(this.handle, i);
        if (handle != null) {
            return new NList(handle);
        }
        return this.addList(i);
    }
    
    public short getByte(final int i) {
        return this.handler.getByteAt(this.handle, i);
    }
    
    public short getShort(final int i) {
        return this.handler.getShortAt(this.handle, i);
    }
    
    public int getInt(final int i) {
        return this.handler.getIntAt(this.handle, i);
    }
    
    public byte[] getByteArray(final int i) {
        return this.handler.getByteArrayAt(this.handle, i);
    }
    
    public int[] getIntArray(final int i) {
        return this.handler.getIntArrayAt(this.handle, i);
    }
    
    public long[] getLongArray(final int i) {
        return this.handler.getLongArrayAt(this.handle, i);
    }
    
    public double getDouble(final int i) {
        return this.handler.getDoubleAt(this.handle, i);
    }
    
    public float getFloat(final int i) {
        return this.handler.getFloatAt(this.handle, i);
    }
    
    public String getString(final int i) {
        return this.handler.getStringAt(this.handle, i);
    }
    
    @ApiStatus.Internal
    private void addRaw(final int i, final Object any) {
        this.handler.add(this.handle, i, any);
    }
    
    @ApiStatus.Internal
    protected void addRaw(final Object any) {
        this.addRaw(this.size(), any);
    }
    
    public <N extends NCompound> void addCompound(final int i, final N nCompound) {
        this.handler.add(this.handle, i, nCompound.handle);
    }
    
    public <N extends NCompound> void addCompound(final N nCompound) {
        this.addCompound(this.size(), nCompound);
    }
    
    public NCompound addCompound(final int i) {
        final NCompound wrapped = new NCompound();
        this.addCompound(i, wrapped);
        return wrapped;
    }
    
    public NCompound addCompound() {
        return this.addCompound(this.size());
    }
    
    public void addItemStack(final int i, final ItemStack bukkitItemStack) {
        this.handler.add(this.handle, i, NItem.bukkitItemToNmsCompound(bukkitItemStack));
    }
    
    public void addItemStack(final ItemStack bukkitItemStack) {
        this.addItemStack(this.size(), bukkitItemStack);
    }
    
    public NList addList(final int i, final NList list) {
        this.addRaw(i, list.handle);
        return list;
    }
    
    public NList addList(final NList list) {
        this.addRaw(this.size(), list.handle);
        return list;
    }
    
    public NList addList(final int i) {
        final NList wrapped = new NList();
        this.addRaw(i, wrapped.handle);
        return wrapped;
    }
    
    public NList addList() {
        return this.addList(this.size());
    }
    
    public void addByte(final byte value) {
        this.addRaw(value);
    }
    
    public void addByte(final int i, final byte value) {
        this.addRaw(i, value);
    }
    
    public void addShort(final short value) {
        this.addRaw(value);
    }
    
    public void addShort(final int i, final short value) {
        this.addRaw(i, value);
    }
    
    public void addInt(final int value) {
        this.addRaw(value);
    }
    
    public void addInt(final int i, final int value) {
        this.addRaw(i, value);
    }
    
    public void addLong(final long value) {
        this.addRaw(value);
    }
    
    public void addLong(final int i, final long value) {
        this.addRaw(i, value);
    }
    
    public void addFloat(final float value) {
        this.addRaw(value);
    }
    
    public void addFloat(final int i, final float value) {
        this.addRaw(i, value);
    }
    
    public void addDouble(final double value) {
        this.addRaw(value);
    }
    
    public void addDouble(final int i, final double value) {
        this.addRaw(i, value);
    }
    
    public void addByteArray(final byte[] value) {
        this.addRaw(value);
    }
    
    public void addByteArray(final int i, final byte[] value) {
        this.addRaw(i, value);
    }
    
    public void addString(final String value) {
        this.addRaw(value);
    }
    
    public void addString(final int i, final String value) {
        this.addRaw(i, value);
    }
    
    public void addList(final List<?> value) {
        this.addRaw(value);
    }
    
    public void addList(final int i, final List<?> value) {
        this.addRaw(i, value);
    }
    
    public void addIntArray(final int[] value) {
        this.addRaw(value);
    }
    
    public void addIntArray(final int i, final int[] value) {
        this.addRaw(i, value);
    }
    
    public void addLongArray(final long[] value) {
        this.addRaw(value);
    }
    
    public void addLongArray(final int i, final long[] value) {
        this.addRaw(i, value);
    }
    
    @ApiStatus.Internal
    protected void setRaw(final int i, final Object any) {
        this.handler.set(this.handle, i, any);
    }
    
    public void setItemStack(final int i, final ItemStack bukkitItemStack) {
        this.handler.set(this.handle, i, NItem.bukkitItemToNmsCompound(bukkitItemStack));
    }
    
    public <N extends NCompound> void setCompound(final int i, final N nCompound) {
        this.handler.set(this.handle, i, nCompound.handle);
    }
    
    public void setList(final int i, final List<?> value) {
        this.setRaw(i, value);
    }
    
    public void setList(final int i, final NList list) {
        this.addRaw(i, list.handle);
    }
    
    public void setByte(final int i, final byte value) {
        this.setRaw(i, value);
    }
    
    public void setShort(final int i, final short value) {
        this.setRaw(i, value);
    }
    
    public void setInt(final int i, final int value) {
        this.setRaw(i, value);
    }
    
    public void setLong(final int i, final long value) {
        this.setRaw(i, value);
    }
    
    public void setFloat(final int i, final float value) {
        this.setRaw(i, value);
    }
    
    public void setDouble(final int i, final double value) {
        this.setRaw(i, value);
    }
    
    public void setString(final int i, final String value) {
        this.setRaw(i, value);
    }
    
    public void setByteArray(final int i, final byte[] value) {
        this.setRaw(i, value);
    }
    
    public void setIntArray(final int i, final int[] value) {
        this.setRaw(i, value);
    }
    
    public void setLongArray(final int i, final long[] value) {
        this.setRaw(i, value);
    }
    
    public Object remove(final int i) {
        return this.handler.remove(this.handle, i);
    }
    
    @Override
    public String toString() {
        return this.handler.toString();
    }
    
    public boolean isEmpty() {
        return this.handler.isEmpty(this.handle);
    }
    
    @NotNull
    public Iterator<NCompound> compoundIterator() {
        return this.iterator(this::getCompound);
    }
    
    @NotNull
    public Iterator<String> stringIterator() {
        return this.iterator(this::getString);
    }
    
    @NotNull
    public Iterator<ItemStack> itemIterator() {
        return this.iterator(this::getItemStack);
    }
    
    @NotNull
    public Iterator<NList> listIterator() {
        return this.iterator(this::getList);
    }
    
    @NotNull
    public Iterator<Short> shortIterator() {
        return this.iterator(this::getShort);
    }
    
    @NotNull
    public Iterator<Integer> intIterator() {
        return this.iterator(this::getInt);
    }
    
    @NotNull
    public Iterator<int[]> intArrayIterator() {
        return this.iterator(this::getIntArray);
    }
    
    private <Q, R extends Class<Q>> Iterator<Q> iterator(final Function<Integer, Q> consumer) {
        if (this.size() == 0) {
            return Collections.emptyIterator();
        }
        return new Iterator<Q>() {
            int index = 0;
            
            @Override
            public boolean hasNext() {
                return this.index < NList.this.size();
            }
            
            @Override
            public Q next() {
                return consumer.apply(this.index++);
            }
        };
    }
}
