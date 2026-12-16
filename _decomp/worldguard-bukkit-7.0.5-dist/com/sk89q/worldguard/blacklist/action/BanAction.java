// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.blacklist.action;

import com.sk89q.worldguard.blacklist.event.BlacklistEvent;
import com.google.common.base.Preconditions;
import com.sk89q.worldguard.blacklist.BlacklistEntry;

public class BanAction implements Action
{
    private final BlacklistEntry entry;
    
    public BanAction(final BlacklistEntry entry) {
        Preconditions.checkNotNull((Object)entry);
        this.entry = entry;
    }
    
    @Override
    public ActionResult apply(final BlacklistEvent event, final boolean silent, final boolean repeating, final boolean forceRepeat) {
        if (silent) {
            return ActionResult.INHERIT;
        }
        if (event.getPlayer() != null) {
            final String message = this.entry.getMessage();
            if (message != null) {
                event.getPlayer().ban("Banned: " + String.format(message, event.getTarget().getFriendlyName()));
            }
            else {
                event.getPlayer().ban("Banned: You can't " + event.getDescription() + " " + event.getTarget().getFriendlyName());
            }
        }
        return ActionResult.INHERIT;
    }
}
