// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_16_R3;

import com.mojang.authlib.GameProfile;
import net.minecraft.server.v1_16_R3.BlockPosition;
import net.minecraft.server.v1_16_R3.World;
import net.minecraft.server.v1_16_R3.EntityHuman;

class FakeEntityHuman extends EntityHuman
{
    FakeEntityHuman(final World world, final BlockPosition blockposition, final float yaw, final GameProfile gameprofile) {
        super(world, blockposition, yaw, gameprofile);
    }
    
    public boolean isSpectator() {
        return false;
    }
    
    public boolean isCreative() {
        return false;
    }
    
    public boolean func_184812_l_() {
        return this.isCreative();
    }
    
    public boolean func_175149_v() {
        return this.isSpectator();
    }
}
