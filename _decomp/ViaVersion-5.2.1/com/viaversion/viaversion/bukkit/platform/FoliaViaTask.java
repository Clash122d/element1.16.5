// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.bukkit.platform;

import io.papermc.paper.threadedregions.scheduler.ScheduledTask;
import com.viaversion.viaversion.api.platform.PlatformTask;

record FoliaViaTask(ScheduledTask task) implements PlatformTask<ScheduledTask> {
    @Override
    public void cancel() {
        this.task.cancel();
    }
}
