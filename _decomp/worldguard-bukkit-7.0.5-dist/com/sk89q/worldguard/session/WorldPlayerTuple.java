// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.session;

import com.sk89q.worldguard.LocalPlayer;
import com.sk89q.worldedit.world.World;

public class WorldPlayerTuple
{
    private final World world;
    private final LocalPlayer player;
    
    public WorldPlayerTuple(final World world, final LocalPlayer player) {
        this.world = world;
        this.player = player;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final WorldPlayerTuple that = (WorldPlayerTuple)o;
        return this.player.equals(that.player) && this.world.equals((Object)that.world);
    }
    
    public LocalPlayer getPlayer() {
        return this.player;
    }
    
    public World getWorld() {
        return this.world;
    }
    
    @Override
    public int hashCode() {
        int result = this.world.hashCode();
        result = 31 * result + this.player.hashCode();
        return result;
    }
}
