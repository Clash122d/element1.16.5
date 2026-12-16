// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.api.events;

import org.bukkit.Bukkit;
import net.ess3.api.IUser;
import org.bukkit.event.Cancellable;

public abstract class StatusChangeEvent extends StateChangeEvent implements Cancellable
{
    private final boolean newValue;
    
    public StatusChangeEvent(final IUser affected, final IUser controller, final boolean value) {
        this(!Bukkit.getServer().isPrimaryThread(), affected, controller, value);
    }
    
    public StatusChangeEvent(final boolean isAsync, final IUser affected, final IUser controller, final boolean value) {
        super(isAsync, affected, controller);
        this.newValue = value;
    }
    
    public boolean getValue() {
        return this.newValue;
    }
}
