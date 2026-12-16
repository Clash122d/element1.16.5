// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.command.commands.duel.subcommands;

import me.realized.duels.api.user.MatchInfo;
import java.util.Calendar;
import me.realized.duels.data.UserData;
import net.md_5.bungee.api.chat.HoverEvent;
import me.realized.duels.util.TextBuilder;
import me.realized.duels.util.DateUtil;
import me.realized.duels.data.MatchData;
import java.util.GregorianCalendar;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.command.BaseCommand;

public class StatsCommand extends BaseCommand
{
    public StatsCommand(final DuelsPlugin plugin) {
        super(plugin, "stats", null, null, "duels.stats", 1, true, new String[0]);
    }
    
    @Override
    protected void execute(final CommandSender sender, final String label, final String[] args) {
        final Player player = (Player)sender;
        if (args.length <= this.getLength()) {
            this.displayStats(player, player.getName());
            return;
        }
        if (!sender.hasPermission("duels.stats.others")) {
            this.lang.sendMessage(sender, "ERROR.no-permission", "permission", "duels.stats.others");
            return;
        }
        this.displayStats(player, args[1]);
    }
    
    private void displayStats(final Player sender, final String name) {
        final UserData user = this.userManager.get(name);
        if (user == null) {
            this.lang.sendMessage((CommandSender)sender, "ERROR.data.not-found", "name", name);
            return;
        }
        final String wins = String.valueOf(user.getWins());
        final String losses = String.valueOf(user.getLosses());
        final String wlRatio = String.valueOf((user.getLosses() > 0) ? (Math.round(user.getWins() / (double)user.getLosses() * 100.0) / 100.0) : user.getWins());
        final String requests = String.valueOf(user.canRequest() ? this.lang.getMessage("GENERAL.enabled") : this.lang.getMessage("GENERAL.disabled"));
        final Object[] args = { "name", user.getName(), "wins", wins, "losses", losses, "wl_ratio", wlRatio, "requests_enabled", requests };
        this.lang.sendMessage((CommandSender)sender, "COMMAND.duel.stats.displayed", args);
        this.lang.sendMessage((CommandSender)sender, "COMMAND.duel.stats.rating.header", args);
        this.lang.sendMessage((CommandSender)sender, "COMMAND.duel.stats.rating.format", "rating", user.getRating());
        this.lang.sendMessage((CommandSender)sender, "COMMAND.duel.stats.rating.footer", args);
        if (this.config.isDisplayPastMatches()) {
            this.lang.sendMessage((CommandSender)sender, "COMMAND.duel.stats.match.header", args);
            final Calendar calendar = new GregorianCalendar();
            user.getMatches().forEach(match -> {
                String parameter = "\u041d\u0435\u0442";
                if (match instanceof final MatchData md) {
                    parameter = md.getMatchOption().getDisplayName(this.plugin.getDuelsConfigurationProvider());
                }
                final String kit = (match.getKit() != null) ? match.getKit() : this.lang.getMessage("GENERAL.none");
                final String duration = DateUtil.formatMilliseconds(match.getDuration());
                final String timeSince = DateUtil.formatMilliseconds(calendar.getTimeInMillis() - match.getCreation());
                TextBuilder.of(this.lang.getMessage("COMMAND.duel.stats.match.format", "winner", match.getWinner(), "loser", match.getLoser())).setHoverEvent(HoverEvent.Action.SHOW_TEXT, this.lang.getMessage("COMMAND.duel.stats.match.hover-text", "kit", kit, "duration", duration, "time", timeSince, "health", match.getHealth(), "parameter", parameter)).send(sender);
                return;
            });
            this.lang.sendMessage((CommandSender)sender, "COMMAND.duel.stats.match.footer", args);
        }
    }
}
