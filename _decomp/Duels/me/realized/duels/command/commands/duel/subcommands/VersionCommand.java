// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.command.commands.duel.subcommands;

import org.bukkit.plugin.PluginDescriptionFile;
import org.bukkit.entity.Player;
import net.md_5.bungee.api.chat.ClickEvent;
import me.realized.duels.util.TextBuilder;
import me.realized.duels.util.StringUtil;
import org.bukkit.command.CommandSender;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.command.BaseCommand;

public class VersionCommand extends BaseCommand
{
    public VersionCommand(final DuelsPlugin plugin) {
        super(plugin, "version", null, null, "duels.duel", 1, true, new String[] { "v" });
    }
    
    @Override
    protected void execute(final CommandSender sender, final String label, final String[] args) {
        final PluginDescriptionFile info = this.plugin.getDescription();
        TextBuilder.of(StringUtil.color("&b" + info.getFullName() + " by " + (String)info.getAuthors().get(0) + " &l[Click]")).setClickEvent(ClickEvent.Action.OPEN_URL, info.getWebsite()).send((Player)sender);
    }
}
