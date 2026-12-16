// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi;

import java.lang.invoke.SerializedLambda;
import fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.utils.annotations.AvailableSince;
import fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.utils.annotations.FAUtil;
import fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.utils.annotations.CheckUtil;
import org.bukkit.Bukkit;
import fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.utils.MinecraftVersion;
import org.bukkit.block.BlockState;

public class NBTTileEntity extends NBTCompound
{
    private final BlockState tile;
    
    public NBTTileEntity(final BlockState tile) {
        super(null, null);
        if (tile == null || (MinecraftVersion.isAtLeastVersion(MinecraftVersion.MC1_8_R3) && !tile.isPlaced())) {
            throw new NullPointerException("Tile can't be null/not placed!");
        }
        this.tile = tile;
    }
    
    @Override
    public Object getCompound() {
        if (!Bukkit.isPrimaryThread()) {
            throw new NbtApiException("BlockEntity NBT needs to be accessed sync!");
        }
        return NBTReflectionUtil.getTileEntityNBTTagCompound(this.tile);
    }
    
    @Override
    protected void setCompound(final Object compound) {
        if (!Bukkit.isPrimaryThread()) {
            throw new NbtApiException("BlockEntity NBT needs to be accessed sync!");
        }
        NBTReflectionUtil.setTileEntityNBTTagCompound(this.tile, compound);
    }
    
    @AvailableSince(version = MinecraftVersion.MC1_14_R1)
    public NBTCompound getPersistentDataContainer() {
        FAUtil.check(this::getPersistentDataContainer, CheckUtil::isAvaliable);
        if (this.hasTag("PublicBukkitValues")) {
            return this.getCompound("PublicBukkitValues");
        }
        final NBTContainer container = new NBTContainer();
        container.addCompound("PublicBukkitValues").setString("__nbtapi", "Marker to make the PersistentDataContainer have content");
        this.mergeCompound(container);
        return this.getCompound("PublicBukkitValues");
    }
}
