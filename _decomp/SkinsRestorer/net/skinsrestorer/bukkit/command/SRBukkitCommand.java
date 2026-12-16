// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bukkit.command;

import net.skinsrestorer.shared.commands.library.CommandUtils;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import java.util.List;
import java.util.Arrays;
import net.skinsrestorer.shared.commands.library.SRRegisterPayload;
import net.skinsrestorer.shared.commands.library.SRCommandMeta;
import net.skinsrestorer.bukkit.wrapper.WrapperBukkit;
import org.bukkit.command.CommandSender;
import net.skinsrestorer.shared.commands.library.CommandExecutor;
import org.bukkit.plugin.Plugin;
import org.bukkit.command.PluginIdentifiableCommand;
import org.bukkit.command.Command;

public class SRBukkitCommand extends Command implements PluginIdentifiableCommand
{
    private final Plugin plugin;
    private final CommandExecutor<CommandSender> executor;
    private final WrapperBukkit wrapper;
    private final SRCommandMeta meta;
    
    public SRBukkitCommand(final SRRegisterPayload<CommandSender> payload, final Plugin plugin, final WrapperBukkit wrapper) {
        super(payload.meta().rootName(), "", "", (List)Arrays.asList(payload.meta().aliases()));
        this.plugin = plugin;
        this.wrapper = wrapper;
        this.executor = payload.executor();
        this.meta = payload.meta();
    }
    
    public boolean execute(@NotNull final CommandSender sender, @NotNull final String commandLabel, @NotNull final String[] args) {
        this.executor.execute(this.wrapper.commandSender(sender), CommandUtils.joinCommand(commandLabel, args));
        return true;
    }
    
    @NotNull
    public List<String> tabComplete(@NotNull final CommandSender sender, @NotNull final String alias, @NotNull final String[] args) throws IllegalArgumentException {
        return this.executor.tabComplete(this.wrapper.commandSender(sender), CommandUtils.joinCommand(alias, args)).join();
    }
    
    public boolean testPermissionSilent(@NotNull final CommandSender target) {
        return this.executor.hasPermission(this.wrapper.commandSender(target));
    }
    
    public Plugin getPlugin() {
        return this.plugin;
    }
    
    public CommandExecutor<CommandSender> getExecutor() {
        return this.executor;
    }
    
    public SRCommandMeta getMeta() {
        return this.meta;
    }
}
