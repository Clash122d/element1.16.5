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

public class NamePermissionPluginStrategy implements NameResolveStrategy
{
    private final Plugin plugin;
    private final Server server;
    private final Scheduler scheduler;
    
    public NamePermissionPluginStrategy(final Plugin plugin, final Scheduler scheduler) {
        this.plugin = plugin;
        this.server = plugin.getServer();
        this.scheduler = scheduler;
    }
    
    private static Optional<String> firstPresentOptional(final Optional<String> one, final Optional<String> two) {
        if (one.isPresent()) {
            return one;
        }
        return two;
    }
    
    @Override
    public CompletableFuture<Optional<String>> resolveUserName(final UUID uniqueId) {
        return this.resolveUsingLuckPerms(uniqueId).thenCombine((CompletionStage<?>)this.resolveUsingGroupManager(uniqueId), (BiFunction<? super Optional<String>, ? super Object, ?>)NamePermissionPluginStrategy::firstPresentOptional).thenCombine((CompletionStage<?>)this.resolveUsingBungeePerms(uniqueId), (BiFunction<? super Object, ? super Object, ?>)NamePermissionPluginStrategy::firstPresentOptional).thenCombine((CompletionStage<?>)this.resolveUsingUltraPermissions(uniqueId), (BiFunction<? super Object, ? super Object, ? extends Optional<String>>)NamePermissionPluginStrategy::firstPresentOptional);
    }
    
    private CompletableFuture<Optional<String>> resolveUsingLuckPerms(final UUID uniqueId) {
        final CompletableFuture<Optional<String>> resultFuture = new CompletableFuture<Optional<String>>();
        this.scheduler.executeSyncGlobal(() -> {
            if (this.server.getPluginManager().isPluginEnabled("LuckPerms")) {
                final LuckPerms api = LuckPermsProvider.get();
                final UserManager userManager = api.getUserManager();
                final User user = userManager.getUser(uniqueId);
                if (user != null) {
                    resultFuture.complete(Optional.ofNullable(user.getUsername()));
                }
                else {
                    final CompletableFuture<String> luckPermsFuture = userManager.lookupUsername(uniqueId);
                    luckPermsFuture.whenComplete((userName, error) -> {
                        if (error != null) {
                            resultFuture.complete(Optional.ofNullable(userName));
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
    
    private CompletableFuture<Optional<String>> resolveUsingGroupManager(final UUID uniqueId) {
        final CompletableFuture<Optional<String>> resultFuture = new CompletableFuture<Optional<String>>();
        this.scheduler.executeSyncGlobal(() -> {
            if (this.server.getPluginManager().isPluginEnabled("GroupManager")) {
                if (this.server.getPluginManager().isPluginEnabled("GroupManager")) {
                    final GroupManager groupManager = (GroupManager)this.server.getPluginManager().getPlugin("GroupManager");
                    final WorldsHolder worldsHolder = groupManager.getWorldsHolder();
                    final OverloadedWorldHolder overloadedWorldHolder = worldsHolder.getDefaultWorld();
                    final org.anjocaido.groupmanager.data.User user = overloadedWorldHolder.getUser(uniqueId.toString());
                    resultFuture.complete(Optional.ofNullable(user.getLastName()));
                }
                else {
                    resultFuture.complete(Optional.empty());
                }
            }
            return;
        });
        return resultFuture;
    }
    
    private CompletableFuture<Optional<String>> resolveUsingBungeePerms(final UUID uniqueId) {
        final CompletableFuture<Optional<String>> resultFuture = new CompletableFuture<Optional<String>>();
        this.scheduler.executeSyncGlobal(() -> {
            if (this.server.getPluginManager().isPluginEnabled("BungeePerms")) {
                final BukkitPlugin bukkitPlugin = (BukkitPlugin)this.server.getPluginManager().getPlugin("BungeePerms");
                final BungeePerms bungeePerms = bukkitPlugin.getBungeeperms();
                final PermissionsManager permissionsManager = bungeePerms.getPermissionsManager();
                this.scheduler.executeAsync(() -> {
                    try {
                        final net.alpenblock.bungeeperms.User user = permissionsManager.getUser(uniqueId, true);
                        if (user == null) {
                            resultFuture.complete(Optional.empty());
                        }
                        else {
                            resultFuture.complete(Optional.ofNullable(user.getName()));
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
    
    private CompletableFuture<Optional<String>> resolveUsingUltraPermissions(final UUID uniqueId) {
        final CompletableFuture<Optional<String>> resultFuture = new CompletableFuture<Optional<String>>();
        this.scheduler.executeSyncGlobal(() -> {
            if (this.server.getPluginManager().isPluginEnabled("UltraPermissions")) {
                final UltraPermissionsAPI api = UltraPermissions.getAPI();
                this.scheduler.executeAsync(() -> {
                    try {
                        final UserList userList = api.getUsers();
                        final Optional<me.TechsCode.UltraPermissions.storage.objects.User> optUser = userList.uuid(uniqueId);
                        resultFuture.complete(optUser.map((Function<? super me.TechsCode.UltraPermissions.storage.objects.User, ?>)me.TechsCode.UltraPermissions.storage.objects.User::getName));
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
