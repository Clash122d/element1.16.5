// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.spigot.warpeffects;

import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.Effect;
import org.bukkit.entity.Player;
import com.sekwah.advancedportals.spigot.connector.container.SpigotPlayerContainer;
import com.sekwah.advancedportals.core.connector.containers.PlayerContainer;
import com.sekwah.advancedportals.core.effect.WarpEffect;

public class EnderWarpEffect implements WarpEffect.Visual, WarpEffect.Sound
{
    @Override
    public void onWarpSound(final PlayerContainer playerContainer, final WarpEffect.Action action) {
        if (playerContainer instanceof final SpigotPlayerContainer spigotPlayerContainer) {
            final Player player = spigotPlayerContainer.getPlayer();
            player.getWorld().playSound(player.getLocation(), "entity.enderman.teleport", 1.0f, 1.0f);
        }
    }
    
    @Override
    public void onWarpVisual(final PlayerContainer playerContainer, final WarpEffect.Action action) {
        if (playerContainer instanceof final SpigotPlayerContainer spigotPlayerContainer) {
            final Player player = spigotPlayerContainer.getPlayer();
            final World world = player.getWorld();
            final Location loc = player.getLocation().clone();
            for (int i = 0; i < 10; ++i) {
                world.playEffect(loc, Effect.ENDER_SIGNAL, 0);
            }
            loc.add(0.0, 1.0, 0.0);
            for (int i = 0; i < 10; ++i) {
                world.playEffect(loc, Effect.ENDER_SIGNAL, 0);
            }
        }
    }
}
