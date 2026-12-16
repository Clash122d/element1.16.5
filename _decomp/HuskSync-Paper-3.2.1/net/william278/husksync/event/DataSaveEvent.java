// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.event;

import net.william278.husksync.libraries.annotations.ApiStatus;
import net.william278.husksync.HuskSync;
import java.util.function.Consumer;
import net.william278.husksync.data.DataSnapshot;
import net.william278.husksync.libraries.annotations.NotNull;
import net.william278.husksync.user.User;

public interface DataSaveEvent extends Cancellable
{
    @NotNull
    User getUser();
    
    @NotNull
    DataSnapshot.Packed getData();
    
    default void editData(@NotNull final Consumer<DataSnapshot.Unpacked> editor) {
        this.getData().edit(this.getPlugin(), editor);
    }
    
    @NotNull
    default DataSnapshot.SaveCause getSaveCause() {
        return this.getData().getSaveCause();
    }
    
    @NotNull
    @ApiStatus.Internal
    HuskSync getPlugin();
}
