// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Iterator;
import org.bukkit.entity.Player;
import com.earth2me.essentials.utils.FormatUtil;
import com.earth2me.essentials.utils.AdventureUtil;
import com.earth2me.essentials.I18n;
import com.earth2me.essentials.CommandSource;
import org.bukkit.Server;

public class Commandkickall extends EssentialsCommand
{
    public Commandkickall() {
        super("kickall");
    }
    
    public void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        String kickReason = (args.length > 0) ? EssentialsCommand.getFinalArg(args, 0) : AdventureUtil.miniToLegacy(I18n.tlLiteral("kickDefault", new Object[0]));
        kickReason = FormatUtil.replaceFormat(kickReason.replace("\\n", "\n").replace("|", "\n"));
        for (final Player onlinePlayer : this.ess.getOnlinePlayers()) {
            if ((!sender.isPlayer() || !onlinePlayer.getName().equalsIgnoreCase(sender.getPlayer().getName())) && !this.ess.getUser(onlinePlayer).isAuthorized("essentials.kickall.exempt")) {
                onlinePlayer.kickPlayer(kickReason);
            }
        }
        sender.sendTl("kickedAll", new Object[0]);
    }
}
