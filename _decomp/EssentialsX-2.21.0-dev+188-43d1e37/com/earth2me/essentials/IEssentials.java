// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials;

import net.ess3.provider.Provider;
import org.bukkit.command.PluginCommand;
import java.util.Collection;
import net.essentialsx.api.v2.services.mail.MailService;
import net.essentialsx.api.v2.services.BalanceTop;
import com.earth2me.essentials.userstorage.IUserMap;
import com.earth2me.essentials.api.IItemDb;
import com.earth2me.essentials.perm.PermissionsHandler;
import org.bukkit.scheduler.BukkitTask;
import com.earth2me.essentials.updatecheck.UpdateChecker;
import com.earth2me.essentials.api.IWarps;
import com.earth2me.essentials.api.IJails;
import org.bukkit.scheduler.BukkitScheduler;
import java.util.function.Predicate;
import org.bukkit.World;
import com.earth2me.essentials.commands.PlayerNotFoundException;
import org.bukkit.Server;
import org.bukkit.entity.Player;
import java.util.UUID;
import java.util.List;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import com.earth2me.essentials.commands.IEssentialsCommand;
import java.util.Map;
import org.bukkit.plugin.Plugin;

public interface IEssentials extends Plugin
{
    void addReloadListener(final IConf listener);
    
    void reload();
    
    Map<String, IEssentialsCommand> getCommandMap();
    
    List<String> onTabCompleteEssentials(final CommandSender sender, final Command command, final String commandLabel, final String[] args, final ClassLoader classLoader, final String commandPath, final String permissionPrefix, final IEssentialsModule module);
    
    boolean onCommandEssentials(final CommandSender sender, final Command command, final String commandLabel, final String[] args, final ClassLoader classLoader, final String commandPath, final String permissionPrefix, final IEssentialsModule module);
    
    @Deprecated
    User getUser(final Object base);
    
    User getUser(final UUID base);
    
    User getUser(final String base);
    
    User getUser(final Player base);
    
    User matchUser(final Server server, final User sourceUser, final String searchTerm, final Boolean getHidden, final boolean getOffline) throws PlayerNotFoundException;
    
    boolean canInteractWith(final CommandSource interactor, final User interactee);
    
    boolean canInteractWith(final User interactor, final User interactee);
    
    I18n getI18n();
    
    User getOfflineUser(final String name);
    
    World getWorld(final String name);
    
    int broadcastMessage(final String message);
    
    int broadcastMessage(final IUser sender, final String message);
    
    int broadcastMessage(final IUser sender, final String message, final Predicate<IUser> shouldExclude);
    
    int broadcastMessage(final String permission, final String message);
    
    void broadcastTl(final String tlKey, final Object... args);
    
    void broadcastTl(final IUser sender, final String tlKey, final Object... args);
    
    void broadcastTl(final IUser sender, final String permission, final String tlKey, final Object... args);
    
    void broadcastTl(final IUser sender, final Predicate<IUser> shouldExclude, final String tlKey, final Object... args);
    
    void broadcastTl(final IUser sender, final Predicate<IUser> shouldExclude, final boolean parseKeywords, final String tlKey, final Object... args);
    
    ISettings getSettings();
    
    BukkitScheduler getScheduler();
    
    IJails getJails();
    
    IWarps getWarps();
    
    Worth getWorth();
    
    Backup getBackup();
    
    Kits getKits();
    
    RandomTeleport getRandomTeleport();
    
    UpdateChecker getUpdateChecker();
    
    BukkitTask runTaskAsynchronously(final Runnable run);
    
    BukkitTask runTaskLaterAsynchronously(final Runnable run, final long delay);
    
    BukkitTask runTaskTimerAsynchronously(final Runnable run, final long delay, final long period);
    
    int scheduleSyncDelayedTask(final Runnable run);
    
    int scheduleSyncDelayedTask(final Runnable run, final long delay);
    
    int scheduleSyncRepeatingTask(final Runnable run, final long delay, final long period);
    
    PermissionsHandler getPermissionsHandler();
    
    AlternativeCommandsHandler getAlternativeCommandsHandler();
    
    void showError(final CommandSource sender, final Throwable exception, final String commandLabel);
    
    IItemDb getItemDb();
    
    IUserMap getUsers();
    
    @Deprecated
    UserMap getUserMap();
    
    BalanceTop getBalanceTop();
    
    EssentialsTimer getTimer();
    
    MailService getMail();
    
    @Deprecated
    List<String> getVanishedPlayers();
    
    Collection<Player> getOnlinePlayers();
    
    Iterable<User> getOnlineUsers();
    
    PluginCommand getPluginCommand(final String cmd);
    
    ProviderFactory getProviders();
    
    default <P extends Provider> P provider(final Class<P> providerClass) {
        return this.getProviders().get(providerClass);
    }
}
