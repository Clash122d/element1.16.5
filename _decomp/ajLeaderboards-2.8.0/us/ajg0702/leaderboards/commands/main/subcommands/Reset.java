// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.commands.main.subcommands;

import java.util.Iterator;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import us.ajg0702.leaderboards.Debug;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import us.ajg0702.leaderboards.commands.base.CommandSender;
import java.util.Collections;
import java.util.HashMap;
import us.ajg0702.leaderboards.LeaderboardPlugin;
import us.ajg0702.leaderboards.commands.base.SubCommand;

public class Reset extends SubCommand
{
    private final LeaderboardPlugin plugin;
    final HashMap<Object, String> confirmResets;
    
    public Reset(final LeaderboardPlugin plugin) {
        super("reset", Collections.emptyList(), null, "Clear all data of a leaderboard");
        this.confirmResets = new HashMap<Object, String>();
        this.plugin = plugin;
    }
    
    @Override
    public List<String> autoComplete(final CommandSender ender, final String[] args) {
        if (args.length > 1) {
            return Collections.emptyList();
        }
        final List<String> boards = new ArrayList<String>(this.plugin.getTopManager().getBoards());
        boards.add("*");
        return this.filterCompletion(boards, args[0]);
    }
    
    @Override
    public void execute(final CommandSender sender, final String[] args, final String label) {
        if (args.length < 1) {
            sender.sendMessage(LeaderboardPlugin.message("&cPlease provide a board to reset\n&7Usage: /" + label + " reset <board>"));
            return;
        }
        final String board = args[0];
        if (!this.plugin.getTopManager().boardExists(board) && !board.equals("*")) {
            sender.sendMessage(LeaderboardPlugin.message("&cThe board '" + board + "' does not exist."));
            return;
        }
        if (!this.confirmResets.containsKey(sender.getHandle()) || (this.confirmResets.containsKey(sender.getHandle()) && !this.confirmResets.get(sender.getHandle()).equals(board))) {
            sender.sendMessage(LeaderboardPlugin.message("""
                                                         &cThis action will delete data! The top players will have to join again to show up on the leaderboard.
                                                         &cNOTE: &eThis will not reset every player to 0! You need to reset the data in the target placeholder first, then run this command.
                                                         &7Repeat the command within 15 seconds to confirm this action
                                                         &7Or click: <click:run_command:'/""" + label + " reset " + board + "'><green><b><hover:show_text:'<gray>Click to confirm resetting the board\n<red>WARNING: <yellow>This will delete the data for this leaderboard!'>[CONFIRM]</hover></b></green></click>"));
            this.confirmResets.put(sender.getHandle(), board);
            Debug.info("Added confirmDelete: " + this.confirmResets.keySet().size());
            Bukkit.getScheduler().runTaskLater((Plugin)this.plugin, () -> {
                if (this.confirmResets.containsKey(sender.getHandle()) && this.confirmResets.get(sender.getHandle()).equals(board)) {
                    this.confirmResets.remove(sender.getHandle());
                }
            }, 300L);
        }
        else {
            final List<String> removingBoards = board.equals("*") ? this.plugin.getCache().getBoards() : Collections.singletonList(board);
            for (String removingBoard : removingBoards) {
                final long start = System.currentTimeMillis();
                this.confirmResets.remove(sender.getHandle());
                if (!this.plugin.getCache().removeBoard(removingBoard)) {
                    sender.sendMessage(LeaderboardPlugin.message("&cSomething went wrong while resetting " + removingBoard + ". Check the console for more info."));
                    return;
                }
                if (!this.plugin.getCache().createBoard(removingBoard)) {
                    sender.sendMessage(LeaderboardPlugin.message("&cSomething went wrong while resetting " + removingBoard + ". Check the console for more info."));
                    return;
                }
                sender.sendMessage(LeaderboardPlugin.message("&aThe board &f" + removingBoard + "&a has been reset!"));
                Debug.info("Reset of " + removingBoard + " took " + (System.currentTimeMillis() - start) + "ms");
            }
        }
    }
}
