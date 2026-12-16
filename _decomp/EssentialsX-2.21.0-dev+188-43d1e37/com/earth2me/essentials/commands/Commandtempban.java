// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.List;
import com.earth2me.essentials.User;
import com.earth2me.essentials.IUser;
import java.util.logging.Level;
import com.earth2me.essentials.utils.AdventureUtil;
import java.util.Date;
import org.bukkit.BanList;
import com.earth2me.essentials.Console;
import com.earth2me.essentials.I18n;
import java.util.Calendar;
import com.earth2me.essentials.utils.FormatUtil;
import com.earth2me.essentials.utils.DateUtil;
import com.earth2me.essentials.CommandSource;
import org.bukkit.Server;

public class Commandtempban extends EssentialsCommand
{
    public Commandtempban() {
        super("tempban");
    }
    
    public void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        if (args.length < 2) {
            throw new NotEnoughArgumentsException();
        }
        final User user = this.getPlayer(server, args, 0, true, true);
        if (!user.getBase().isOnline() && sender.isPlayer() && !this.ess.getUser(sender.getPlayer()).isAuthorized("essentials.tempban.offline")) {
            sender.sendTl("tempbanExemptOffline", new Object[0]);
            return;
        }
        if (user.isAuthorized("essentials.tempban.exempt") && sender.isPlayer()) {
            sender.sendTl("tempbanExempt", new Object[0]);
            return;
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
        final String senderName = sender.isPlayer() ? sender.getPlayer().getDisplayName() : "Console";
        final String senderDisplayName = sender.isPlayer() ? sender.getPlayer().getDisplayName() : Console.DISPLAY_NAME;
        this.ess.getServer().getBanList(BanList.Type.NAME).addBan(user.getName(), banReason, new Date(banTimestamp), senderName);
        final String expiry = DateUtil.formatDateDiff(banTimestamp);
        final String banDisplay = user.playerTl("tempBanned", expiry, senderDisplayName, banReason);
        user.getBase().kickPlayer(AdventureUtil.miniToLegacy(banDisplay));
        this.ess.getLogger().log(Level.INFO, AdventureUtil.miniToLegacy(I18n.tlLiteral("playerTempBanned", senderDisplayName, user.getName(), expiry, banReason)));
        this.ess.broadcastTl(null, "essentials.ban.notify", "playerTempBanned", senderDisplayName, user.getName(), expiry, banReason);
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final CommandSource sender, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            return this.getPlayers(server, sender);
        }
        return Commandtempban.COMMON_DATE_DIFFS;
    }
}
