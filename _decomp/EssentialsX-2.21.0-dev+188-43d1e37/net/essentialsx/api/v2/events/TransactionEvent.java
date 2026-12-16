// 
// Decompiled by Procyon v0.6.0
// 

package net.essentialsx.api.v2.events;

import org.bukkit.Bukkit;
import java.math.BigDecimal;
import net.ess3.api.IUser;
import com.earth2me.essentials.CommandSource;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class TransactionEvent extends Event
{
    private static final HandlerList handlers;
    private final CommandSource requester;
    private final IUser target;
    private final BigDecimal amount;
    
    public TransactionEvent(final CommandSource requester, final IUser target, final BigDecimal amount) {
        super(!Bukkit.isPrimaryThread());
        this.requester = requester;
        this.target = target;
        this.amount = amount;
    }
    
    public CommandSource getRequester() {
        return this.requester;
    }
    
    public IUser getTarget() {
        return this.target;
    }
    
    public BigDecimal getAmount() {
        return this.amount;
    }
    
    public HandlerList getHandlers() {
        return TransactionEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return TransactionEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
