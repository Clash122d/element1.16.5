// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.scheduler.threadlock;

import me.lucko.helper.terminable.Terminable;

public interface ServerThreadLock extends Terminable
{
    default ServerThreadLock obtain() {
        return new ServerThreadLockImpl();
    }
    
    void close();
}
