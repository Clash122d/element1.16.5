// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.commands.base;

import us.ajg0702.leaderboards.libs.kyori.adventure.audience.Audience;
import us.ajg0702.leaderboards.commands.base.utils.Handle;

public abstract class CommandSender implements Handle, Audience
{
    public abstract boolean hasPermission(final String p0);
    
    public abstract boolean isPlayer();
    
    @Override
    public boolean equals(final Object o) {
        return o instanceof CommandSender && this.getHandle().equals(((CommandSender)o).getHandle());
    }
}
