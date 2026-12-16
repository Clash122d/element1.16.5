// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.nbt.impl;

import java.util.Objects;
import org.jetbrains.annotations.Nullable;
import java.util.Iterator;
import java.util.HashSet;
import org.jetbrains.annotations.NotNull;
import java.util.ArrayList;
import org.by1337.blib.nbt.NbtType;
import java.util.List;
import java.util.Collection;
import org.by1337.blib.nbt.NBT;

public class ListNBT extends NBT implements Collection<NBT>
{
    private final List<NBT> list;
    private NbtType innerType;
    private boolean allowMultipleType;
    
    public ListNBT() {
        this(new ArrayList<NBT>());
    }
    
    private ListNBT(final List<NBT> list, final NbtType innerType, final boolean allowMultipleType) {
        this.allowMultipleType = false;
        this.list = list;
        this.innerType = innerType;
        this.allowMultipleType = allowMultipleType;
    }
    
    public ListNBT(final List<NBT> list, final boolean allowMultipleType) {
        this.allowMultipleType = false;
        this.allowMultipleType = true;
        this.list = new ArrayList<NBT>(list.size());
        this.addAll(list);
    }
    
    public ListNBT(final List<NBT> list) {
        this.allowMultipleType = false;
        this.list = new ArrayList<NBT>(list.size());
        this.addAll(list);
    }
    
    @Override
    public boolean add(final NBT nbt) {
        if (this.innerType != null) {
            if (!this.allowMultipleType && this.innerType != nbt.getType()) {
                throw new NBTCastException("type " + String.valueOf(this.innerType) + " to " + String.valueOf(nbt.getType()));
            }
        }
        else {
            this.innerType = nbt.getType();
        }
        this.list.add(nbt);
        return true;
    }
    
    @Override
    public boolean remove(final Object o) {
        return this.list.remove(o);
    }
    
    @Override
    public boolean containsAll(@NotNull final Collection<?> c) {
        return new HashSet(this.list).containsAll(c);
    }
    
    @Override
    public boolean addAll(@NotNull final Collection<? extends NBT> c) {
        for (final NBT nbt : c) {
            this.add(nbt);
        }
        return true;
    }
    
    @Override
    public boolean removeAll(@NotNull final Collection<?> c) {
        return this.list.removeAll(c);
    }
    
    @Override
    public boolean retainAll(@NotNull final Collection<?> c) {
        return this.list.retainAll(c);
    }
    
    @Override
    public void clear() {
        this.list.clear();
        this.innerType = null;
    }
    
    @Nullable
    public NbtType getInnerType() {
        return this.innerType;
    }
    
    @Override
    public int size() {
        return this.list.size();
    }
    
    @Override
    public boolean isEmpty() {
        return this.list.isEmpty();
    }
    
    @Override
    public boolean contains(final Object o) {
        return this.list.contains(o);
    }
    
    @Override
    public Object getAsObject() {
        return this.list;
    }
    
    @Override
    public ListNBT copy() {
        final List<NBT> list1 = new ArrayList<NBT>(this.list.size());
        for (final NBT nbt : this.list) {
            list1.add(nbt.copy());
        }
        return new ListNBT(list1, this.innerType, this.allowMultipleType);
    }
    
    public List<NBT> getList() {
        return this.list;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ListNBT listNBT = (ListNBT)o;
        return Objects.equals(this.list, listNBT.list);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.list);
    }
    
    @Override
    public NbtType getType() {
        return NbtType.LIST;
    }
    
    @NotNull
    @Override
    public Iterator<NBT> iterator() {
        return this.list.iterator();
    }
    
    @NotNull
    @Override
    public Object[] toArray() {
        return this.list.toArray();
    }
    
    @NotNull
    @Override
    public <T> T[] toArray(@NotNull final T[] a) {
        return this.list.toArray(a);
    }
    
    public boolean isAllowMultipleType() {
        return this.allowMultipleType;
    }
    
    public static class NBTCastException extends ClassCastException
    {
        public NBTCastException() {
        }
        
        public NBTCastException(final String s) {
            super(s);
        }
    }
}
