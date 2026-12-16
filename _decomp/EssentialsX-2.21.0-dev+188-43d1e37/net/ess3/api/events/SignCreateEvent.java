// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.api.events;

import net.ess3.api.IUser;
import com.earth2me.essentials.signs.EssentialsSign;
import org.bukkit.event.HandlerList;

public class SignCreateEvent extends SignEvent
{
    private static final HandlerList handlers;
    
    public SignCreateEvent(final EssentialsSign.ISign sign, final EssentialsSign essSign, final IUser user) {
        super(sign, essSign, user);
    }
    
    public HandlerList getHandlers() {
        return SignCreateEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return SignCreateEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
