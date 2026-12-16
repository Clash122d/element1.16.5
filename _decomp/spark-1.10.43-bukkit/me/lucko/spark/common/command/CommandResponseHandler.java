// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.common.command;

import me.lucko.spark.lib.adventure.text.ComponentBuilder;
import me.lucko.spark.lib.adventure.text.format.TextDecoration;
import me.lucko.spark.lib.adventure.text.format.TextColor;
import me.lucko.spark.lib.adventure.text.format.NamedTextColor;
import me.lucko.spark.lib.adventure.text.ComponentLike;
import me.lucko.spark.lib.adventure.text.JoinConfiguration;
import me.lucko.spark.lib.adventure.text.Component;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Set;
import java.util.function.Consumer;
import me.lucko.spark.common.command.sender.CommandSender;
import me.lucko.spark.common.SparkPlatform;
import me.lucko.spark.lib.adventure.text.TextComponent;

public class CommandResponseHandler
{
    private static final TextComponent PREFIX;
    private final SparkPlatform platform;
    private final CommandSender sender;
    private String commandPrimaryAlias;
    
    public CommandResponseHandler(final SparkPlatform platform, final CommandSender sender) {
        this.platform = platform;
        this.sender = sender;
    }
    
    public void setCommandPrimaryAlias(final String commandPrimaryAlias) {
        this.commandPrimaryAlias = commandPrimaryAlias;
    }
    
    public CommandSender sender() {
        return this.sender;
    }
    
    public void allSenders(final Consumer<? super CommandSender> action) {
        if (this.commandPrimaryAlias == null) {
            throw new IllegalStateException("Command alias has not been set!");
        }
        final Set<CommandSender> senders = this.platform.getPlugin().getCommandSenders().filter(s -> {
            final boolean b;
            if (!s.hasPermission("spark")) {
                if (!s.hasPermission("spark." + this.commandPrimaryAlias)) {
                    return b;
                }
            }
            return b;
        }).collect((Collector<? super CommandSender, ?, Set<CommandSender>>)Collectors.toSet());
        senders.add(this.sender);
        senders.forEach(action);
    }
    
    public void reply(final Component message) {
        this.sender.sendMessage(message);
    }
    
    public void reply(final Iterable<Component> message) {
        final Component joinedMsg = Component.join(JoinConfiguration.separator(Component.newline()), message);
        this.sender.sendMessage(joinedMsg);
    }
    
    public void broadcast(final Component message) {
        if (this.platform.shouldBroadcastResponse()) {
            this.allSenders(sender -> sender.sendMessage(message));
        }
        else {
            this.reply(message);
        }
    }
    
    public void broadcast(final Iterable<Component> message) {
        if (this.platform.shouldBroadcastResponse()) {
            final Component joinedMsg = Component.join(JoinConfiguration.separator(Component.newline()), message);
            this.allSenders(sender -> sender.sendMessage(joinedMsg));
        }
        else {
            this.reply(message);
        }
    }
    
    public void replyPrefixed(final Component message) {
        this.reply(applyPrefix(message));
    }
    
    public void broadcastPrefixed(final Component message) {
        this.broadcast(applyPrefix(message));
    }
    
    public static Component applyPrefix(final Component message) {
        return CommandResponseHandler.PREFIX.append(message);
    }
    
    static {
        PREFIX = ((ComponentBuilder<TextComponent, B>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)Component.text()).color((TextColor)NamedTextColor.GRAY)).append(Component.text("[", NamedTextColor.DARK_GRAY))).append(Component.text("\u26a1", NamedTextColor.YELLOW, TextDecoration.BOLD))).append(Component.text("]", NamedTextColor.DARK_GRAY))).append(Component.text(" "))).build();
    }
}
