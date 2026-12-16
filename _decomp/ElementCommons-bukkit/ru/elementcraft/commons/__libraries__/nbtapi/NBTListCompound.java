// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.nbtapi;

public class NBTListCompound extends NBTCompound
{
    private NBTList<?> owner;
    private Object compound;
    
    protected NBTListCompound(final NBTList<?> parent, final Object obj) {
        super(null, null);
        this.owner = parent;
        this.compound = obj;
    }
    
    public NBTList<?> getListParent() {
        return this.owner;
    }
    
    @Override
    protected boolean isClosed() {
        return this.owner.getParent().isClosed();
    }
    
    @Override
    protected boolean isReadOnly() {
        return this.owner.getParent().isReadOnly();
    }
    
    @Override
    public Object getCompound() {
        if (this.isClosed()) {
            throw new NbtApiException("Tried using closed NBT data!");
        }
        return this.compound;
    }
    
    @Override
    protected void setCompound(final Object compound) {
        if (this.isClosed()) {
            throw new NbtApiException("Tried using closed NBT data!");
        }
        if (this.isReadOnly()) {
            throw new NbtApiException("Tried setting data in read only mode!");
        }
        this.compound = compound;
    }
    
    @Override
    protected void saveCompound() {
        this.owner.save();
    }
}
