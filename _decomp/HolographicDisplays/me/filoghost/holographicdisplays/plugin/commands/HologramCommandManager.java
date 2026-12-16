// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.commands;

import java.util.logging.Level;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.permissions.Permissible;
import me.filoghost.holographicdisplays.plugin.format.ColorScheme;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.CommandContext;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.ClickEvent;
import me.filoghost.holographicdisplays.plugin.commands.subs.QuickEditCommand;
import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.api.chat.ComponentBuilder;
import org.bukkit.entity.Player;
import me.filoghost.holographicdisplays.plugin.config.Settings;
import me.filoghost.holographicdisplays.plugin.internal.hologram.InternalHologram;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.sub.SubCommandContext;
import java.util.Iterator;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.sub.SubCommand;
import me.filoghost.holographicdisplays.plugin.commands.subs.DebugCommand;
import me.filoghost.holographicdisplays.plugin.commands.subs.InfoCommand;
import me.filoghost.holographicdisplays.plugin.commands.subs.ReadImageCommand;
import me.filoghost.holographicdisplays.plugin.commands.subs.ReadTextCommand;
import me.filoghost.holographicdisplays.plugin.commands.subs.InsertLineCommand;
import me.filoghost.holographicdisplays.plugin.commands.subs.SetLineCommand;
import me.filoghost.holographicdisplays.plugin.commands.subs.RemoveLineCommand;
import me.filoghost.holographicdisplays.plugin.commands.subs.ReloadCommand;
import me.filoghost.holographicdisplays.plugin.commands.subs.CopyCommand;
import me.filoghost.holographicdisplays.plugin.commands.subs.AlignCommand;
import me.filoghost.holographicdisplays.plugin.commands.subs.MoveHereCommand;
import me.filoghost.holographicdisplays.plugin.commands.subs.TeleportCommand;
import me.filoghost.holographicdisplays.plugin.commands.subs.NearCommand;
import me.filoghost.holographicdisplays.plugin.commands.subs.ListCommand;
import me.filoghost.holographicdisplays.plugin.commands.subs.EditCommand;
import me.filoghost.holographicdisplays.plugin.commands.subs.DeleteCommand;
import me.filoghost.holographicdisplays.plugin.commands.subs.CreateCommand;
import me.filoghost.holographicdisplays.plugin.commands.subs.AddLineCommand;
import java.util.ArrayList;
import me.filoghost.holographicdisplays.plugin.HolographicDisplays;
import me.filoghost.holographicdisplays.plugin.commands.subs.HelpCommand;
import java.util.List;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.sub.SubCommandManager;

public class HologramCommandManager extends SubCommandManager
{
    private final String pluginVersion;
    private final List<HologramSubCommand> subCommands;
    private final HelpCommand helpCommand;
    
    public HologramCommandManager(final HolographicDisplays holographicDisplays, final InternalHologramEditor hologramEditor) {
        this.setName("holograms");
        this.pluginVersion = holographicDisplays.getDescription().getVersion();
        this.helpCommand = new HelpCommand(this);
        (this.subCommands = new ArrayList<HologramSubCommand>()).add(new AddLineCommand(this, hologramEditor));
        this.subCommands.add(new CreateCommand(hologramEditor));
        this.subCommands.add(new DeleteCommand(hologramEditor));
        this.subCommands.add(new EditCommand(this, hologramEditor));
        this.subCommands.add(new ListCommand(hologramEditor));
        this.subCommands.add(new NearCommand(hologramEditor));
        this.subCommands.add(new TeleportCommand(hologramEditor));
        this.subCommands.add(new MoveHereCommand(hologramEditor));
        this.subCommands.add(new AlignCommand(hologramEditor));
        this.subCommands.add(new CopyCommand(hologramEditor));
        this.subCommands.add(new ReloadCommand(holographicDisplays));
        this.subCommands.add(new RemoveLineCommand(this, hologramEditor));
        this.subCommands.add(new SetLineCommand(this, hologramEditor));
        this.subCommands.add(new InsertLineCommand(this, hologramEditor));
        this.subCommands.add(new ReadTextCommand(hologramEditor));
        this.subCommands.add(new ReadImageCommand(hologramEditor));
        this.subCommands.add(new InfoCommand(this, hologramEditor));
        this.subCommands.add(new DebugCommand());
        this.subCommands.add(this.helpCommand);
    }
    
    @Override
    protected SubCommand getSubCommandByName(final String name) {
        for (final HologramSubCommand subCommand : this.subCommands) {
            if (subCommand.getName().equalsIgnoreCase(name)) {
                return subCommand;
            }
            for (final String alias : subCommand.getAliases()) {
                if (alias.equalsIgnoreCase(name)) {
                    return subCommand;
                }
            }
        }
        return null;
    }
    
    public void sendQuickEditCommands(final SubCommandContext commandContext, final InternalHologram hologram) {
        if (!Settings.quickEditCommands) {
            return;
        }
        if (!(commandContext.getSender() instanceof Player)) {
            return;
        }
        final ComponentBuilder message = new ComponentBuilder("EDIT LINES:").color(ChatColor.GRAY).bold(true).append("  ", ComponentBuilder.FormatRetention.NONE);
        for (final HologramSubCommand subCommand : this.subCommands) {
            if (!(subCommand instanceof QuickEditCommand)) {
                continue;
            }
            final QuickEditCommand quickEditCommand = (QuickEditCommand)subCommand;
            String usageArgs = subCommand.getUsageArgs();
            if (usageArgs != null && usageArgs.contains(" ")) {
                usageArgs = usageArgs.substring(usageArgs.indexOf(" ") + 1);
            }
            else {
                usageArgs = "";
            }
            final String usage = "/" + commandContext.getRootLabel() + " " + subCommand.getName() + " " + hologram.getName() + " ";
            message.append("[" + quickEditCommand.getActionName() + "]").color(ChatColor.DARK_AQUA).event(new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND, usage)).event(new HoverEvent(HoverEvent.Action.SHOW_TEXT, TextComponent.fromLegacyText(ChatColor.GRAY + "Click to insert in chat the highlighted part of the command:\n" + ChatColor.YELLOW + usage + ChatColor.DARK_GRAY + usageArgs)));
            message.append("  ", ComponentBuilder.FormatRetention.NONE);
        }
        ((Player)commandContext.getSender()).spigot().sendMessage(message.create());
    }
    
    public Iterable<HologramSubCommand> getSubCommands() {
        return this.subCommands;
    }
    
    @Override
    protected void sendNoArgsMessage(final CommandContext context) {
        final CommandSender sender = context.getSender();
        sender.sendMessage(ColorScheme.PRIMARY_DARK + "Server is running " + ColorScheme.PRIMARY + "Holographic Displays " + ColorScheme.PRIMARY_DARK + "v" + this.pluginVersion + " by " + ColorScheme.PRIMARY + "filoghost");
        if (this.helpCommand.hasPermission((Permissible)sender)) {
            sender.sendMessage(ColorScheme.PRIMARY_DARK + "Commands: " + ColorScheme.PRIMARY + this.helpCommand.getFullUsageText(context));
        }
    }
    
    @Override
    protected void sendSubCommandDefaultPermissionMessage(final SubCommandContext context) {
        context.getSender().sendMessage(ColorScheme.ERROR + "You don't have permission for this sub-command.");
    }
    
    @Override
    protected void sendUnknownSubCommandMessage(final SubCommandContext context) {
        context.getSender().sendMessage(ColorScheme.ERROR + "Unknown sub-command. Type \"" + this.helpCommand.getFullUsageText(context) + "\" for a list of commands.");
    }
    
    @Override
    protected void sendSubCommandUsage(final SubCommandContext context) {
        context.getSender().sendMessage(ColorScheme.ERROR + "Usage: /" + context.getRootLabel() + " " + context.getSubLabel() + " " + context.getSubCommand().getUsageArgs());
    }
    
    @Override
    protected void sendExecutionErrorMessage(final CommandContext context, final String errorMessage) {
        context.getSender().sendMessage(ColorScheme.ERROR + errorMessage);
    }
    
    @Override
    protected void handleUnexpectedException(final CommandContext context, final Throwable t) {
        Bukkit.getLogger().log(Level.SEVERE, "Unhandled exception while executing /" + context.getRootLabel(), t);
        context.getSender().sendMessage(ColorScheme.ERROR + "Internal error while executing command. Please look on the console for more details.");
    }
}
