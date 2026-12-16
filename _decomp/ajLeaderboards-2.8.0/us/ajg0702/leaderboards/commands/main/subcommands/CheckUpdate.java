// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.commands.main.subcommands;

import org.bukkit.OfflinePlayer;
import org.bukkit.Bukkit;
import java.util.List;
import us.ajg0702.leaderboards.commands.base.CommandSender;
import java.util.Collections;
import us.ajg0702.leaderboards.LeaderboardPlugin;
import us.ajg0702.leaderboards.commands.base.SubCommand;

public class CheckUpdate extends SubCommand
{
    private final LeaderboardPlugin plugin;
    
    public CheckUpdate(final LeaderboardPlugin plugin) {
        super("checkupdate", Collections.singletonList("updatecheck"), null, "Check if there could be something wrong with automatically updating a certain player");
        this.plugin = plugin;
    }
    
    @Override
    public List<String> autoComplete(final CommandSender sender, final String[] args) {
        if (args.length == 2) {
            return null;
        }
        if (args.length == 1) {
            return this.filterCompletion(this.plugin.getTopManager().getBoards(), args[0]);
        }
        return Collections.emptyList();
    }
    
    @Override
    public void execute(final CommandSender sender, final String[] args, final String label) {
        if (args.length < 2) {
            sender.sendMessage(LeaderboardPlugin.message("&cPlease provide a board and player to check\n&7Usage: /" + label + " checkupdate <board> <player>"));
            return;
        }
        final String board = args[0];
        if (!this.plugin.getCache().boardExists(board)) {
            sender.sendMessage(LeaderboardPlugin.message("&cThe board '" + board + "' does not exist."));
            return;
        }
        final OfflinePlayer p = Bukkit.getOfflinePlayer(args[1]);
        final boolean hasWarnings = checkUpdate(board, p, this.plugin, sender);
        if (hasWarnings) {
            sender.sendMessage(LeaderboardPlugin.message("&eCheck the above warnings for why that player might not be automatically updated"));
        }
        else {
            sender.sendMessage(LeaderboardPlugin.message("&aThat player should be automatically updated for that board!"));
        }
    }
    
    public static boolean checkUpdate(final String board, final OfflinePlayer player, final LeaderboardPlugin plugin, final CommandSender sender) {
        final List<String> updatableBoards = plugin.getAConfig().getStringList("only-update");
        boolean attemptHasWarning = false;
        if (!player.isOnline()) {
            attemptHasWarning = true;
            sender.sendMessage(LeaderboardPlugin.message("&6Warning: &7That player appears to be offline. Not all placeholders support updating while the player is offline. You might still be able to update them manually, but if nothing happens then the placeholder probably doesn't support it."));
        }
        else if (player.getPlayer() != null && plugin.getAConfig().getBoolean("enable-dontupdate-permission") && player.getPlayer().hasPermission("ajleaderboards.dontupdate." + board)) {
            attemptHasWarning = true;
            sender.sendMessage(LeaderboardPlugin.message("""
                                                         &6Warning: &7That player has the &fdontupdate&7 permission. This player will not be automatically updated!
                                                         <hover:show_text:'<yellow>Click to go to https://wiki.ajg0702.us/ajleaderboards/faq#admins-dont-show-up-on-the-leaderboard'><click:open_url:'https://wiki.ajg0702.us/ajleaderboards/faq#admins-dont-show-up-on-the-leaderboard'><white><underlined>Read more on the wiki (click me)</click></hover>
                                                         """));
        }
        else if (!plugin.getAConfig().getBoolean("update-stats")) {
            attemptHasWarning = true;
            sender.sendMessage(LeaderboardPlugin.message("""
                                                         &6Warning: &7Updating all boards is disabled in the config! Nobody will be automatically updated on this server!
                                                         
                                                         &7If this is unintended, enable &fupdate-stats&7 in the config!
                                                         """));
        }
        else if (!updatableBoards.isEmpty() && !updatableBoards.contains(board)) {
            attemptHasWarning = true;
            sender.sendMessage(LeaderboardPlugin.message("""
                                                         &6Warning: &7Updating this board is disabled in the config! Nobody will be automatically updated (for this board) on this server!
                                                         
                                                         &7If this is unintended, add &f""" + board + "&7 to &fonly-update&7 in the config, or set it to &f[]\n"));
        }
        return attemptHasWarning;
    }
}
