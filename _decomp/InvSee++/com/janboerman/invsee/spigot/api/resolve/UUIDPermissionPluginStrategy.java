// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api.resolve;

import me.TechsCode.UltraPermissions.UltraPermissionsAPI;
import me.TechsCode.UltraPermissions.storage.collection.UserList;
import java.util.function.Function;
import me.TechsCode.UltraPermissions.UltraPermissions;
import net.alpenblock.bungeeperms.PermissionsManager;
import net.alpenblock.bungeeperms.BungeePerms;
import net.alpenblock.bungeeperms.platform.bukkit.BukkitPlugin;
import org.anjocaido.groupmanager.dataholder.OverloadedWorldHolder;
import org.anjocaido.groupmanager.dataholder.worlds.WorldsHolder;
import org.anjocaido.groupmanager.GroupManager;
import net.luckperms.api.model.user.User;
import net.luckperms.api.model.user.UserManager;
import net.luckperms.api.LuckPerms;
import net.luckperms.api.LuckPermsProvider;
import java.util.function.BiFunction;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.CompletableFuture;
import java.util.UUID;
import java.util.Optional;
import com.janboerman.invsee.spigot.api.Scheduler;
import org.bukkit.Server;
import org.bukkit.plugin.Plugin;

public class UUIDPermissionPluginStrategy implements UUIDResolveStrategy
{
    private final Plugin plugin;
    private final Server server;
    private final Scheduler scheduler;
    
    public UUIDPermissionPluginStrategy(final Plugin plugin, final Scheduler scheduler) {
        this.plugin = plugin;
        this.server = plugin.getServer();
        this.scheduler = scheduler;
    }
    
    private static Optional<UUID> firstPresentOptional(final Optional<UUID> one, final Optional<UUID> two) {
        if (one.isPresent()) {
            return one;
        }
        return two;
    }
    
    @Override
    public CompletableFuture<Optional<UUID>> resolveUniqueId(final String userName) {
        return this.resolveUsingLuckPerms(userName).thenCombine((CompletionStage<?>)this.resolveUsingGroupManager(userName), (BiFunction<? super Optional<UUID>, ? super Object, ?>)UUIDPermissionPluginStrategy::firstPresentOptional).thenCombine((CompletionStage<?>)this.resolveUsingBungeePerms(userName), (BiFunction<? super Object, ? super Object, ?>)UUIDPermissionPluginStrategy::firstPresentOptional).thenCombine((CompletionStage<?>)this.resolveUsingUltraPermissions(userName), (BiFunction<? super Object, ? super Object, ? extends Optional<UUID>>)UUIDPermissionPluginStrategy::firstPresentOptional);
    }
    
    private CompletableFuture<Optional<UUID>> resolveUsingLuckPerms(final String userName) {
        final CompletableFuture<Optional<UUID>> resultFuture = new CompletableFuture<Optional<UUID>>();
        this.scheduler.executeSyncGlobal(() -> {
            if (this.server.getPluginManager().isPluginEnabled("LuckPerms")) {
                final LuckPerms api = LuckPermsProvider.get();
                final UserManager userManager = api.getUserManager();
                final User user = userManager.getUser(userName);
                if (user != null) {
                    resultFuture.complete(Optional.ofNullable(user.getUniqueId()));
                }
                else {
                    final CompletableFuture<UUID> luckPermsFuture = userManager.lookupUniqueId(userName);
                    luckPermsFuture.whenComplete((uuid, error) -> {
                        if (error != null) {
                            resultFuture.complete(Optional.ofNullable(uuid));
                        }
                        else {
                            resultFuture.complete(Optional.empty());
                        }
                    });
                }
            }
            else {
                resultFuture.complete(Optional.empty());
            }
            return;
        });
        return resultFuture;
    }
    
    private CompletableFuture<Optional<UUID>> resolveUsingGroupManager(final String userName) {
        final CompletableFuture<Optional<UUID>> resultFuture = new CompletableFuture<Optional<UUID>>();
        this.scheduler.executeSyncGlobal(() -> {
            if (this.server.getPluginManager().isPluginEnabled("GroupManager")) {
                final GroupManager groupManager = (GroupManager)this.server.getPluginManager().getPlugin("GroupManager");
                final WorldsHolder worldsHolder = groupManager.getWorldsHolder();
                OverloadedWorldHolder overloadedWorldHolder = worldsHolder.getWorldDataByPlayerName(userName);
                if (overloadedWorldHolder == null) {
                    overloadedWorldHolder = worldsHolder.getDefaultWorld();
                }
                final org.anjocaido.groupmanager.data.User user = overloadedWorldHolder.getUser(userName);
                final String userId = user.getUUID();
                try {
                    resultFuture.complete((userId == null) ? Optional.empty() : Optional.of(UUID.fromString(userId)));
                }
                catch (final IllegalArgumentException e) {
                    resultFuture.complete(Optional.empty());
                }
            }
            else {
                resultFuture.complete(Optional.empty());
            }
            return;
        });
        return resultFuture;
    }
    
    private CompletableFuture<Optional<UUID>> resolveUsingBungeePerms(final String userName) {
        final CompletableFuture<Optional<UUID>> resultFuture = new CompletableFuture<Optional<UUID>>();
        this.scheduler.executeSyncGlobal(() -> {
            if (this.server.getPluginManager().isPluginEnabled("BungeePerms")) {
                final BukkitPlugin bukkitPlugin = (BukkitPlugin)this.server.getPluginManager().getPlugin("BungeePerms");
                final BungeePerms bungeePerms = bukkitPlugin.getBungeeperms();
                final PermissionsManager permissionsManager = bungeePerms.getPermissionsManager();
                this.scheduler.executeAsync(() -> {
                    try {
                        final net.alpenblock.bungeeperms.User user = permissionsManager.getUser(userName, true);
                        if (user == null) {
                            resultFuture.complete(Optional.empty());
                        }
                        else {
                            resultFuture.complete(Optional.ofNullable(user.getUUID()));
                        }
                    }
                    catch (final Throwable t) {
                        resultFuture.complete(Optional.empty());
                    }
                });
            }
            else {
                resultFuture.complete(Optional.empty());
            }
            return;
        });
        return resultFuture;
    }
    
    private CompletableFuture<Optional<UUID>> resolveUsingUltraPermissions(final String userName) {
        final CompletableFuture<Optional<UUID>> resultFuture = new CompletableFuture<Optional<UUID>>();
        this.scheduler.executeSyncGlobal(() -> {
            if (this.server.getPluginManager().isPluginEnabled("UltraPermissions")) {
                final UltraPermissionsAPI api = UltraPermissions.getAPI();
                this.scheduler.executeAsync(() -> {
                    try {
                        final UserList userList = api.getUsers();
                        final Optional<me.TechsCode.UltraPermissions.storage.objects.User> optUser = userList.name(userName);
                        resultFuture.complete(optUser.map((Function<? super me.TechsCode.UltraPermissions.storage.objects.User, ?>)me.TechsCode.UltraPermissions.storage.objects.User::getUuid));
                    }
                    catch (final Throwable t) {
                        resultFuture.complete(Optional.empty());
                    }
                });
            }
            else {
                resultFuture.complete(Optional.empty());
            }
            return;
        });
        return resultFuture;
    }
}
