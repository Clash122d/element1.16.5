// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.paperplatform.paper;

import java.util.Objects;
import net.kyori.adventure.audience.Audience;
import ru.cwcode.commands.paperplatform.PaperMain;
import ru.cwcode.cwutils.confirmable.ConfirmAPI;
import ru.cwcode.cwutils.messages.TargetableMessageReturn;
import org.bukkit.entity.Player;
import net.kyori.adventure.text.Component;
import org.bukkit.command.CommandSender;
import ru.cwcode.commands.api.Sender;

public class PaperSender implements Sender
{
    CommandSender sender;
    
    public CommandSender getCommandSender() {
        return this.sender;
    }
    
    public PaperSender(final CommandSender sender) {
        this.sender = sender;
    }
    
    @Override
    public boolean hasPermission(final String str) {
        return this.sender.hasPermission(str);
    }
    
    @Override
    public String getName() {
        return this.sender.getName();
    }
    
    @Override
    public void sendMessage(final Component line) {
        this.sender.sendMessage(line);
    }
    
    @Override
    public boolean isPlayer() {
        return this.sender instanceof Player;
    }
    
    @Override
    public void sendMessage(final TargetableMessageReturn targetable) {
        this.sender.sendMessage(targetable.getMessage(this.sender));
    }
    
    @Override
    public void sendMessage(final String message) {
        this.sender.sendMessage((Component)Component.text(message));
    }
    
    @Override
    public void confirm(final String confirmableString, final long timeToConfirm, final Runnable onConfirm, final Runnable onExpired) {
        ConfirmAPI.requestBuilder(this.sender, confirmableString, timeToConfirm).success(onConfirm).expired(onExpired).register(PaperMain.plugin);
    }
    
    @Override
    public Audience getAudience() {
        return (Audience)this.sender;
    }
    
    public Player getPlayer() {
        return (Player)this.sender;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final PaperSender that = (PaperSender)o;
        return Objects.equals(this.sender, that.sender);
    }
    
    @Override
    public int hashCode() {
        return (this.sender != null) ? this.sender.hashCode() : 0;
    }
}
