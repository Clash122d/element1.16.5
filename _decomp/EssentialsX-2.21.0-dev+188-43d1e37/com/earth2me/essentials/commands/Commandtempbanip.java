// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.List;
import java.util.Iterator;
import com.earth2me.essentials.User;
import com.earth2me.essentials.IUser;
import java.util.logging.Level;
import org.bukkit.entity.Player;
import com.earth2me.essentials.utils.AdventureUtil;
import java.util.Date;
import org.bukkit.BanList;
import com.earth2me.essentials.I18n;
import java.util.Calendar;
import com.earth2me.essentials.utils.DateUtil;
import com.earth2me.essentials.utils.FormatUtil;
import com.earth2me.essentials.Console;
import com.earth2me.essentials.CommandSource;
import org.bukkit.Server;

public class Commandtempbanip extends EssentialsCommand
{
    public Commandtempbanip() {
        super("tempbanip");
    }
    
    public void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        if (args.length < 2) {
            throw new NotEnoughArgumentsException();
        }
        final String senderName = sender.isPlayer() ? sender.getPlayer().getDisplayName() : "Console";
        final String senderDisplayName = sender.isPlayer() ? sender.getPlayer().getDisplayName() : Console.DISPLAY_NAME;
        String ipAddress;
        if (FormatUtil.validIP(args[0])) {
            ipAddress = args[0];
        }
        else {
            try {
                final User player = this.getPlayer(server, args, 0, true, true);
                ipAddress = player.getLastLoginAddress();
            }
            catch (final PlayerNotFoundException ex) {
                ipAddress = args[0];
            }
        }
        if (ipAddress.isEmpty()) {
            throw new PlayerNotFoundException();
        }
        final String time = EssentialsCommand.getFinalArg(args, 1);
        final long banTimestamp = DateUtil.parseDateDiff(time, true);
        String banReason = FormatUtil.replaceFormat(DateUtil.removeTimePattern(time));
        final long maxBanLength = this.ess.getSettings().getMaxTempban() * 1000L;
        if (maxBanLength > 0L && banTimestamp - Calendar.getInstance().getTimeInMillis() > maxBanLength && sender.isPlayer() && !this.ess.getUser(sender.getPlayer()).isAuthorized("essentials.tempban.unlimited")) {
            sender.sendTl("oversizedTempban", new Object[0]);
            return;
        }
        if (banReason.length() < 2) {
            banReason = I18n.tlLiteral("defaultBanReason", new Object[0]);
        }
        this.ess.getServer().getBanList(BanList.Type.IP).addBan(ipAddress, banReason, new Date(banTimestamp), senderName);
        final String banDisplay = AdventureUtil.miniToLegacy(I18n.tlLiteral("banFormat", banReason, senderDisplayName));
        for (final Player player2 : this.ess.getServer().getOnlinePlayers()) {
            if (player2.getAddress().getAddress().getHostAddress().equalsIgnoreCase(ipAddress)) {
                player2.kickPlayer(banDisplay);
            }
        }
        final String tlKey = "playerTempBanIpAddress";
        final Object[] objects = { senderDisplayName, ipAddress, banReason, DateUtil.formatDateDiff(banTimestamp), banReason };
        this.ess.getLogger().log(Level.INFO, AdventureUtil.miniToLegacy(I18n.tlLiteral("playerTempBanIpAddress", objects)));
        this.ess.broadcastTl(null, "essentials.banip.notify", "playerTempBanIpAddress", objects);
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final CommandSource sender, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            return this.getPlayers(server, sender);
        }
        return Commandtempbanip.COMMON_DATE_DIFFS;
    }
}
