// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.event.EventHandler;
import dev.lone.LoneLibs.nbt.nbtapi.NbtApiException;
import dev.lone.LoneLibs.nbt.nbtapi.NBTTileEntity;
import org.bukkit.event.block.SignChangeEvent;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;

public class hJ implements U
{
    private final Plugin Dp;
    
    public hJ(final Plugin dp) {
        this.Dp = dp;
    }
    
    public void register() {
        sf.a((Listener)this, this.Dp);
    }
    
    @EventHandler(ignoreCancelled = true)
    void b(final SignChangeEvent signChangeEvent) {
        final NBTTileEntity nbtTileEntity = new NBTTileEntity(signChangeEvent.getBlock().getState());
        try {
            nbtTileEntity.setBoolean("Paper.RemovedPrivateUnicode", Boolean.valueOf(true));
        }
        catch (final NbtApiException ex) {}
    }
}
