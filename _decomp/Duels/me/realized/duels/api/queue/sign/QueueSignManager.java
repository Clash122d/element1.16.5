// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.api.queue.sign;

import java.util.List;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import org.bukkit.block.Sign;

public interface QueueSignManager
{
    @Nullable
    QueueSign get(@NotNull final Sign p0);
    
    @NotNull
    List<QueueSign> getQueueSigns();
}
