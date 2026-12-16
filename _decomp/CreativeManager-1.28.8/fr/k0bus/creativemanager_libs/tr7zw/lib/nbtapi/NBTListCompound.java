// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi;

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
    public Object getCompound() {
        return this.compound;
    }
    
    @Override
    protected void setCompound(final Object compound) {
        this.compound = compound;
    }
    
    @Override
    protected void saveCompound() {
        this.owner.save();
    }
}
