// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.api.event;

import org.jetbrains.annotations.NotNull;
import java.math.BigDecimal;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class AccountEvent extends Event
{
    private static final HandlerList HANDLERS;
    private final String account;
    private final BigDecimal balance;
    private final BigDecimal amount;
    private final Boolean isadd;
    private final String method;
    
    public AccountEvent(final String account, final BigDecimal balance, final BigDecimal amount, final Boolean isadd, final String method) {
        this.account = account;
        this.balance = balance;
        this.amount = amount;
        this.isadd = isadd;
        this.method = method;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return AccountEvent.HANDLERS;
    }
    
    public static HandlerList getHandlerList() {
        return AccountEvent.HANDLERS;
    }
    
    public String getaccountname() {
        return this.account;
    }
    
    public BigDecimal getbalance() {
        return this.balance;
    }
    
    public BigDecimal getamount() {
        return this.amount;
    }
    
    public Boolean getisadd() {
        return this.isadd;
    }
    
    public String getmethod() {
        return this.method;
    }
    
    static {
        HANDLERS = new HandlerList();
    }
}
