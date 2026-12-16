// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.api.events;

import net.ess3.api.IUser;
import com.earth2me.essentials.signs.EssentialsSign;
import org.bukkit.event.HandlerList;

public class SignInteractEvent extends SignEvent
{
    private static final HandlerList handlers;
    
    public SignInteractEvent(final EssentialsSign.ISign sign, final EssentialsSign essSign, final IUser user) {
        super(sign, essSign, user);
    }
    
    public HandlerList getHandlers() {
        return SignInteractEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return SignInteractEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
