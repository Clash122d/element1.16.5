// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_12_R1;

import com.mojang.authlib.GameProfile;
import net.minecraft.server.v1_12_R1.World;
import net.minecraft.server.v1_12_R1.EntityHuman;

class FakeEntityHuman extends EntityHuman
{
    FakeEntityHuman(final World world, final GameProfile gameprofile) {
        super(world, gameprofile);
    }
    
    public boolean isSpectator() {
        return false;
    }
    
    public boolean z() {
        return false;
    }
}
