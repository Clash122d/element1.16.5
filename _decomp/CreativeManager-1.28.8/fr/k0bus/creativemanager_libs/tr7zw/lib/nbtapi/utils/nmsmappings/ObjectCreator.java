// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.utils.nmsmappings;

import fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.NbtApiException;
import java.util.logging.Level;
import fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.utils.MinecraftVersion;
import java.lang.reflect.Constructor;

public enum ObjectCreator
{
    NMS_NBTTAGCOMPOUND((MinecraftVersion)null, (MinecraftVersion)null, ClassWrapper.NMS_NBTTAGCOMPOUND.getClazz(), (Class<?>[])new Class[0]), 
    NMS_BLOCKPOSITION((MinecraftVersion)null, (MinecraftVersion)null, ClassWrapper.NMS_BLOCKPOSITION.getClazz(), (Class<?>[])new Class[] { Integer.TYPE, Integer.TYPE, Integer.TYPE }), 
    NMS_COMPOUNDFROMITEM(MinecraftVersion.MC1_11_R1, (MinecraftVersion)null, ClassWrapper.NMS_ITEMSTACK.getClazz(), (Class<?>[])new Class[] { ClassWrapper.NMS_NBTTAGCOMPOUND.getClazz() });
    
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
