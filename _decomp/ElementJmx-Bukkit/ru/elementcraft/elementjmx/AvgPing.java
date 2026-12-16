// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementjmx;

import java.util.Collection;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;

public class AvgPing implements AvgPingMBean
{
    @Override
    public int getAvgPing() {
        final Collection<? extends Player> players = Bukkit.getOnlinePlayers();
        if (players.isEmpty()) {
            return 0;
        }
        return (int)players.stream().mapToInt(Player::getPing).average().orElse(0.0);
    }
}
