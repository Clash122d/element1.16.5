// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_12_R1;

import net.minecraft.server.v1_12_R1.Entity;
import net.minecraft.server.v1_12_R1.EntityLiving;
import net.minecraft.server.v1_12_R1.WorldNBTStorage;
import net.minecraft.server.v1_12_R1.NBTTagCompound;
import net.minecraft.server.v1_12_R1.EntityPlayer;
import org.bukkit.craftbukkit.v1_12_R1.CraftServer;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftPlayer;

public class FakeCraftPlayer extends CraftPlayer
{
    public FakeCraftPlayer(final CraftServer server, final EntityPlayer entity) {
        super(server, entity);
    }
    
    public void setExtraData(final NBTTagCompound tag) {
        super.setExtraData(tag);
        final NBTTagCompound freshlyLoaded = this.loadPlayerTag();
        if (freshlyLoaded != null) {
            final NBTTagCompound loadedBukkit = freshlyLoaded.getCompound("bukkit");
            final NBTTagCompound loadedPaper = freshlyLoaded.getCompound("Paper");
            if (tag.hasKeyOfType("bukkit", 10) && loadedBukkit != null && !loadedBukkit.isEmpty()) {
                tag.getCompound("bukkit").setLong("lastPlayed", loadedBukkit.getLong("lastPlayed"));
            }
            if (tag.hasKeyOfType("Paper", 10) && loadedPaper != null && !loadedPaper.isEmpty()) {
                tag.getCompound("Paper").setLong("LastSeen", loadedPaper.getLong("LastSeen"));
            }
        }
    }
    
    private NBTTagCompound loadPlayerTag() {
        return ((WorldNBTStorage)this.server.getHandle().playerFileData).getPlayerData(this.getUniqueId().toString());
    }
}
