// 
// Decompiled by Procyon v0.6.0
// 

package com.dbsoftwares.djp.spigot.commands;

import java.util.Iterator;
import com.dbsoftwares.commandapi.command.SubCommand;
import org.bukkit.command.CommandSender;
import com.dbsoftwares.djp.utils.Utils;
import com.dbsoftwares.commandapi.utils.MessageConfig;
import com.dbsoftwares.djp.spigot.commands.subcommands.toggle.ToggleMessageSubCommand;
import com.dbsoftwares.djp.spigot.commands.subcommands.toggle.ToggleFireworkSubCommand;
import com.dbsoftwares.djp.spigot.commands.subcommands.toggle.ToggleSoundSubCommand;
import com.dbsoftwares.djp.spigot.commands.subcommands.LeaveSoundSubCommand;
import com.dbsoftwares.djp.spigot.commands.subcommands.JoinSoundSubCommand;
import com.dbsoftwares.djp.spigot.commands.subcommands.ListSoundsSubCommand;
import com.dbsoftwares.djp.spigot.commands.subcommands.SetSlotGroupSubCommand;
import com.dbsoftwares.djp.spigot.commands.subcommands.toggle.ToggleSubCommand;
import com.dbsoftwares.djp.spigot.commands.subcommands.toggle.DisableSubCommand;
import com.dbsoftwares.djp.spigot.commands.subcommands.toggle.EnableSubCommand;
import com.dbsoftwares.djp.spigot.commands.subcommands.ReloadSubCommand;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Lists;
import com.dbsoftwares.commandapi.command.MainSpigotCommand;

public class DJCommand extends MainSpigotCommand
{
    public DJCommand() {
        super("donatorjoin", Lists.newArrayList((Object[])new String[] { "dj", "djp", "donatorjoinplus" }));
        this.subCommands.add(new ReloadSubCommand());
        this.subCommands.add(new EnableSubCommand());
        this.subCommands.add(new DisableSubCommand());
        this.subCommands.add(new ToggleSubCommand());
        this.subCommands.add(new SetSlotGroupSubCommand());
        this.subCommands.add(new ListSoundsSubCommand());
        this.subCommands.add(new JoinSoundSubCommand());
        this.subCommands.add(new LeaveSoundSubCommand());
        this.subCommands.add(new ToggleSoundSubCommand());
        this.subCommands.add(new ToggleFireworkSubCommand());
        this.subCommands.add(new ToggleMessageSubCommand());
        this.loadMessageConfig();
    }
    
    private void loadMessageConfig() {
        final MessageConfig messageConfig = new MessageConfig();
        messageConfig.setNoPermissionMessage(Utils.getMessage("no-perm"));
        messageConfig.setUsageMessage(Utils.getMessage("usage"));
        this.setMessageConfig(messageConfig);
    }
    
    @Override
    public void onExecute(final CommandSender sender, final String[] args) {
        if (args.length != 0) {
            for (final SubCommand subCommand : this.subCommands) {
                if (subCommand.execute(sender, args, this.getMessageConfig())) {
                    return;
                }
            }
        }
        sender.sendMessage(Utils.getMessage("help"));
    }
}
