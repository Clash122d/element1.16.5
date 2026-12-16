// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.api.event;

import java.math.BigDecimal;
import java.util.UUID;
import org.bukkit.event.HandlerList;

public class PlayerAccountEvent extends AccountEvent
{
    private static final HandlerList HANDLERS;
    private final UUID u;
    private final String reason;
    
    public PlayerAccountEvent(final UUID u, final String account, final BigDecimal balance, final BigDecimal amount, final Boolean isadd, final String reason, final String method) {
        super(account, balance, amount, isadd, method);
        this.u = u;
        this.reason = reason;
    }
    
    public UUID getUniqueId() {
        return this.u;
    }
    
    public String getreason() {
        return this.reason;
    }
    
    static {
        HANDLERS = new HandlerList();
    }
}
