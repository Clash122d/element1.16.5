// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_21_3_R2;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.player.EntityHuman;
import java.util.Optional;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.server.level.EntityPlayer;
import org.bukkit.craftbukkit.v1_21_R2.CraftServer;
import org.bukkit.craftbukkit.v1_21_R2.entity.CraftPlayer;

public class FakeCraftPlayer extends CraftPlayer
{
    public FakeCraftPlayer(final CraftServer server, final FakeEntityPlayer entity) {
        super(server, (EntityPlayer)entity);
    }
    
    public void setExtraData(final NBTTagCompound tag) {
        super.setExtraData(tag);
        final Optional<NBTTagCompound> maybeFreshlyLoaded = this.loadPlayerTag();
        if (maybeFreshlyLoaded.isPresent()) {
            final NBTTagCompound freshlyLoaded = maybeFreshlyLoaded.get();
            final NBTTagCompound loadedBukkit = freshlyLoaded.p("bukkit");
            final NBTTagCompound loadedPaper = freshlyLoaded.p("Paper");
            if (tag.b("bukkit", 10) && loadedBukkit != null && !loadedBukkit.g()) {
                tag.p("bukkit").a("lastPlayed", loadedBukkit.i("lastPlayed"));
            }
            if (tag.b("Paper", 10) && loadedPaper != null && !loadedPaper.g()) {
                tag.p("Paper").a("LastSeen", loadedPaper.i("LastSeen"));
            }
        }
    }
    
    private Optional<NBTTagCompound> loadPlayerTag() {
        return this.server.getHandle().t.load(this.getName(), this.getUniqueId().toString());
    }
    
    public FakeEntityPlayer getHandle() {
        return (FakeEntityPlayer)this.entity;
    }
}
