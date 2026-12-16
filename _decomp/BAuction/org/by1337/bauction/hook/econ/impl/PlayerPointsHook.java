// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.hook.econ.impl;

import java.util.UUID;
import org.black_ixx.playerpoints.PlayerPoints;
import org.bukkit.Bukkit;
import org.black_ixx.playerpoints.PlayerPointsAPI;
import org.by1337.bauction.hook.econ.EconomyHook;

public class PlayerPointsHook implements EconomyHook
{
    private final PlayerPointsAPI ppAPI;
    
    public PlayerPointsHook() {
        if (!Bukkit.getPluginManager().isPluginEnabled("PlayerPoints")) {
            throw new UnsupportedOperationException("PlayerPoints plugin not found!");
        }
        this.ppAPI = PlayerPoints.getInstance().getAPI();
    }
    
    @Override
    public double getBalance(final UUID uuid) {
        return this.ppAPI.look(uuid);
    }
    
    @Override
    public void withdrawPlayer(final UUID uuid, final double count) {
        this.ppAPI.take(uuid, (int)count);
    }
    
    @Override
    public void depositPlayer(final UUID uuid, final double count) {
        this.ppAPI.give(uuid, (int)count);
    }
}
