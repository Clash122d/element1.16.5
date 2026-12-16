// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials;

import com.earth2me.essentials.libs.kyori.adventure.text.serializer.ComponentSerializer;
import org.bukkit.entity.Player;
import com.earth2me.essentials.libs.kyori.adventure.text.Component;
import com.earth2me.essentials.libs.kyori.adventure.audience.Audience;
import com.earth2me.essentials.utils.AdventureUtil;
import java.util.UUID;
import org.bukkit.command.CommandSender;
import org.bukkit.Server;
import com.earth2me.essentials.messaging.SimpleMessageRecipient;
import com.earth2me.essentials.messaging.IMessageRecipient;

public final class Console implements IMessageRecipient
{
    public static final String NAME = "Console";
    public static final String DISPLAY_NAME;
    private static Console instance;
    private final IEssentials ess;
    private final IMessageRecipient messageRecipient;
    
    private Console(final IEssentials ess) {
        this.ess = ess;
        this.messageRecipient = new SimpleMessageRecipient(ess, this);
    }
    
    public static Console getInstance() {
        return Console.instance;
    }
    
    static void setInstance(final IEssentials ess) {
        Console.instance = new Console(ess);
    }
    
    @Deprecated
    public static CommandSender getCommandSender(final Server server) throws Exception {
        return (CommandSender)server.getConsoleSender();
    }
    
    public CommandSender getCommandSender() {
        return (CommandSender)this.ess.getServer().getConsoleSender();
    }
    
    @Override
    public String getName() {
        return "Console";
    }
    
    @Override
    public UUID getUUID() {
        return null;
    }
    
    @Override
    public String getDisplayName() {
        return Console.DISPLAY_NAME;
    }
    
    @Override
    public void sendMessage(final String message) {
        this.getCommandSender().sendMessage(message);
    }
    
    @Override
    public void sendTl(final String tlKey, final Object... args) {
        final String translation = I18n.tlLiteral(tlKey, args);
        if (translation.isEmpty()) {
            return;
        }
        final Audience consoleAudience = ((Essentials)this.ess).getBukkitAudience().sender(this.getCommandSender());
        final Component component = ((ComponentSerializer<I, Component, String>)AdventureUtil.miniMessage()).deserialize(translation);
        consoleAudience.sendMessage(component);
    }
    
    @Override
    public String tlSender(final String tlKey, final Object... args) {
        return I18n.tlLiteral(tlKey, args);
    }
    
    @Override
    public boolean isReachable() {
        return true;
    }
    
    @Override
    public MessageResponse sendMessage(final IMessageRecipient recipient, final String message) {
        return this.messageRecipient.sendMessage(recipient, message);
    }
    
    @Override
    public MessageResponse onReceiveMessage(final IMessageRecipient sender, final String message) {
        return this.messageRecipient.onReceiveMessage(sender, message);
    }
    
    @Override
    public IMessageRecipient getReplyRecipient() {
        return this.messageRecipient.getReplyRecipient();
    }
    
    @Override
    public void setReplyRecipient(final IMessageRecipient recipient) {
        this.messageRecipient.setReplyRecipient(recipient);
    }
    
    @Override
    public boolean isHiddenFrom(final Player player) {
        return false;
    }
    
    static {
        DISPLAY_NAME = I18n.tlLiteral("consoleName", new Object[0]);
    }
}
