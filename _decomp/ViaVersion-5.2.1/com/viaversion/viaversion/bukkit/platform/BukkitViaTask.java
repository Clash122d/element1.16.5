// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.bukkit.platform;

import com.google.common.base.Preconditions;
import org.bukkit.scheduler.BukkitTask;
import com.viaversion.viaversion.api.platform.PlatformTask;

record BukkitViaTask(BukkitTask task) implements PlatformTask<BukkitTask> {
    @Override
    public void cancel() {
        Preconditions.checkArgument(this.task != null, (Object)"Task cannot be cancelled");
        this.task.cancel();
    }
}
