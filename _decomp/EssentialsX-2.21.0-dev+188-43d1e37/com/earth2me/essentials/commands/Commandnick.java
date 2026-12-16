// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collections;
import java.util.List;
import org.bukkit.event.Event;
import net.ess3.api.events.NickChangeEvent;
import java.util.Locale;
import org.bukkit.ChatColor;
import java.util.Iterator;
import java.util.function.Predicate;
import net.ess3.api.TranslatableException;
import net.ess3.api.IUser;
import com.earth2me.essentials.utils.FormatUtil;
import com.earth2me.essentials.CommandSource;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandnick extends EssentialsLoopCommand
{
    public Commandnick() {
        super("nick");
    }
    
    public void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        if (args.length < 1) {
            throw new NotEnoughArgumentsException();
        }
        if (args.length > 1 && user.isAuthorized("essentials.nick.others")) {
            this.loopOfflinePlayers(server, user.getSource(), false, true, args[0], this.formatNickname(user, args[1]).split(" "));
            user.sendTl("nickChanged", new Object[0]);
        }
        else {
            this.updatePlayer(server, user.getSource(), user, this.formatNickname(user, args[0]).split(" "));
        }
    }
    
    public void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        if (args.length < 2) {
            throw new NotEnoughArgumentsException();
        }
        this.loopOfflinePlayers(server, sender, false, true, args[0], this.formatNickname(null, args[1]).split(" "));
        sender.sendTl("nickChanged", new Object[0]);
    }
    
    @Override
    protected void updatePlayer(final Server server, final CommandSource sender, final User target, final String[] args) throws NotEnoughArgumentsException {
        final String nick = args[0];
        if ("off".equalsIgnoreCase(nick)) {
            this.setNickname(server, sender, target, null);
            target.sendTl("nickNoMore", new Object[0]);
        }
        else if (target.getName().equalsIgnoreCase(nick)) {
            this.setNickname(server, sender, target, nick);
            if (!target.getDisplayName().equalsIgnoreCase(target.getDisplayName())) {
                target.sendTl("nickNoMore", new Object[0]);
            }
            target.sendTl("nickSet", this.ess.getSettings().changeDisplayName() ? target.getDisplayName() : nick);
        }
        else {
            if (this.nickInUse(target, nick)) {
                throw new NotEnoughArgumentsException(sender.tl("nickInUse", new Object[0]));
            }
            this.setNickname(server, sender, target, nick);
            target.sendTl("nickSet", this.ess.getSettings().changeDisplayName() ? target.getDisplayName() : nick);
        }
    }
    
    private String formatNickname(final User user, final String nick) throws Exception {
        final String newNick = (user == null) ? FormatUtil.replaceFormat(nick) : FormatUtil.formatString(user, "essentials.nick", nick);
        if (!newNick.matches("^[a-zA-Z_0-9§]+$") && user != null && !user.isAuthorized("essentials.nick.allowunsafe")) {
            throw new TranslatableException("nickNamesAlpha", new Object[0]);
        }
        if (this.getNickLength(newNick) > this.ess.getSettings().getMaxNickLength()) {
            throw new TranslatableException("nickTooLong", new Object[0]);
        }
        if (FormatUtil.stripFormat(newNick).length() < 1) {
            throw new TranslatableException("nickNamesAlpha", new Object[0]);
        }
        if (user != null && user.isAuthorized("essentials.nick.changecolors") && !user.isAuthorized("essentials.nick.changecolors.bypass") && !FormatUtil.stripFormat(newNick).equals(user.getName()) && !nick.equalsIgnoreCase("off")) {
            throw new TranslatableException("nickNamesOnlyColorChanges", new Object[0]);
        }
        if (user != null && !user.isAuthorized("essentials.nick.blacklist.bypass") && this.isNickBanned(newNick)) {
            throw new TranslatableException("nickNameBlacklist", new Object[] { nick });
        }
        return newNick;
    }
    
    private boolean isNickBanned(final String newNick) {
        for (final Predicate<String> predicate : this.ess.getSettings().getNickBlacklist()) {
            if (predicate.test(newNick)) {
                return true;
            }
        }
        return false;
    }
    
    private int getNickLength(final String nick) {
        return this.ess.getSettings().ignoreColorsInMaxLength() ? ChatColor.stripColor(nick).length() : nick.length();
    }
    
    private boolean nickInUse(final User target, final String nick) {
        final String lowerNick = FormatUtil.stripFormat(nick.toLowerCase(Locale.ENGLISH));
        for (final User onlinePlayer : this.ess.getOnlineUsers()) {
            if (target.getBase().getName().equals(onlinePlayer.getName())) {
                continue;
            }
            final String matchNick = FormatUtil.stripFormat(onlinePlayer.getNickname());
            if ((matchNick != null && !matchNick.isEmpty() && lowerNick.equals(matchNick.toLowerCase(Locale.ENGLISH))) || lowerNick.equals(onlinePlayer.getName().toLowerCase(Locale.ENGLISH))) {
                return true;
            }
        }
        final User fetchedUser = this.ess.getUser(lowerNick);
        return fetchedUser != null && fetchedUser != target;
    }
    
    private void setNickname(final Server server, final CommandSource sender, final User target, final String nickname) {
        final NickChangeEvent nickEvent = new NickChangeEvent(sender.getUser(), target, nickname);
        server.getPluginManager().callEvent((Event)nickEvent);
        if (!nickEvent.isCancelled()) {
            target.setNickname(nickname);
            target.setDisplayNick();
        }
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final CommandSource sender, final String commandLabel, final String[] args) {
        if (args.length == 1 && sender.isAuthorized("essentials.nick.others")) {
            return this.getPlayers(server, sender);
        }
        return Collections.emptyList();
    }
}
