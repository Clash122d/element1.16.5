// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.blacklist.action;

import com.sk89q.worldguard.blacklist.event.BlacklistEvent;

public abstract class RepeatGuardedAction implements Action
{
    @Override
    public final ActionResult apply(final BlacklistEvent event, final boolean silent, final boolean repeating, final boolean forceRepeat) {
        if (!repeating || forceRepeat) {
            return this.applyNonRepeated(event, silent);
        }
        return ActionResult.INHERIT;
    }
    
    protected abstract ActionResult applyNonRepeated(final BlacklistEvent p0, final boolean p1);
}
