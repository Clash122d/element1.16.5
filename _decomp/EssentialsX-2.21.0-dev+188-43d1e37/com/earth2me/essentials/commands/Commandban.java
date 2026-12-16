// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collections;
import java.util.List;
import com.earth2me.essentials.User;
import com.earth2me.essentials.IUser;
import java.util.logging.Level;
import com.earth2me.essentials.utils.AdventureUtil;
import java.util.Date;
import org.bukkit.BanList;
import com.earth2me.essentials.I18n;
import com.earth2me.essentials.utils.FormatUtil;
import com.earth2me.essentials.Console;
import net.ess3.api.TranslatableException;
import org.bukkit.entity.Player;
import com.earth2me.essentials.OfflinePlayerStub;
import com.earth2me.essentials.CommandSource;
import org.bukkit.Server;

public class Commandban extends EssentialsCommand
{
    public Commandban() {
        super("ban");
    }
    
    public void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        boolean nomatch = false;
        if (args.length < 1) {
            throw new NotEnoughArgumentsException();
        }
        User user;
        try {
            user = this.getPlayer(server, args, 0, true, true);
        }
        catch (final PlayerNotFoundException e) {
            nomatch = true;
            user = this.ess.getUser((Player)new OfflinePlayerStub(args[0], this.ess.getServer()));
        }
        if (!user.getBase().isOnline()) {
            if (sender.isPlayer() && !this.ess.getUser(sender.getPlayer()).isAuthorized("essentials.ban.offline")) {
                throw new TranslatableException("banExemptOffline", new Object[0]);
            }
        }
        else if (user.isAuthorized("essentials.ban.exempt") && sender.isPlayer()) {
            throw new TranslatableException("banExempt", new Object[0]);
        }
        final String senderName = sender.isPlayer() ? sender.getPlayer().getDisplayName() : "Console";
        final String senderDisplayName = sender.isPlayer() ? sender.getPlayer().getDisplayName() : Console.DISPLAY_NAME;
        String banReason;
        if (args.length > 1) {
            banReason = FormatUtil.replaceFormat(EssentialsCommand.getFinalArg(args, 1).replace("\\n", "\n").replace("|", "\n"));
        }
        else {
            banReason = I18n.tlLiteral("defaultBanReason", new Object[0]);
        }
        this.ess.getServer().getBanList(BanList.Type.NAME).addBan(user.getName(), banReason, (Date)null, senderName);
        final String banDisplay = I18n.tlLiteral("banFormat", banReason, senderDisplayName);
        user.getBase().kickPlayer(AdventureUtil.miniToLegacy(banDisplay));
        this.ess.getLogger().log(Level.INFO, AdventureUtil.miniToLegacy(I18n.tlLiteral("playerBanned", senderDisplayName, user.getName(), banDisplay)));
        if (nomatch) {
            sender.sendTl("userUnknown", user.getName());
        }
        this.ess.broadcastTl(null, u -> !u.isAuthorized("essentials.ban.notify"), "playerBanned", senderDisplayName, user.getName(), banReason);
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final CommandSource sender, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            return this.getPlayers(server, sender);
        }
        return Collections.emptyList();
    }
}
