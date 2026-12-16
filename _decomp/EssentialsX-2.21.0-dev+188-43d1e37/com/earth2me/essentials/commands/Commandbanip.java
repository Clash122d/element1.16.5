// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collections;
import java.util.List;
import java.util.Iterator;
import com.earth2me.essentials.User;
import com.earth2me.essentials.IUser;
import org.bukkit.entity.Player;
import java.util.logging.Level;
import java.util.Date;
import org.bukkit.BanList;
import com.earth2me.essentials.utils.AdventureUtil;
import com.earth2me.essentials.I18n;
import com.earth2me.essentials.utils.FormatUtil;
import com.earth2me.essentials.Console;
import com.earth2me.essentials.CommandSource;
import org.bukkit.Server;

public class Commandbanip extends EssentialsCommand
{
    public Commandbanip() {
        super("banip");
    }
    
    public void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        if (args.length < 1) {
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
        String banReason;
        if (args.length > 1) {
            banReason = FormatUtil.replaceFormat(EssentialsCommand.getFinalArg(args, 1).replace("\\n", "\n").replace("|", "\n"));
        }
        else {
            banReason = I18n.tlLiteral("defaultBanReason", new Object[0]);
        }
        final String banDisplay = AdventureUtil.miniToLegacy(I18n.tlLiteral("banFormat", banReason, senderDisplayName));
        this.ess.getServer().getBanList(BanList.Type.IP).addBan(ipAddress, banReason, (Date)null, senderName);
        this.ess.getLogger().log(Level.INFO, AdventureUtil.miniToLegacy(I18n.tlLiteral("playerBanIpAddress", senderDisplayName, ipAddress, banReason)));
        for (final Player player2 : this.ess.getServer().getOnlinePlayers()) {
            if (player2.getAddress().getAddress().getHostAddress().equalsIgnoreCase(ipAddress)) {
                player2.kickPlayer(banDisplay);
            }
        }
        this.ess.broadcastTl(null, u -> !u.isAuthorized("essentials.banip.notify"), "playerBanIpAddress", senderDisplayName, ipAddress, banReason);
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final CommandSource sender, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            return this.getPlayers(server, sender);
        }
        return Collections.emptyList();
    }
}
