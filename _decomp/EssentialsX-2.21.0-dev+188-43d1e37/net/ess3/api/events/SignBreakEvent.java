// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.api.events;

import net.ess3.api.IUser;
import com.earth2me.essentials.signs.EssentialsSign;
import org.bukkit.event.HandlerList;

public class SignBreakEvent extends SignEvent
{
    private static final HandlerList handlers;
    
    public SignBreakEvent(final EssentialsSign.ISign sign, final EssentialsSign essSign, final IUser user) {
        super(sign, essSign, user);
    }
    
    public HandlerList getHandlers() {
        return SignBreakEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return SignBreakEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
