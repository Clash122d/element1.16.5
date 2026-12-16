// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.blacklist.action;

import com.sk89q.worldguard.blacklist.event.BlacklistEvent;

public interface Action
{
    ActionResult apply(final BlacklistEvent p0, final boolean p1, final boolean p2, final boolean p3);
}
