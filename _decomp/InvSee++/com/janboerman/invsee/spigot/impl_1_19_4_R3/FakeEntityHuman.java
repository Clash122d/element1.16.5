// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_19_4_R3;

import net.minecraft.nbt.NBTTagCompound;
import com.mojang.authlib.GameProfile;
import net.minecraft.core.BlockPosition;
import net.minecraft.world.level.World;
import net.minecraft.world.entity.player.EntityHuman;

class FakeEntityHuman extends EntityHuman
{
    FakeEntityHuman(final World world, final BlockPosition blockposition, final float yaw, final GameProfile gameprofile) {
        super(world, blockposition, yaw, gameprofile);
    }
    
    public boolean f() {
        return false;
    }
    
    public boolean F_() {
        return false;
    }
    
    public void a(final NBTTagCompound tag) {
        super.a(tag);
    }
}
