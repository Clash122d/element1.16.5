// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bungee.command;

import net.skinsrestorer.shared.commands.library.CommandUtils;
import net.skinsrestorer.shared.commands.library.SRRegisterPayload;
import net.skinsrestorer.bungee.wrapper.WrapperBungee;
import net.md_5.bungee.api.CommandSender;
import net.skinsrestorer.shared.commands.library.CommandExecutor;
import net.md_5.bungee.api.plugin.TabExecutor;
import net.md_5.bungee.api.plugin.Command;

public class SRBungeeCommand extends Command implements TabExecutor
{
    private final CommandExecutor<CommandSender> executor;
    private final WrapperBungee wrapper;
    
    public SRBungeeCommand(final SRRegisterPayload<CommandSender> payload, final WrapperBungee wrapper) {
        super(payload.meta().rootName(), (String)null, payload.meta().aliases());
        this.executor = payload.executor();
        this.wrapper = wrapper;
    }
    
    public void execute(final CommandSender sender, final String[] args) {
        this.executor.execute(this.wrapper.commandSender(sender), CommandUtils.joinCommand(this.getName(), args));
    }
    
    public Iterable<String> onTabComplete(final CommandSender sender, final String[] args) {
        return this.executor.tabComplete(this.wrapper.commandSender(sender), CommandUtils.joinCommand(this.getName(), args)).join();
    }
    
    public boolean hasPermission(final CommandSender sender) {
        return this.executor.hasPermission(this.wrapper.commandSender(sender));
    }
}
