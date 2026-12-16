// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.util;

import net.william278.husksync.adapter.DataAdapter;
import net.william278.husksync.data.DataSnapshot;
import java.time.OffsetDateTime;
import java.util.UUID;
import net.william278.husksync.libraries.annotations.NotNull;
import net.william278.husksync.HuskSync;

public abstract class LegacyConverter
{
    protected final HuskSync plugin;
    
    protected LegacyConverter(@NotNull final HuskSync plugin) {
        this.plugin = plugin;
    }
    
    @NotNull
    public abstract DataSnapshot.Packed convert(@NotNull final byte[] p0, @NotNull final UUID p1, @NotNull final OffsetDateTime p2) throws DataAdapter.AdaptionException;
}
