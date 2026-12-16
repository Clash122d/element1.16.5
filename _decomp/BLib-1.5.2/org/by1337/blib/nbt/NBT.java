// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.nbt;

public abstract class NBT
{
    public abstract NbtType getType();
    
    @Deprecated
    public String toStringBeautifier(final int lvl) {
        return this.toStringBeautifier();
    }
    
    public String toStringBeautifier() {
        return this.toString(NBTToStringStyle.BEAUTIFIER);
    }
    
    @Override
    public String toString() {
        return this.toString(NBTToStringStyle.COMPACT);
    }
    
    public String toString(final NBTToStringStyle style) {
        return NBTToString.appendNBT(this, style, new StringBuilder(), 0).toString();
    }
    
    public abstract Object getAsObject();
    
    public void write(final NbtByteBuffer buffer) {
        this.getType().write(buffer, this);
    }
    
    public CompressedNBT getAsCompressedNBT() {
        return CompressedNBT.compress(this);
    }
    
    public abstract NBT copy();
    
    public <T extends NBT> T as(final Class<T> t) {
        return (T)this;
    }
    
    public <T extends NBT> T as(final Class<T> t, final T def) {
        if (!this.getClass().isAssignableFrom(t)) {
            return def;
        }
        return (T)this;
    }
}
