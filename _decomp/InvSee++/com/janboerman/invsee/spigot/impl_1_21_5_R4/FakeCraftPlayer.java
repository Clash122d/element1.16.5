// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_21_5_R4;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.player.EntityHuman;
import java.util.Optional;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.server.level.EntityPlayer;
import org.bukkit.craftbukkit.v1_21_R4.CraftServer;
import org.bukkit.craftbukkit.v1_21_R4.entity.CraftPlayer;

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
            final Optional<NBTTagCompound> maybeBukkit = freshlyLoaded.m("bukkit");
            final Optional<NBTTagCompound> maybePaper = freshlyLoaded.m("Paper");
            final NBTTagCompound loadedBukkit;
            if (tag.b("bukkit") && maybeBukkit.isPresent() && !(loadedBukkit = maybeBukkit.get()).j()) {
                tag.m("bukkit").get().a("lastPlayed", (long)loadedBukkit.f("lastPlayed").get());
            }
            final NBTTagCompound loadedPaper;
            if (tag.b("Paper") && maybePaper.isPresent() && !(loadedPaper = maybePaper.get()).j()) {
                tag.m("Paper").get().a("LastSeen", (long)loadedPaper.f("LastSeen").get());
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
