// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.blacklist.action;

import com.sk89q.worldguard.blacklist.event.BlacklistEvent;

public final class DenyAction implements Action
{
    private static final DenyAction INSTANCE;
    
    private DenyAction() {
    }
    
    @Override
    public ActionResult apply(final BlacklistEvent event, final boolean silent, final boolean repeating, final boolean forceRepeat) {
        if (silent) {
            return ActionResult.DENY_OVERRIDE;
        }
        return ActionResult.DENY;
    }
    
    public static DenyAction getInstance() {
        return DenyAction.INSTANCE;
    }
    
    static {
        INSTANCE = new DenyAction();
    }
}
