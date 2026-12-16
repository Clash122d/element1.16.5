// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi;

import java.lang.invoke.SerializedLambda;
import fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.utils.MinecraftVersion;
import fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.utils.annotations.AvailableSince;
import fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.utils.annotations.FAUtil;
import fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.utils.annotations.CheckUtil;
import org.bukkit.Bukkit;
import org.bukkit.entity.Entity;

public class NBTEntity extends NBTCompound
{
    private final Entity ent;
    
    public NBTEntity(final Entity entity) {
        super(null, null);
        if (entity == null) {
            throw new NullPointerException("Entity can't be null!");
        }
        this.ent = entity;
    }
    
    @Override
    public Object getCompound() {
        if (!Bukkit.isPrimaryThread()) {
            throw new NbtApiException("Entity NBT needs to be accessed sync!");
        }
        return NBTReflectionUtil.getEntityNBTTagCompound(NBTReflectionUtil.getNMSEntity(this.ent));
    }
    
    @Override
    protected void setCompound(final Object compound) {
        if (!Bukkit.isPrimaryThread()) {
            throw new NbtApiException("Entity NBT needs to be accessed sync!");
        }
        NBTReflectionUtil.setEntityNBTTag(compound, NBTReflectionUtil.getNMSEntity(this.ent));
    }
    
    @AvailableSince(version = MinecraftVersion.MC1_14_R1)
    public NBTCompound getPersistentDataContainer() {
        FAUtil.check(this::getPersistentDataContainer, CheckUtil::isAvaliable);
        return new NBTPersistentDataContainer(this.ent.getPersistentDataContainer());
    }
}
