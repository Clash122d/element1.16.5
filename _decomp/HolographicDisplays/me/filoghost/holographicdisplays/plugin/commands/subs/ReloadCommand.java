// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.commands.subs;

import org.bukkit.event.Event;
import me.filoghost.holographicdisplays.plugin.event.HolographicDisplaysReloadEvent;
import org.bukkit.Bukkit;
import org.bukkit.command.ConsoleCommandSender;
import me.filoghost.holographicdisplays.plugin.format.ColorScheme;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.logging.ErrorCollector;
import me.filoghost.holographicdisplays.plugin.log.PrintableErrorCollector;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.sub.SubCommandContext;
import org.bukkit.command.CommandSender;
import me.filoghost.holographicdisplays.plugin.HolographicDisplays;
import me.filoghost.holographicdisplays.plugin.commands.HologramSubCommand;

public class ReloadCommand extends HologramSubCommand
{
    private final HolographicDisplays holographicDisplays;
    
    public ReloadCommand(final HolographicDisplays holographicDisplays) {
        super("reload", new String[0]);
        this.setDescription("Reloads the plugin, including the configuration and the holograms.");
        this.holographicDisplays = holographicDisplays;
    }
    
    @Override
    public void execute(final CommandSender sender, final String[] args, final SubCommandContext context) {
        final PrintableErrorCollector errorCollector = new PrintableErrorCollector();
        this.holographicDisplays.load(errorCollector);
        if (!errorCollector.hasErrors()) {
            sender.sendMessage(ColorScheme.PRIMARY + "Plugin reloaded successfully.");
        }
        else {
            errorCollector.logToConsole();
            sender.sendMessage(ColorScheme.ERROR + "Plugin reloaded with " + errorCollector.getErrorsCount() + " error(s).");
            if (!(sender instanceof ConsoleCommandSender)) {
                sender.sendMessage(ColorScheme.ERROR + "Check the console for the details.");
            }
        }
        Bukkit.getPluginManager().callEvent((Event)new HolographicDisplaysReloadEvent());
    }
}
