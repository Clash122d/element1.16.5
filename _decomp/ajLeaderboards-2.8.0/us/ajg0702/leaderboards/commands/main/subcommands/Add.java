// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.commands.main.subcommands;

import org.bukkit.plugin.Plugin;
import java.util.Locale;
import java.util.regex.Matcher;
import org.bukkit.Bukkit;
import java.util.List;
import us.ajg0702.leaderboards.commands.base.CommandSender;
import java.util.Collections;
import us.ajg0702.leaderboards.LeaderboardPlugin;
import us.ajg0702.leaderboards.commands.base.SubCommand;

public class Add extends SubCommand
{
    private final LeaderboardPlugin plugin;
    
    public Add(final LeaderboardPlugin plugin) {
        super("add", Collections.emptyList(), "ajleaderboards.use", "Add a placeholder to ajLeaderboards");
        this.plugin = plugin;
    }
    
    @Override
    public List<String> autoComplete(final CommandSender commandSender, final String[] args) {
        return this.filterCompletion(this.plugin.getCache().getNonExistantBoards(), args[0]);
    }
    
    @Override
    public void execute(final CommandSender sender, final String[] args, final String label) {
        Bukkit.getScheduler().runTaskAsynchronously((Plugin)this.plugin, () -> {
            if (args.length < 1) {
                sender.sendMessage(LeaderboardPlugin.message("&cPlease provide a placeholder to track.\n&7Usage: /" + label + " add <placeholder>"));
            }
            else {
                final String placeholder = args[0];
                final String placeholder2 = placeholder.replaceAll(Matcher.quoteReplacement("%"), "");
                if (placeholder2.startsWith("ajlb")) {
                    sender.sendMessage(LeaderboardPlugin.message("&cYou cannot create a leaderboard out of an ajLeaderboards placeholder!\n&7See how to set up the plugin &r<underlined><click:open_url:https://wiki.ajg0702.us/ajleaderboards/setup/setup>here</click></underlined>"));
                }
                else if (!this.plugin.validatePlaceholder(placeholder2, sender)) {
                    final String lowerPlaceholder = placeholder2.toLowerCase(Locale.ROOT);
                    sender.sendMessage(LeaderboardPlugin.message("&cThe placeholder '" + placeholder2 + "' does not give a numerical value. Make sure that the placeholder returns a number that is not formatted."));
                    if (lowerPlaceholder.contains("top") || lowerPlaceholder.contains("lb")) {
                        sender.sendMessage(LeaderboardPlugin.message("&eThat placeholder looks like it might be an existing top placeholder! Please read step 1 of the setup guide!"));
                    }
                }
                else {
                    final boolean r = this.plugin.getCache().createBoard(placeholder2);
                    if (r) {
                        sender.sendMessage(LeaderboardPlugin.message("&aBoard '" + placeholder2 + "' successfully created!"));
                    }
                    else {
                        sender.sendMessage(LeaderboardPlugin.message("&cBoard '" + placeholder2 + "' creation failed! See console for more info."));
                    }
                }
            }
        });
    }
}
