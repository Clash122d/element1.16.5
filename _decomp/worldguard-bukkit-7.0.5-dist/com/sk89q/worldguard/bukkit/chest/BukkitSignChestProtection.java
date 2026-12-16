// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.chest;

import org.bukkit.block.BlockState;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldguard.LocalPlayer;
import org.bukkit.block.Sign;
import com.sk89q.worldguard.chest.SignChestProtection;

public class BukkitSignChestProtection extends SignChestProtection
{
    private Boolean isProtectedSign(final Sign sign, final LocalPlayer player) {
        if (!sign.getLine(0).equalsIgnoreCase("[Lock]")) {
            return null;
        }
        if (player == null) {
            return true;
        }
        final String name = player.getName();
        return !name.equalsIgnoreCase(sign.getLine(1).trim()) && !name.equalsIgnoreCase(sign.getLine(2).trim()) && !name.equalsIgnoreCase(sign.getLine(3).trim());
    }
    
    @Override
    public Boolean isProtectedSign(final Location block, final LocalPlayer player) {
        final BlockState state = BukkitAdapter.adapt(block).getBlock().getState();
        if (!(state instanceof Sign)) {
            return null;
        }
        return this.isProtectedSign((Sign)state, player);
    }
}
