// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.blacklist.action;

import com.sk89q.worldguard.blacklist.event.BlacklistEvent;
import com.google.common.base.Preconditions;
import com.sk89q.worldguard.blacklist.BlacklistEntry;
import com.sk89q.worldguard.blacklist.Blacklist;

public class NotifyAction extends RepeatGuardedAction
{
    private final Blacklist blacklist;
    private final BlacklistEntry entry;
    
    public NotifyAction(final Blacklist blacklist, final BlacklistEntry entry) {
        Preconditions.checkNotNull((Object)blacklist);
        Preconditions.checkNotNull((Object)entry);
        this.blacklist = blacklist;
        this.entry = entry;
    }
    
    @Override
    protected ActionResult applyNonRepeated(final BlacklistEvent event, final boolean silent) {
        if (silent) {
            return ActionResult.INHERIT;
        }
        this.blacklist.notify(event, this.entry.getComment());
        return ActionResult.INHERIT;
    }
}
