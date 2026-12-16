// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_20_4_R3;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.player.EntityHuman;
import org.bukkit.craftbukkit.v1_20_R3.CraftServer;
import org.bukkit.craftbukkit.v1_20_R3.entity.CraftHumanEntity;

public class FakeCraftHumanEntity extends CraftHumanEntity
{
    public FakeCraftHumanEntity(final CraftServer server, final FakeEntityHuman entity) {
        super(server, (EntityHuman)entity);
    }
    
    public FakeEntityHuman getHandle() {
        return (FakeEntityHuman)this.entity;
    }
}
