// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import com.earth2me.essentials.User;
import com.earth2me.essentials.IUser;
import com.earth2me.essentials.utils.AdventureUtil;
import com.earth2me.essentials.I18n;
import java.util.logging.Level;
import com.earth2me.essentials.Console;
import org.bukkit.BanList;
import com.earth2me.essentials.utils.FormatUtil;
import com.earth2me.essentials.CommandSource;
import org.bukkit.Server;

public class Commandunbanip extends EssentialsCommand
{
    public Commandunbanip() {
        super("unbanip");
    }
    
    public void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        if (args.length < 1) {
            throw new NotEnoughArgumentsException();
        }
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
        this.ess.getServer().getBanList(BanList.Type.IP).pardon(ipAddress);
        final String senderDisplayName = sender.isPlayer() ? sender.getPlayer().getDisplayName() : Console.DISPLAY_NAME;
        this.ess.getLogger().log(Level.INFO, AdventureUtil.miniToLegacy(I18n.tlLiteral("playerUnbanIpAddress", senderDisplayName, ipAddress)));
        this.ess.broadcastTl(null, "essentials.banip.notify", "playerUnbanIpAddress", senderDisplayName, ipAddress);
    }
}
