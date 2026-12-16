// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.adapter.comp;

import org.bukkit.plugin.Plugin;
import me.yic.xconomy.XConomy;
import org.bukkit.Bukkit;
import java.util.UUID;
import org.bukkit.entity.Player;
import me.yic.xconomy.adapter.iPlayer;

public class CPlayer implements iPlayer
{
    private final Player player;
    
    public CPlayer(final Player player) {
        this.player = player;
    }
    
    public CPlayer(final UUID uuid) {
        this.player = Bukkit.getPlayer(uuid);
    }
    
    @Override
    public boolean isOp() {
        return this.player.isOp();
    }
    
    @Override
    public void kickPlayer(final String reason) {
        Bukkit.getScheduler().runTask((Plugin)XConomy.getInstance(), () -> this.player.kickPlayer(reason));
    }
    
    @Override
    public void sendMessage(final String message) {
        this.player.sendMessage(message);
    }
    
    @Override
    public void sendMessage(final String[] message) {
        this.player.sendMessage(message);
    }
    
    @Override
    public boolean hasPermission(final String per) {
        return this.player.hasPermission(per);
    }
    
    @Override
    public UUID getUniqueId() {
        return this.player.getUniqueId();
    }
    
    @Override
    public String getName() {
        return this.player.getName();
    }
    
    @Override
    public boolean isOnline() {
        return this.player != null && this.player.isOnline();
    }
}
