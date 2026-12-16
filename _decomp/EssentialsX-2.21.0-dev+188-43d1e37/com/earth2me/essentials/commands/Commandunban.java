// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import org.bukkit.OfflinePlayer;
import com.earth2me.essentials.User;
import com.earth2me.essentials.IUser;
import com.earth2me.essentials.utils.AdventureUtil;
import com.earth2me.essentials.I18n;
import java.util.logging.Level;
import com.earth2me.essentials.Console;
import net.ess3.api.TranslatableException;
import org.bukkit.BanList;
import com.earth2me.essentials.CommandSource;
import org.bukkit.Server;

public class Commandunban extends EssentialsCommand
{
    public Commandunban() {
        super("unban");
    }
    
    public void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        if (args.length < 1) {
            throw new NotEnoughArgumentsException();
        }
        String name;
        try {
            final User user = this.getPlayer(server, args, 0, true, true);
            name = user.getName();
            this.ess.getServer().getBanList(BanList.Type.NAME).pardon(name);
        }
        catch (final PlayerNotFoundException e) {
            final OfflinePlayer player = server.getOfflinePlayer(args[0]);
            name = player.getName();
            if (!player.isBanned()) {
                throw new TranslatableException("playerNeverOnServer", new Object[] { args[0] });
            }
            this.ess.getServer().getBanList(BanList.Type.NAME).pardon(name);
        }
        final String senderDisplayName = sender.isPlayer() ? sender.getPlayer().getDisplayName() : Console.DISPLAY_NAME;
        this.ess.getLogger().log(Level.INFO, AdventureUtil.miniToLegacy(I18n.tlLiteral("playerUnbanned", senderDisplayName, name)));
        this.ess.broadcastTl(null, "essentials.ban.notify", "playerUnbanned", senderDisplayName, name);
    }
}
