// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.nbtapi.utils.nmsmappings;

import ru.elementcraft.commons.__libraries__.nbtapi.NbtApiException;
import java.util.logging.Level;
import ru.elementcraft.commons.__libraries__.nbtapi.utils.MinecraftVersion;
import java.lang.reflect.Constructor;

public enum ObjectCreator
{
    NMS_NBTTAGCOMPOUND((MinecraftVersion)null, (MinecraftVersion)null, ClassWrapper.NMS_NBTTAGCOMPOUND.getClazz(), (Class<?>[])new Class[0]), 
    NMS_CUSTOMDATA(MinecraftVersion.MC1_20_R4, (MinecraftVersion)null, ClassWrapper.NMS_CUSTOMDATA.getClazz(), (Class<?>[])new Class[] { ClassWrapper.NMS_NBTTAGCOMPOUND.getClazz() }), 
    NMS_BLOCKPOSITION((MinecraftVersion)null, (MinecraftVersion)null, ClassWrapper.NMS_BLOCKPOSITION.getClazz(), (Class<?>[])new Class[] { Integer.TYPE, Integer.TYPE, Integer.TYPE }), 
    NMS_COMPOUNDFROMITEM(MinecraftVersion.MC1_11_R1, MinecraftVersion.MC1_20_R3, ClassWrapper.NMS_ITEMSTACK.getClazz(), (Class<?>[])new Class[] { ClassWrapper.NMS_NBTTAGCOMPOUND.getClazz() });
    
    private Constructor<?> construct;
    private Class<?> targetClass;
    
    private ObjectCreator(final MinecraftVersion from, final MinecraftVersion to, final Class<?> clazz, final Class<?>[] args) {
        if (clazz == null) {
            return;
        }
        if (from != null && MinecraftVersion.getVersion().getVersionId() < from.getVersionId()) {
            return;
        }
        if (to != null && MinecraftVersion.getVersion().getVersionId() > to.getVersionId()) {
            return;
        }
        try {
            this.targetClass = clazz;
            (this.construct = clazz.getDeclaredConstructor(args)).setAccessible(true);
        }
        catch (final Exception ex) {
            MinecraftVersion.getLogger().log(Level.SEVERE, "Unable to find the constructor for the class '" + clazz.getName() + "'", ex);
        }
    }
    
    public Object getInstance(final Object... args) {
        try {
            return this.construct.newInstance(args);
        }
        catch (final Exception ex) {
            throw new NbtApiException("Exception while creating a new instance of '" + this.targetClass + "'", ex);
        }
    }
}
