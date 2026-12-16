// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.blacklist.action;

import com.sk89q.worldguard.blacklist.event.BlacklistEvent;
import com.google.common.base.Preconditions;
import com.sk89q.worldguard.blacklist.BlacklistEntry;

public class TellAction extends RepeatGuardedAction
{
    private final BlacklistEntry entry;
    
    public TellAction(final BlacklistEntry entry) {
        Preconditions.checkNotNull((Object)entry);
        this.entry = entry;
    }
    
    @Override
    protected ActionResult applyNonRepeated(final BlacklistEvent event, final boolean silent) {
        if (silent) {
            return ActionResult.INHERIT;
        }
        String message = this.entry.getMessage();
        if (event.getPlayer() != null) {
            if (message != null) {
                message = message.replaceAll("(?!<\\\\)\\\\n", "\n").replaceAll("\\\\\\\\n", "\\n");
                event.getPlayer().print(String.format(message, event.getTarget().getFriendlyName()));
            }
            else {
                event.getPlayer().printError("You're not allowed to " + event.getDescription() + " " + event.getTarget().getFriendlyName() + ".");
            }
        }
        return ActionResult.INHERIT;
    }
}
