// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_21_5_R4;

import javax.annotation.Nullable;
import net.minecraft.world.level.EnumGamemode;
import com.mojang.authlib.GameProfile;
import net.minecraft.core.BlockPosition;
import net.minecraft.world.level.World;
import net.minecraft.world.entity.player.EntityHuman;

class FakeEntityHuman extends EntityHuman
{
    FakeEntityHuman(final World world, final BlockPosition blockposition, final float yaw, final GameProfile gameprofile) {
        super(world, blockposition, yaw, gameprofile);
    }
    
    @Nullable
    public EnumGamemode a() {
        return null;
    }
    
    public boolean gz() {
        return false;
    }
    
    public boolean ak() {
        return false;
    }
}
