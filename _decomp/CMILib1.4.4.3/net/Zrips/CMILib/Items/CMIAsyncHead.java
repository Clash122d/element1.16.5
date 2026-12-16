// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Items;

import org.bukkit.inventory.ItemStack;

public class CMIAsyncHead
{
    private boolean head;
    private boolean force;
    private boolean ignoreCached;
    
    public CMIAsyncHead() {
        this.head = false;
        this.force = false;
        this.ignoreCached = false;
    }
    
    public void afterAsyncUpdate(final ItemStack item) {
    }
    
    public boolean isAsyncHead() {
        return this.head;
    }
    
    public void setAsyncHead(final boolean head) {
        this.head = head;
    }
    
    public boolean isForce() {
        return this.force;
    }
    
    public void setForce(final boolean force) {
        this.force = force;
    }
    
    public boolean isIgnoreCached() {
        return this.ignoreCached;
    }
    
    public void setIgnoreCached(final boolean ignoreCached) {
        this.ignoreCached = ignoreCached;
    }
}
