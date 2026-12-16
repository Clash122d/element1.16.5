// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.ActionBar;

import net.Zrips.CMILib.Version.Schedulers.CMITask;

public class repeatingActionBar
{
    private CMITask scheduler;
    private Long until;
    
    public repeatingActionBar() {
        this.scheduler = null;
        this.until = 0L;
    }
    
    public CMITask getScheduler() {
        return this.scheduler;
    }
    
    public void cancel() {
        if (this.scheduler != null) {
            this.scheduler.cancel();
        }
    }
    
    public void setScheduler(final CMITask cmiTask) {
        this.scheduler = cmiTask;
    }
    
    public Long getUntil() {
        return this.until;
    }
    
    public void setUntil(final Long until) {
        this.until = until;
    }
}
