// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.api.event;

import java.math.BigDecimal;

public class NonPlayerAccountEvent extends AccountEvent
{
    public NonPlayerAccountEvent(final String account, final BigDecimal balance, final BigDecimal amount, final Boolean isadd, final String method) {
        super(account, balance, amount, isadd, method);
    }
}
