// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials;

import com.earth2me.essentials.libs.kyori.adventure.text.serializer.ComponentSerializer;
import net.ess3.api.IUser;
import com.earth2me.essentials.libs.kyori.adventure.platform.bukkit.BukkitAudiences;
import com.earth2me.essentials.libs.kyori.adventure.text.Component;
import com.earth2me.essentials.utils.AdventureUtil;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;

public class CommandSource
{
    protected Essentials ess;
    protected CommandSender sender;
    
    public CommandSource(final Essentials ess, final CommandSender base) {
        this.ess = ess;
        this.sender = base;
    }
    
    public final CommandSender getSender() {
        return this.sender;
    }
    
    public final Player getPlayer() {
        if (this.sender instanceof Player) {
            return (Player)this.sender;
        }
        return null;
    }
    
    public void sendTl(final String tlKey, final Object... args) {
        if (this.isPlayer()) {
            this.getUser().sendTl(tlKey, args);
            return;
        }
        final String translation = I18n.tlLiteral(tlKey, args);
        if (!translation.isEmpty()) {
            this.sendComponent(((ComponentSerializer<I, Component, String>)AdventureUtil.miniMessage()).deserialize(translation));
        }
    }
    
    public String tl(final String tlKey, final Object... args) {
        if (this.isPlayer()) {
            return this.getUser().playerTl(tlKey, args);
        }
        return I18n.tlLiteral(tlKey, args);
    }
    
    public Component tlComponent(final String tlKey, final Object... args) {
        if (this.isPlayer()) {
            return this.getUser().tlComponent(tlKey, args);
        }
        final String translation = I18n.tlLiteral(tlKey, args);
        return ((ComponentSerializer<I, Component, String>)AdventureUtil.miniMessage()).deserialize(translation);
    }
    
    public void sendComponent(final Component component) {
        final BukkitAudiences audiences = this.ess.getBukkitAudience();
        audiences.sender(this.sender).sendMessage(component);
    }
    
    public final IUser getUser() {
        if (this.sender instanceof Player) {
            return this.ess.getUser((Player)this.sender);
        }
        return null;
    }
    
    public final boolean isPlayer() {
        return this.sender instanceof Player;
    }
    
    public final CommandSender setSender(final CommandSender base) {
        return this.sender = base;
    }
    
    public void sendMessage(final String message) {
        if (!message.isEmpty()) {
            this.sender.sendMessage(message);
        }
    }
    
    public boolean isAuthorized(final String permission) {
        return !(this.sender instanceof Player) || this.getUser().isAuthorized(permission);
    }
    
    public String getSelfSelector() {
        return (this.sender instanceof Player) ? this.getPlayer().getName() : "*";
    }
    
    public String getDisplayName() {
        return (this.sender instanceof Player) ? this.getPlayer().getDisplayName() : this.getSender().getName();
    }
}
