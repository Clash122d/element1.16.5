// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_18_2_R2;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.server.level.EntityPlayer;
import org.bukkit.craftbukkit.v1_18_R2.CraftServer;
import org.bukkit.craftbukkit.v1_18_R2.entity.CraftPlayer;

public class FakeCraftPlayer extends CraftPlayer
{
    public FakeCraftPlayer(final CraftServer server, final EntityPlayer entity) {
        super(server, entity);
    }
    
    public void setExtraData(final NBTTagCompound tag) {
        super.setExtraData(tag);
        final NBTTagCompound freshlyLoaded = this.loadPlayerTag();
        if (freshlyLoaded != null) {
            final NBTTagCompound loadedBukkit = freshlyLoaded.p("bukkit");
            final NBTTagCompound loadedPaper = freshlyLoaded.p("Paper");
            if (tag.b("bukkit", 10) && loadedBukkit != null && !loadedBukkit.f()) {
                tag.p("bukkit").a("lastPlayed", loadedBukkit.i("lastPlayed"));
            }
            if (tag.b("Paper", 10) && loadedPaper != null && !loadedPaper.f()) {
                tag.p("Paper").a("LastSeen", loadedPaper.i("LastSeen"));
            }
        }
    }
    
    private NBTTagCompound loadPlayerTag() {
        return this.server.getHandle().r.getPlayerData(this.getUniqueId().toString());
    }
}
