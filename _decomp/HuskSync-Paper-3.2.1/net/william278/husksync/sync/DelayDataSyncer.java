// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.sync;

import net.william278.husksync.data.DataSnapshot;
import net.william278.husksync.user.User;
import net.william278.husksync.user.OnlineUser;
import net.william278.husksync.libraries.annotations.NotNull;
import net.william278.husksync.HuskSync;

public class DelayDataSyncer extends DataSyncer
{
    public DelayDataSyncer(@NotNull final HuskSync plugin) {
        super(plugin);
    }
    
    @Override
    public void setUserData(@NotNull final OnlineUser user) {
        this.plugin.runAsyncDelayed(() -> {
            if (!this.plugin.getRedisManager().getUserServerSwitch(user)) {
                this.setUserFromDatabase(user);
            }
            else {
                this.listenForRedisData(user, () -> this.plugin.getRedisManager().getUserData(user).map(data -> {
                    user.applySnapshot(data, DataSnapshot.UpdateCause.SYNCHRONIZED);
                    return (Boolean)(Boolean)Boolean.valueOf(true);
                }).orElse(false));
            }
        }, Math.max(0L, this.plugin.getSettings().getNetworkLatencyMilliseconds() / 50L));
    }
    
    @Override
    public void saveUserData(@NotNull final OnlineUser user) {
        this.plugin.runAsync(() -> {
            this.plugin.getRedisManager().setUserServerSwitch(user);
            final DataSnapshot.Packed data = user.createSnapshot(DataSnapshot.SaveCause.DISCONNECT);
            this.plugin.getRedisManager().setUserData(user, data, 10);
            this.plugin.getDatabase().addSnapshot(user, data);
        });
    }
}
