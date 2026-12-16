// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_21_3_R2;

import com.mojang.authlib.GameProfile;
import net.minecraft.core.BlockPosition;
import net.minecraft.world.level.World;
import net.minecraft.world.entity.player.EntityHuman;

class FakeEntityHuman extends EntityHuman
{
    FakeEntityHuman(final World world, final BlockPosition blockposition, final float yaw, final GameProfile gameprofile) {
        super(world, blockposition, yaw, gameprofile);
    }
    
    public boolean b() {
        return false;
    }
    
    public boolean aa_() {
        return false;
    }
}
