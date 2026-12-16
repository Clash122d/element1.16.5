// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.commands.main.subcommands.debug;

import java.util.Collection;
import java.util.ArrayList;
import java.util.Arrays;
import java.time.format.DateTimeFormatter;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import us.ajg0702.leaderboards.boards.TimedType;
import us.ajg0702.leaderboards.libs.kyori.adventure.text.format.TextColor;
import us.ajg0702.leaderboards.libs.kyori.adventure.text.format.NamedTextColor;
import us.ajg0702.leaderboards.libs.kyori.adventure.text.Component;
import java.util.List;
import us.ajg0702.leaderboards.commands.base.CommandSender;
import java.util.Collections;
import us.ajg0702.leaderboards.LeaderboardPlugin;
import us.ajg0702.leaderboards.commands.base.SubCommand;

public class Resets extends SubCommand
{
    private final LeaderboardPlugin plugin;
    
    public Resets(final LeaderboardPlugin plugin) {
        super("resets", Collections.emptyList(), null, "Show reset times");
        this.setShowInTabComplete(false);
        this.plugin = plugin;
    }
    
    @Override
    public List<String> autoComplete(final CommandSender sender, final String[] args) {
        if (args.length == 1) {
            return this.filterCompletion(this.plugin.getTopManager().getBoards(), args[0]);
        }
        return Collections.emptyList();
    }
    
    @Override
    public void execute(final CommandSender sender, final String[] args, final String label) {
        if (args.length == 0) {
            sender.sendMessage(Component.text("Need board name!").color((TextColor)NamedTextColor.RED));
            return;
        }
        final String board = args[0];
        if (!this.plugin.getTopManager().boardExists(board)) {
            sender.sendMessage(Component.text("Invalid board").color((TextColor)NamedTextColor.RED));
            return;
        }
        for (final TimedType type : TimedType.values()) {
            if (type != TimedType.ALLTIME) {
                sender.sendMessage(Component.text(type.toString()).color((TextColor)NamedTextColor.YELLOW));
                sender.sendMessage(Component.text("  Next: ").color((TextColor)NamedTextColor.GOLD).append(Component.text(this.formatTime(type.getNextReset())).color((TextColor)NamedTextColor.YELLOW)));
                sender.sendMessage(Component.text("  Last: ").color((TextColor)NamedTextColor.GOLD).append(Component.text(this.formatTime(LocalDateTime.ofEpochSecond(this.plugin.getTopManager().getLastReset(board, type), 0, ZoneOffset.UTC))).color((TextColor)NamedTextColor.YELLOW)));
                sender.sendMessage(Component.text("  Est. last: ").color((TextColor)NamedTextColor.GOLD).append(Component.text(this.formatTime(type.getEstimatedLastReset())).color((TextColor)NamedTextColor.YELLOW)));
            }
        }
    }
    
    private String formatTime(final LocalDateTime time) {
        final List<String> parts = new ArrayList<String>(Arrays.asList(time.atOffset(ZoneOffset.UTC).format(DateTimeFormatter.RFC_1123_DATE_TIME).split(" ")));
        parts.remove(parts.size() - 1);
        return String.join(" ", parts);
    }
}
