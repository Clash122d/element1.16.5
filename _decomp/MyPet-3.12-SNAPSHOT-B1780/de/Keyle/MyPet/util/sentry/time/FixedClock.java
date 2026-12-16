// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.time;

import java.util.concurrent.TimeUnit;
import java.util.Date;

public class FixedClock implements Clock
{
    private Date date;
    
    public FixedClock(final Date date) {
        this.date = date;
    }
    
    @Override
    public long millis() {
        return this.date.getTime();
    }
    
    @Override
    public Date date() {
        return this.date;
    }
    
    public void setDate(final Date date) {
        this.date = date;
    }
    
    public void tick(final long duration, final TimeUnit unit) {
        this.date = new Date(this.date.getTime() + unit.toMillis(duration));
    }
}
