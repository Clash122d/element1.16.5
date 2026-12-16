// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent;

import com.sk89q.worldedit.extent.AbstractDelegateExtent;
import com.fastasyncworldedit.core.FaweCache;
import com.fastasyncworldedit.core.util.WEManager;
import com.sk89q.worldedit.util.auth.Subject;
import com.fastasyncworldedit.core.util.Permission;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import com.fastasyncworldedit.core.util.MemUtil;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.extension.platform.Actor;

public class MemoryCheckingExtent extends PassthroughExtent
{
    private final Actor actor;
    
    public MemoryCheckingExtent(final Actor actor, final Extent extent) {
        super(extent);
        this.actor = actor;
    }
    
    @Override
    public Extent getExtent() {
        if (MemUtil.isMemoryLimited()) {
            if (this.actor != null) {
                this.actor.print(Caption.of("fawe.cancel.reason", Caption.of("fawe.cancel.reason.low.memory", new Object[0])));
                if (Permission.hasPermission(this.actor, "worldedit.fast")) {
                    this.actor.print(Caption.of("fawe.info.worldedit.oom.admin", new Object[0]));
                }
            }
            WEManager.weManager().cancelEdit(this, FaweCache.LOW_MEMORY);
        }
        return super.getExtent();
    }
}
