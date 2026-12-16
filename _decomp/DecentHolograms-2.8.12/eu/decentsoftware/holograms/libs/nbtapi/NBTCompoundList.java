// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.libs.nbtapi;

import eu.decentsoftware.holograms.libs.nbtapi.iface.ReadableNBT;
import eu.decentsoftware.holograms.libs.nbtapi.utils.nmsmappings.ReflectionMethod;
import eu.decentsoftware.holograms.libs.nbtapi.utils.MinecraftVersion;
import eu.decentsoftware.holograms.libs.nbtapi.utils.nmsmappings.ClassWrapper;
import eu.decentsoftware.holograms.libs.nbtapi.iface.ReadWriteNBTCompoundList;
import eu.decentsoftware.holograms.libs.nbtapi.iface.ReadWriteNBT;

public class NBTCompoundList extends NBTList<ReadWriteNBT> implements ReadWriteNBTCompoundList
{
    protected NBTCompoundList(final NBTCompound owner, final String name, final NBTType type, final Object list) {
        super(owner, name, type, list);
    }
    
    @Override
    public NBTListCompound addCompound() {
        return (NBTListCompound)this.addCompound(null);
    }
    
    public NBTCompound addCompound(final NBTCompound comp) {
        if (this.getParent().isReadOnly()) {
            throw new NbtApiException("Tried setting data in read only mode!");
        }
        try {
            final Object compound = ClassWrapper.NMS_NBTTAGCOMPOUND.getClazz().newInstance();
            if (MinecraftVersion.getVersion().getVersionId() >= MinecraftVersion.MC1_14_R1.getVersionId()) {
                ReflectionMethod.LIST_ADD.run(this.listObject, this.size(), compound);
            }
            else {
                ReflectionMethod.LEGACY_LIST_ADD.run(this.listObject, compound);
            }
            this.getParent().saveCompound();
            final NBTListCompound listcomp = new NBTListCompound(this, compound);
            if (comp != null) {
                listcomp.mergeCompound(comp);
            }
            return listcomp;
        }
        catch (final Exception ex) {
            throw new NbtApiException(ex);
        }
    }
    
    @Override
    public ReadWriteNBT addCompound(final ReadableNBT comp) {
        if (comp instanceof NBTCompound) {
            return this.addCompound((NBTCompound)comp);
        }
        return null;
    }
    
    @Deprecated
    @Override
    public boolean add(final ReadWriteNBT empty) {
        return this.addCompound(empty) != null;
    }
    
    @Override
    public void add(final int index, final ReadWriteNBT element) {
        if (element != null) {
            throw new NbtApiException("You need to pass null! ListCompounds from other lists won't work.");
        }
        if (this.getParent().isReadOnly()) {
            throw new NbtApiException("Tried setting data in read only mode!");
        }
        try {
            final Object compound = ClassWrapper.NMS_NBTTAGCOMPOUND.getClazz().newInstance();
            if (MinecraftVersion.getVersion().getVersionId() >= MinecraftVersion.MC1_14_R1.getVersionId()) {
                ReflectionMethod.LIST_ADD.run(this.listObject, index, compound);
            }
            else {
                ReflectionMethod.LEGACY_LIST_ADD.run(this.listObject, compound);
            }
            super.getParent().saveCompound();
        }
        catch (final Exception ex) {
            throw new NbtApiException(ex);
        }
    }
    
    @Override
    public NBTListCompound get(final int index) {
        try {
            final Object compound = ReflectionMethod.LIST_GET_COMPOUND.run(this.listObject, index);
            return new NBTListCompound(this, compound);
        }
        catch (final Exception ex) {
            throw new NbtApiException(ex);
        }
    }
    
    @Override
    public NBTListCompound set(final int index, final ReadWriteNBT element) {
        throw new NbtApiException("This method doesn't work in the ListCompound context.");
    }
    
    @Override
    protected Object asTag(final ReadWriteNBT object) {
        return null;
    }
}
