// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_19_3to1_19_4.storage;

import com.viaversion.viaversion.api.connection.StorableObject;

public class PlayerVehicleTracker implements StorableObject
{
    private int vehicleId;
    
    public PlayerVehicleTracker() {
        this.vehicleId = -1;
    }
    
    public int getVehicleId() {
        return this.vehicleId;
    }
    
    public void setVehicleId(final int vehicleId) {
        this.vehicleId = vehicleId;
    }
}
