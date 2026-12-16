// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.api.events;

import com.google.common.base.Preconditions;
import org.bukkit.Bukkit;
import java.math.BigDecimal;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class UserBalanceUpdateEvent extends Event
{
    private static final HandlerList handlers;
    private final Player player;
    private final BigDecimal originalBalance;
    private final Cause cause;
    private BigDecimal balance;
    
    @Deprecated
    public UserBalanceUpdateEvent(final Player player, final BigDecimal originalBalance, final BigDecimal balance) {
        this(player, originalBalance, balance, Cause.UNKNOWN);
    }
    
    public UserBalanceUpdateEvent(final Player player, final BigDecimal originalBalance, final BigDecimal balance, final Cause cause) {
        super(!Bukkit.getServer().isPrimaryThread());
        this.player = player;
        this.originalBalance = originalBalance;
        this.balance = balance;
        this.cause = cause;
    }
    
    public static HandlerList getHandlerList() {
        return UserBalanceUpdateEvent.handlers;
    }
    
    public HandlerList getHandlers() {
        return UserBalanceUpdateEvent.handlers;
    }
    
    public Player getPlayer() {
        return this.player;
    }
    
    public BigDecimal getNewBalance() {
        return this.balance;
    }
    
    public void setNewBalance(final BigDecimal newBalance) {
        Preconditions.checkNotNull((Object)newBalance, (Object)"newBalance cannot be null.");
        this.balance = newBalance;
    }
    
    public BigDecimal getOldBalance() {
        return this.originalBalance;
    }
    
    public Cause getCause() {
        return this.cause;
    }
    
    static {
        handlers = new HandlerList();
    }
    
    public enum Cause
    {
        COMMAND_ECO, 
        COMMAND_PAY, 
        COMMAND_SELL, 
        API, 
        SPECIAL, 
        UNKNOWN;
    }
}
