// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.user;

import net.william278.husksync.event.PreSyncEvent;
import net.william278.husksync.event.SyncCompleteEvent;
import net.william278.husksync.data.Identifier;
import java.util.Map;
import net.william278.husksync.HuskSync;
import net.william278.husksync.data.DataSnapshot;
import java.util.function.Consumer;
import net.william278.husksync.data.Data;
import net.william278.husksync.libraries.minedown.adventure.MineDownParser;
import net.william278.husksync.libraries.minedown.adventure.MineDown;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.audience.Audience;
import net.william278.husksync.libraries.annotations.NotNull;
import java.util.UUID;
import net.william278.husksync.data.UserDataHolder;

public abstract class OnlineUser extends User implements CommandUser, UserDataHolder
{
    public OnlineUser(@NotNull final UUID uuid, @NotNull final String username) {
        super(uuid, username);
    }
    
    public abstract boolean isOffline();
    
    @NotNull
    @Override
    public Audience getAudience() {
        return this.getPlugin().getAudience(this.getUuid());
    }
    
    @Override
    public void sendMessage(@NotNull final Component component) {
        this.getAudience().sendMessage(component);
    }
    
    @Override
    public void sendMessage(@NotNull final MineDown mineDown) {
        this.sendMessage(mineDown.disable(MineDownParser.Option.SIMPLE_FORMATTING).replace(new String[0]).toComponent());
    }
    
    public void sendActionBar(@NotNull final MineDown mineDown) {
        this.getAudience().sendActionBar(mineDown.disable(MineDownParser.Option.SIMPLE_FORMATTING).replace(new String[0]).toComponent());
    }
    
    public abstract void sendToast(@NotNull final MineDown p0, @NotNull final MineDown p1, @NotNull final String p2, @NotNull final String p3);
    
    public abstract void showGui(@NotNull final Data.Items p0, @NotNull final MineDown p1, final boolean p2, final int p3, @NotNull final Consumer<Data.Items> p4);
    
    @Override
    public abstract boolean hasPermission(@NotNull final String p0);
    
    public void applySnapshot(@NotNull final DataSnapshot.Packed snapshot, @NotNull final DataSnapshot.UpdateCause cause) {
        this.getPlugin().fireEvent(this.getPlugin().getPreSyncEvent(this, snapshot), event -> {
            if (!this.isOffline()) {
                this.getPlugin().debug(String.format("Applying snapshot (%s) to %s (cause: %s)", snapshot.getShortId(), this.getUsername(), cause), new Throwable[0]);
                super.applySnapshot(event.getData(), succeeded -> this.completeSync(succeeded, cause, this.getPlugin()));
            }
        });
    }
    
    public void completeSync(final boolean succeeded, @NotNull final DataSnapshot.UpdateCause cause, @NotNull final HuskSync plugin) {
        if (succeeded) {
            switch (plugin.getSettings().getNotificationDisplaySlot()) {
                case CHAT: {
                    cause.getCompletedLocale(plugin).ifPresent(this::sendMessage);
                    break;
                }
                case ACTION_BAR: {
                    cause.getCompletedLocale(plugin).ifPresent(this::sendActionBar);
                    break;
                }
                case TOAST: {
                    cause.getCompletedLocale(plugin).ifPresent(locale -> this.sendToast(locale, new MineDown(""), "minecraft:bell", "TASK"));
                    break;
                }
            }
            plugin.fireEvent(plugin.getSyncCompleteEvent(this), event -> plugin.unlockPlayer(this.getUuid()));
        }
        else {
            cause.getFailedLocale(plugin).ifPresent(this::sendMessage);
        }
        plugin.getDatabase().ensureUser(this);
    }
    
    @NotNull
    @Override
    public Map<Identifier, Data> getCustomDataStore() {
        return this.getPlugin().getPlayerCustomDataStore(this);
    }
    
    public abstract boolean isLocked();
    
    public abstract boolean isNpc();
}
