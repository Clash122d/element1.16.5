// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.blacklist.action;

import com.sk89q.worldguard.blacklist.event.BlacklistEvent;

public final class AllowAction implements Action
{
    private static final AllowAction INSTANCE;
    
    private AllowAction() {
    }
    
    @Override
    public ActionResult apply(final BlacklistEvent event, final boolean silent, final boolean repeating, final boolean forceRepeat) {
        if (silent) {
            return ActionResult.ALLOW_OVERRIDE;
        }
        return ActionResult.ALLOW;
    }
    
    public static AllowAction getInstance() {
        return AllowAction.INSTANCE;
    }
    
    static {
        INSTANCE = new AllowAction();
    }
}
