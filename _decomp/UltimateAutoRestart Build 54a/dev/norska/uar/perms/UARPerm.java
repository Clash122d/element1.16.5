// 
// Decompiled by Procyon v0.6.0
// 

package dev.norska.uar.perms;

public enum UARPerm
{
    ADMIN("ADMIN", 0), 
    ADMIN_RELOAD("ADMIN_RELOAD", 1), 
    ADMIN_VERSION("ADMIN_VERSION", 2), 
    ADMIN_NOW("ADMIN_NOW", 3), 
    ADMIN_DELAY("ADMIN_DELAY", 4), 
    ADMIN_STOP("ADMIN_STOP", 5), 
    ADMIN_DEBUG("ADMIN_DEBUG", 6), 
    ADMIN_DEBUGINFO("ADMIN_DEBUGINFO", 7), 
    STAFF_NOTIFY_DELAY("STAFF_NOTIFY_DELAY", 8);
    
    private UARPerm(final String name, final int ordinal) {
    }
}
