// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.commands.main.subcommands.signs;

import us.ajg0702.leaderboards.commands.main.MainCommand;
import java.util.List;
import us.ajg0702.leaderboards.commands.base.CommandSender;
import java.util.Collections;
import us.ajg0702.leaderboards.LeaderboardPlugin;
import us.ajg0702.leaderboards.commands.base.SubCommand;

public class Signs extends SubCommand
{
    public Signs(final LeaderboardPlugin plugin) {
        super("signs", Collections.emptyList(), "ajleaderboards.use", "Manage leaderboard signs");
        this.addSubCommand(new AddSign(plugin));
        this.addSubCommand(new ListSigns(plugin));
        this.addSubCommand(new RemoveSign(plugin));
        this.addSubCommand(new Teleport(plugin));
    }
    
    @Override
    public List<String> autoComplete(final CommandSender sender, final String[] args) {
        if (args.length == 1) {
            return this.filterCompletion(this.subCommandAutoComplete(sender, args), args[0]);
        }
        return this.subCommandAutoComplete(sender, args);
    }
    
    @Override
    public void execute(final CommandSender sender, final String[] args, final String label) {
        if (this.subCommandExecute(sender, args, label)) {
            return;
        }
        MainCommand.sendHelp(sender, label + " " + this.getName(), (List<SubCommand>)this.getSubCommands());
    }
}
