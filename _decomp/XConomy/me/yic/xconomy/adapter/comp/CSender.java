// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.adapter.comp;

import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import me.yic.xconomy.adapter.iSender;

public class CSender implements iSender
{
    private final CommandSender sender;
    
    public CSender(final CommandSender sender) {
        this.sender = sender;
    }
    
    @Override
    public boolean isOp() {
        return this.sender.isOp();
    }
    
    @Override
    public boolean isPlayer() {
        return this.sender instanceof Player;
    }
    
    @Override
    public CPlayer toPlayer() {
        return new CPlayer((Player)this.sender);
    }
    
    @Override
    public String getName() {
        return this.sender.getName();
    }
    
    @Override
    public void sendMessage(final String message) {
        this.sender.sendMessage(message);
    }
    
    @Override
    public void sendMessage(final String[] message) {
        this.sender.sendMessage(message);
    }
    
    @Override
    public boolean hasPermission(final String per) {
        return this.sender.hasPermission(per);
    }
}
