// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import net.ess3.api.MaxMoneyException;
import com.earth2me.essentials.ChargeException;
import com.earth2me.essentials.utils.FormatUtil;
import java.util.Locale;
import java.util.List;
import java.util.Iterator;
import org.bukkit.entity.Player;
import com.earth2me.essentials.User;
import java.util.UUID;
import com.earth2me.essentials.utils.StringUtil;
import net.ess3.api.TranslatableException;
import com.earth2me.essentials.CommandSource;
import org.bukkit.Server;

public abstract class EssentialsLoopCommand extends EssentialsCommand
{
    public EssentialsLoopCommand(final String command) {
        super(command);
    }
    
    protected void loopOfflinePlayers(final Server server, final CommandSource sender, final boolean multipleStringMatches, final boolean matchWildcards, final String searchTerm, final String[] commandArgs) throws TranslatableException, NotEnoughArgumentsException {
        this.loopOfflinePlayersConsumer(server, sender, multipleStringMatches, matchWildcards, searchTerm, user -> this.updatePlayer(server, sender, user, commandArgs));
    }
    
    protected void loopOfflinePlayersConsumer(final Server server, final CommandSource sender, final boolean multipleStringMatches, final boolean matchWildcards, final String searchTerm, final UserConsumer userConsumer) throws TranslatableException, NotEnoughArgumentsException {
        if (searchTerm.isEmpty()) {
            throw new PlayerNotFoundException();
        }
        final UUID uuid = StringUtil.toUUID(searchTerm);
        if (uuid != null) {
            final User matchedUser = this.ess.getUser(uuid);
            if (matchedUser == null) {
                throw new PlayerNotFoundException();
            }
            userConsumer.accept(matchedUser);
        }
        else if (matchWildcards && searchTerm.contentEquals("**")) {
            for (final UUID u : this.ess.getUsers().getAllUserUUIDs()) {
                final User user = this.ess.getUsers().loadUncachedUser(u);
                if (user != null) {
                    userConsumer.accept(user);
                }
            }
        }
        else if (matchWildcards && searchTerm.contentEquals("*")) {
            final boolean skipHidden = sender.isPlayer() && !this.ess.getUser(sender.getPlayer()).canInteractVanished();
            for (final User onlineUser : this.ess.getOnlineUsers()) {
                if (skipHidden && onlineUser.isHidden(sender.getPlayer()) && onlineUser.isHiddenFrom(sender.getPlayer())) {
                    continue;
                }
                userConsumer.accept(onlineUser);
            }
        }
        else if (multipleStringMatches) {
            if (searchTerm.trim().length() < 3) {
                throw new PlayerNotFoundException();
            }
            final List<Player> matchedPlayers = server.matchPlayer(searchTerm);
            if (matchedPlayers.isEmpty()) {
                final User matchedUser2 = this.getPlayer(server, searchTerm, true, true);
                userConsumer.accept(matchedUser2);
            }
            for (final Player matchPlayer : matchedPlayers) {
                final User matchedUser3 = this.ess.getUser(matchPlayer);
                userConsumer.accept(matchedUser3);
            }
        }
        else {
            final User user2 = this.getPlayer(server, searchTerm, true, true);
            userConsumer.accept(user2);
        }
    }
    
    protected void loopOnlinePlayers(final Server server, final CommandSource sender, final boolean multipleStringMatches, final boolean matchWildcards, final String searchTerm, final String[] commandArgs) throws TranslatableException, NotEnoughArgumentsException {
        this.loopOnlinePlayersConsumer(server, sender, multipleStringMatches, matchWildcards, searchTerm, user -> this.updatePlayer(server, sender, user, commandArgs));
    }
    
    protected void loopOnlinePlayersConsumer(final Server server, final CommandSource sender, final boolean multipleStringMatches, final boolean matchWildcards, final String searchTerm, final UserConsumer userConsumer) throws NotEnoughArgumentsException, TranslatableException {
        if (searchTerm.isEmpty()) {
            throw new PlayerNotFoundException();
        }
        final boolean skipHidden = sender.isPlayer() && !this.ess.getUser(sender.getPlayer()).canInteractVanished();
        if (matchWildcards && (searchTerm.contentEquals("**") || searchTerm.contentEquals("*"))) {
            for (final User onlineUser : this.ess.getOnlineUsers()) {
                if (skipHidden && onlineUser.isHidden(sender.getPlayer()) && onlineUser.isHiddenFrom(sender.getPlayer())) {
                    continue;
                }
                userConsumer.accept(onlineUser);
            }
        }
        else if (multipleStringMatches) {
            if (searchTerm.trim().length() < 2) {
                throw new PlayerNotFoundException();
            }
            boolean foundUser = false;
            final List<Player> matchedPlayers = server.matchPlayer(searchTerm);
            if (matchedPlayers.isEmpty()) {
                final String matchText = searchTerm.toLowerCase(Locale.ENGLISH);
                for (final User player : this.ess.getOnlineUsers()) {
                    if (skipHidden && player.isHidden(sender.getPlayer()) && player.isHiddenFrom(sender.getPlayer())) {
                        continue;
                    }
                    final String displayName = FormatUtil.stripFormat(player.getDisplayName()).toLowerCase(Locale.ENGLISH);
                    if (!displayName.contains(matchText)) {
                        continue;
                    }
                    foundUser = true;
                    userConsumer.accept(player);
                }
            }
            else {
                for (final Player matchPlayer : matchedPlayers) {
                    final User player = this.ess.getUser(matchPlayer);
                    if (skipHidden && player.isHidden(sender.getPlayer()) && player.isHiddenFrom(sender.getPlayer())) {
                        continue;
                    }
                    foundUser = true;
                    userConsumer.accept(player);
                }
            }
            if (!foundUser) {
                throw new PlayerNotFoundException();
            }
        }
        else {
            final User player2 = this.getPlayer(server, sender, searchTerm);
            userConsumer.accept(player2);
        }
    }
    
    protected abstract void updatePlayer(final Server server, final CommandSource sender, final User user, final String[] args) throws NotEnoughArgumentsException, PlayerExemptException, ChargeException, MaxMoneyException;
    
    @Override
    protected List<String> getPlayers(final Server server, final CommandSource interactor) {
        final List<String> players = super.getPlayers(server, interactor);
        players.add("**");
        players.add("*");
        return players;
    }
    
    @Override
    protected List<String> getPlayers(final Server server, final User interactor) {
        final List<String> players = super.getPlayers(server, interactor);
        players.add("**");
        players.add("*");
        return players;
    }
    
    public interface UserConsumer
    {
        void accept(final User user) throws NotEnoughArgumentsException, TranslatableException;
    }
}
