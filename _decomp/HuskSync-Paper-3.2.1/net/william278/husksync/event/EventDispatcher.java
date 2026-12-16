// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.event;

import net.william278.husksync.HuskSync;
import net.william278.husksync.user.User;
import net.william278.husksync.data.DataSnapshot;
import net.william278.husksync.user.OnlineUser;
import net.william278.husksync.libraries.annotations.Nullable;
import java.util.function.Consumer;
import net.william278.husksync.libraries.annotations.NotNull;

public interface EventDispatcher
{
    default <T extends Event> void fireEvent(@NotNull final T event, @Nullable final Consumer<T> callback) {
        this.getPlugin().runSync(() -> {
            if (!this.fireIsCancelled(event) && callback != null) {
                this.getPlugin().runAsync(() -> callback.accept(event));
            }
        });
    }
    
     <T extends Event> boolean fireIsCancelled(@NotNull final T p0);
    
    @NotNull
    PreSyncEvent getPreSyncEvent(@NotNull final OnlineUser p0, @NotNull final DataSnapshot.Packed p1);
    
    @NotNull
    DataSaveEvent getDataSaveEvent(@NotNull final User p0, @NotNull final DataSnapshot.Packed p1);
    
    @NotNull
    SyncCompleteEvent getSyncCompleteEvent(@NotNull final OnlineUser p0);
    
    @NotNull
    HuskSync getPlugin();
}
