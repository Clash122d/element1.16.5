// 
// Decompiled by Procyon v0.6.0
// 

package dev.norska.uar.perms;

import java.util.HashMap;

public class UARPermHandler
{
    private final HashMap<UARPerm, String> permMap;
    
    public UARPermHandler() {
        this.permMap = new HashMap<UARPerm, String>();
    }
    
    public void loadPerms() {
        this.permMap.put(UARPerm.ADMIN, "uar.admin");
        this.permMap.put(UARPerm.ADMIN_RELOAD, "uar.admin.reload");
        this.permMap.put(UARPerm.ADMIN_VERSION, "uar.admin.version");
        this.permMap.put(UARPerm.ADMIN_NOW, "uar.admin.now");
        this.permMap.put(UARPerm.ADMIN_DELAY, "uar.admin.delay");
        this.permMap.put(UARPerm.ADMIN_STOP, "uar.admin.stop");
        this.permMap.put(UARPerm.ADMIN_DEBUG, "uar.admin.debug");
        this.permMap.put(UARPerm.ADMIN_DEBUGINFO, "uar.admin.debuginfo");
        this.permMap.put(UARPerm.STAFF_NOTIFY_DELAY, "uar.staff.notifydelay");
    }
    
    public HashMap<UARPerm, String> getPermMap() {
        return this.permMap;
    }
}
