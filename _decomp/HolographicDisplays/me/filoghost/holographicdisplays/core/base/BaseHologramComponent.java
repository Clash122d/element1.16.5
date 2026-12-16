// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.base;

import me.filoghost.holographicdisplays.plugin.lib.fcommons.Preconditions;
import org.jetbrains.annotations.MustBeInvokedByOverriders;

public abstract class BaseHologramComponent
{
    private boolean deleted;
    
    public final boolean isDeleted() {
        return this.deleted;
    }
    
    @MustBeInvokedByOverriders
    public void setDeleted() {
        this.deleted = true;
    }
    
    protected final void checkNotDeleted() {
        Preconditions.checkState(!this.deleted, "not usable after being deleted");
    }
    
    @Override
    public final boolean equals(final Object obj) {
        return super.equals(obj);
    }
    
    @Override
    public final int hashCode() {
        return super.hashCode();
    }
}
