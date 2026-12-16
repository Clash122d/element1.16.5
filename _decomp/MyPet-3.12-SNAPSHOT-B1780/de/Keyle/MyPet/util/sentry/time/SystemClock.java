// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.time;

import java.util.Date;

public class SystemClock implements Clock
{
    @Override
    public long millis() {
        return System.currentTimeMillis();
    }
    
    @Override
    public Date date() {
        return new Date();
    }
}
