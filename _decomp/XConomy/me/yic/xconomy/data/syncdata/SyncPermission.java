// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.data.syncdata;

import me.yic.xconomy.info.PermissionINFO;
import me.yic.xconomy.info.SyncType;
import java.util.UUID;

public class SyncPermission extends SyncData
{
    private final int type;
    private final Boolean value;
    
    public SyncPermission(final UUID uuid, final int type, final Boolean value) {
        super(SyncType.PERMISSION, uuid);
        this.type = type;
        this.value = value;
    }
    
    public int getType() {
        return this.type;
    }
    
    public Boolean getValue() {
        return this.value;
    }
    
    @Override
    public void SyncStart() {
        if (this.getType() == 1) {
            if (this.getUniqueId() == null) {
                PermissionINFO.globalpayment = this.getValue();
            }
            else {
                PermissionINFO.setPaymentPermission(this.getUniqueId(), this.getValue());
            }
        }
        else {
            PermissionINFO.setRPaymentPermission(this.getUniqueId(), this.getValue());
        }
    }
}
