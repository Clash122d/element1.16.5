// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.listener;

import java.util.function.Function;
import java.util.Arrays;
import java.util.Map;
import java.util.UUID;
import net.william278.husksync.data.Data;
import net.william278.husksync.user.User;
import net.william278.husksync.data.DataSnapshot;
import java.util.List;
import net.william278.husksync.user.OnlineUser;
import net.william278.husksync.libraries.annotations.NotNull;
import net.william278.husksync.HuskSync;

public abstract class EventListener
{
    protected final HuskSync plugin;
    
    protected EventListener(@NotNull final HuskSync plugin) {
        this.plugin = plugin;
    }
    
    protected final void handlePlayerJoin(@NotNull final OnlineUser user) {
        if (user.isNpc()) {
            return;
        }
        this.plugin.lockPlayer(user.getUuid());
        this.plugin.getDataSyncer().setUserData(user);
    }
    
    protected final void handlePlayerQuit(@NotNull final OnlineUser user) {
        if (user.isNpc() || this.plugin.isDisabling() || this.plugin.isLocked(user.getUuid())) {
            return;
        }
        this.plugin.lockPlayer(user.getUuid());
        this.plugin.getDataSyncer().saveUserData(user);
    }
    
    protected final void saveOnWorldSave(@NotNull final List<OnlineUser> usersInWorld) {
        if (this.plugin.isDisabling() || !this.plugin.getSettings().doSaveOnWorldSave()) {
            return;
        }
        usersInWorld.stream().filter(user -> !this.plugin.isLocked(user.getUuid()) && !user.isNpc()).forEach(user -> this.plugin.getDatabase().addSnapshot(user, user.createSnapshot(DataSnapshot.SaveCause.WORLD_SAVE)));
    }
    
    protected void saveOnPlayerDeath(@NotNull final OnlineUser user, @NotNull final Data.Items items) {
        if (this.plugin.isDisabling() || !this.plugin.getSettings().doSaveOnDeath() || this.plugin.isLocked(user.getUuid()) || user.isNpc() || (!this.plugin.getSettings().doSaveEmptyDeathItems() && items.isEmpty())) {
            return;
        }
        final DataSnapshot.Packed snapshot = user.createSnapshot(DataSnapshot.SaveCause.DEATH);
        snapshot.edit(this.plugin, data -> data.getInventory().ifPresent(inventory -> inventory.setContents(items)));
        this.plugin.getDatabase().addSnapshot(user, snapshot);
    }
    
    protected final boolean cancelPlayerEvent(@NotNull final UUID userUuid) {
        return this.plugin.isDisabling() || this.plugin.isLocked(userUuid);
    }
    
    public final void handlePluginDisable() {
        this.plugin.getOnlineUsers().stream().filter(user -> !this.plugin.isLocked(user.getUuid()) && !user.isNpc()).forEach(user -> {
            this.plugin.lockPlayer(user.getUuid());
            this.plugin.getDatabase().addSnapshot(user, user.createSnapshot(DataSnapshot.SaveCause.SERVER_SHUTDOWN));
            return;
        });
        this.plugin.getDatabase().terminate();
        this.plugin.getRedisManager().terminate();
    }
    
    public enum Priority
    {
        HIGHEST, 
        NORMAL, 
        LOWEST;
    }
    
    public enum ListenerType
    {
        JOIN_LISTENER(Priority.LOWEST), 
        QUIT_LISTENER(Priority.LOWEST), 
        DEATH_LISTENER(Priority.NORMAL);
        
        private final Priority defaultPriority;
        
        private ListenerType(final Priority defaultPriority) {
            this.defaultPriority = defaultPriority;
        }
        
        @NotNull
        private Map.Entry<String, String> toEntry() {
            return Map.entry(this.name().toLowerCase(), this.defaultPriority.name());
        }
        
        @NotNull
        public static Map<String, String> getDefaults() {
            return Map.ofEntries((Map.Entry<? extends String, ? extends String>[])Arrays.stream(values()).map((Function<? super ListenerType, ?>)ListenerType::toEntry).toArray(Map.Entry[]::new));
        }
    }
}
