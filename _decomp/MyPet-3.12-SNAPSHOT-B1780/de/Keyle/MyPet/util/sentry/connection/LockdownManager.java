// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.connection;

import java.util.concurrent.TimeUnit;
import de.Keyle.MyPet.util.sentry.time.SystemClock;
import de.Keyle.MyPet.util.sentry.time.Clock;
import java.util.Date;

public class LockdownManager
{
    public static final long DEFAULT_MAX_LOCKDOWN_TIME;
    public static final long DEFAULT_BASE_LOCKDOWN_TIME;
    private long maxLockdownTime;
    private long baseLockdownTime;
    private long lockdownTime;
    private Date lockdownStartTime;
    private final Clock clock;
    
    public LockdownManager() {
        this(new SystemClock());
    }
    
    public LockdownManager(final Clock clock) {
        this.maxLockdownTime = LockdownManager.DEFAULT_MAX_LOCKDOWN_TIME;
        this.baseLockdownTime = LockdownManager.DEFAULT_BASE_LOCKDOWN_TIME;
        this.lockdownTime = 0L;
        this.lockdownStartTime = null;
        this.clock = clock;
    }
    
    public synchronized boolean isLockedDown() {
        return this.lockdownStartTime != null && this.clock.millis() - this.lockdownStartTime.getTime() < this.lockdownTime;
    }
    
    public synchronized void unlock() {
        this.lockdownTime = 0L;
        this.lockdownStartTime = null;
    }
    
    public synchronized boolean lockdown(final ConnectionException connectionException) {
        if (this.isLockedDown()) {
            return false;
        }
        if (connectionException != null && connectionException.getRecommendedLockdownTime() != null) {
            this.lockdownTime = connectionException.getRecommendedLockdownTime();
        }
        else if (this.lockdownTime != 0L) {
            this.lockdownTime *= 2L;
        }
        else {
            this.lockdownTime = this.baseLockdownTime;
        }
        this.lockdownTime = Math.min(this.maxLockdownTime, this.lockdownTime);
        this.lockdownStartTime = this.clock.date();
        return true;
    }
    
    public synchronized void setBaseLockdownTime(final long baseLockdownTime) {
        this.baseLockdownTime = baseLockdownTime;
    }
    
    public synchronized void setMaxLockdownTime(final long maxLockdownTime) {
        this.maxLockdownTime = maxLockdownTime;
    }
    
    long getLockdownTime() {
        return this.lockdownTime;
    }
    
    static {
        DEFAULT_MAX_LOCKDOWN_TIME = TimeUnit.MINUTES.toMillis(5L);
        DEFAULT_BASE_LOCKDOWN_TIME = TimeUnit.SECONDS.toMillis(1L);
    }
}
