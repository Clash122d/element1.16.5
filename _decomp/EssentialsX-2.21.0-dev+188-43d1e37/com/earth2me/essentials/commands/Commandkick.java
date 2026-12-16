// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collections;
import java.util.List;
import com.earth2me.essentials.User;
import java.util.logging.Level;
import com.earth2me.essentials.Console;
import org.bukkit.event.Event;
import com.earth2me.essentials.IUser;
import net.essentialsx.api.v2.events.UserKickEvent;
import com.earth2me.essentials.utils.FormatUtil;
import com.earth2me.essentials.utils.AdventureUtil;
import com.earth2me.essentials.I18n;
import net.ess3.api.TranslatableException;
import com.earth2me.essentials.CommandSource;
import org.bukkit.Server;

public class Commandkick extends EssentialsCommand
{
    public Commandkick() {
        super("kick");
    }
    
    public void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        if (args.length < 1) {
            throw new NotEnoughArgumentsException();
        }
        final User target = this.getPlayer(server, args, 0, true, false);
        final User user = sender.isPlayer() ? this.ess.getUser(sender.getPlayer()) : null;
        if (user != null) {
            if (target.isHidden(sender.getPlayer()) && !user.canInteractVanished() && target.isHiddenFrom(sender.getPlayer())) {
                throw new PlayerNotFoundException();
            }
            if (target.isAuthorized("essentials.kick.exempt")) {
                throw new TranslatableException("kickExempt", new Object[0]);
            }
        }
        String kickReason = (args.length > 1) ? EssentialsCommand.getFinalArg(args, 1) : AdventureUtil.miniToLegacy(I18n.tlLiteral("kickDefault", new Object[0]));
        kickReason = FormatUtil.replaceFormat(kickReason.replace("\\n", "\n").replace("|", "\n"));
        final UserKickEvent event = new UserKickEvent(user, target, kickReason);
        this.ess.getServer().getPluginManager().callEvent((Event)event);
        if (event.isCancelled()) {
            return;
        }
        kickReason = event.getReason();
        target.getBase().kickPlayer(kickReason);
        final String senderDisplayName = sender.isPlayer() ? sender.getPlayer().getDisplayName() : Console.DISPLAY_NAME;
        final String tlKey = "playerKicked";
        final Object[] objects = { senderDisplayName, target.getName(), kickReason };
        this.ess.getLogger().log(Level.INFO, AdventureUtil.miniToLegacy(I18n.tlLiteral("playerKicked", objects)));
        this.ess.broadcastTl(null, "essentials.kick.notify", "playerKicked", objects);
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final CommandSource sender, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            return this.getPlayers(server, sender);
        }
        return Collections.emptyList();
    }
}
