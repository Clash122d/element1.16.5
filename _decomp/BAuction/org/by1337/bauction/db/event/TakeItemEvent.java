// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.db.event;

import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import org.by1337.bauction.db.kernel.SellItem;
import org.by1337.bauction.db.kernel.User;

public class TakeItemEvent implements Validatable
{
    private boolean valid;
    private String reason;
    private final User user;
    private final SellItem sellItem;
    
    public TakeItemEvent(@NotNull final User user, @NotNull final SellItem sellItem) {
        this.reason = null;
        this.user = user;
        this.sellItem = sellItem;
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
    
    @NotNull
    public SellItem getSellItem() {
        return this.sellItem;
    }
}
