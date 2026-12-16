// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.sync;

import net.william278.husksync.data.DataSnapshot;
import net.william278.husksync.user.User;
import net.william278.husksync.user.OnlineUser;
import net.william278.husksync.libraries.annotations.NotNull;
import net.william278.husksync.HuskSync;

public class LockstepDataSyncer extends DataSyncer
{
    public LockstepDataSyncer(@NotNull final HuskSync plugin) {
        super(plugin);
    }
    
    @Override
    public void initialize() {
        this.plugin.getRedisManager().clearUsersCheckedOutOnServer();
    }
    
    @Override
    public void terminate() {
        this.plugin.getRedisManager().clearUsersCheckedOutOnServer();
    }
    
    @Override
    public void setUserData(@NotNull final OnlineUser user) {
        this.listenForRedisData(user, () -> {
            if (this.plugin.getRedisManager().getUserCheckedOut(user).isEmpty()) {
                this.plugin.getRedisManager().setUserCheckedOut(user, true);
                this.plugin.getRedisManager().getUserData(user).ifPresentOrElse(data -> user.applySnapshot(data, DataSnapshot.UpdateCause.SYNCHRONIZED), () -> this.setUserFromDatabase(user));
                return Boolean.valueOf(true);
            }
            else {
                return Boolean.valueOf(false);
            }
        });
    }
    
    @Override
    public void saveUserData(@NotNull final OnlineUser user) {
        this.plugin.runAsync(() -> {
            final DataSnapshot.Packed data = user.createSnapshot(DataSnapshot.SaveCause.DISCONNECT);
            this.plugin.getRedisManager().setUserData(user, data, 31449600);
            this.plugin.getRedisManager().setUserCheckedOut(user, false);
            this.plugin.getDatabase().addSnapshot(user, data);
        });
    }
}
