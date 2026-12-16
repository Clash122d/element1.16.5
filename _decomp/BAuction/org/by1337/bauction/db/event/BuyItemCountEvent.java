// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.db.event;

import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import org.by1337.bauction.db.kernel.SellItem;
import org.by1337.bauction.db.kernel.User;

public class BuyItemCountEvent implements Validatable
{
    private boolean valid;
    private String reason;
    private final User user;
    private final SellItem sellItem;
    private final int count;
    
    public BuyItemCountEvent(@NotNull final User user, @NotNull final SellItem sellItem, final int count) {
        this.reason = null;
        this.user = user;
        this.sellItem = sellItem;
        this.count = count;
    }
    
    @Override
    public boolean isValid() {
        return this.valid;
    }
    
    @Override
    public void setValid(final boolean flag) {
        this.valid = flag;
    }
    
    @Nullable
    @Override
    public String getReason() {
        return this.reason;
    }
    
    @Override
    public void setReason(final String msg) {
        this.reason = msg;
    }
    
    @NotNull
    public User getUser() {
        return this.user;
    }
    
    public int getCount() {
        return this.count;
    }
    
    @NotNull
    public SellItem getSellItem() {
        return this.sellItem;
    }
}
