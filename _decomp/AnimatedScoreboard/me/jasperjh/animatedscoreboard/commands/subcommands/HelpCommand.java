// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.commands.subcommands;

import net.md_5.bungee.api.chat.ClickEvent;
import org.bukkit.entity.Player;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.ChatColor;
import me.jasperjh.animatedscoreboard.commands.data.PlaceholderData;
import org.bukkit.command.CommandSender;
import me.jasperjh.animatedscoreboard.commands.data.SubCommandExecutor;

public class HelpCommand implements SubCommandExecutor
{
    @Override
    public void run(final CommandSender sender, final String label, final String[] args, final PlaceholderData placeholderData) {
        final TextComponent message = new TextComponent(ChatColor.YELLOW + "AnimatedScoreboard help: ");
        final TextComponent click = new TextComponent("(Click for command)");
        click.setColor(net.md_5.bungee.api.ChatColor.GRAY);
        message.addExtra((BaseComponent)click);
        this.send(sender, message);
        this.send(sender, "help", "Shows this help message");
        this.send(sender, "info", "Show some information about the plugin");
        this.send(sender, "reload", "Reload the configs");
        this.send(sender, "toggle [on|off] [player]", "Toggle the scoreboard on or off (for someone)");
        this.send(sender, "list", "List off all the scoreboards");
        this.send(sender, "switch <scoreboard> [player]", "Switch the scoreboard (of someone else)");
        this.send(sender, "debug", "Send a debug message");
    }
    
    private void send(final CommandSender commandSender, final TextComponent textComponent) {
        if (commandSender instanceof Player) {
            ((Player)commandSender).spigot().sendMessage((BaseComponent)textComponent);
        }
        else {
            commandSender.sendMessage(textComponent.toLegacyText());
        }
    }
    
    private void send(final CommandSender sender, final String command, final String help) {
        final TextComponent message = new TextComponent(TextComponent.fromLegacyText(ChatColor.YELLOW + " /asb " + command + ChatColor.GRAY + " - " + ChatColor.AQUA + help));
        message.setClickEvent(new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND, "/asb " + command));
        this.send(sender, message);
    }
}
