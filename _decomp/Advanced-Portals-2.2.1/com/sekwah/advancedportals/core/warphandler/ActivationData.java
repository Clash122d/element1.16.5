// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.warphandler;

import java.util.HashMap;
import java.util.Map;
import com.sekwah.advancedportals.core.serializeddata.PlayerLocation;

public class ActivationData
{
    private boolean warpAllowed;
    private WarpedStatus warpStatus;
    private PlayerLocation wantedLocation;
    private TriggerType triggerType;
    private Map<String, String> metadata;
    
    public WarpedStatus getWarped() {
        return this.warpStatus;
    }
    
    public ActivationData(final TriggerType triggerType) {
        this.warpAllowed = true;
        this.warpStatus = WarpedStatus.NOTACTIVATED;
        this.metadata = new HashMap<String, String>();
        this.triggerType = triggerType;
    }
    
    public void setWarpStatus(final WarpedStatus warped) {
        if (this.warpStatus == WarpedStatus.WARPED || (this.warpStatus == WarpedStatus.ACTIVATED && warped != WarpedStatus.WARPED)) {
            return;
        }
        this.warpStatus = warped;
    }
    
    public TriggerType getTriggerType() {
        return this.triggerType;
    }
    
    public String getMetadata(final String key) {
        return this.metadata.get(key);
    }
    
    public void setMetadata(final String key, final String value) {
        this.metadata.put(key, value);
    }
    
    public void setWarpStatusAbsolute(final WarpedStatus warped) {
        this.warpStatus = warped;
    }
    
    public boolean getAllowed() {
        return this.warpAllowed;
    }
    
    public void setAllowed(final boolean allowed) {
        this.warpAllowed = allowed;
    }
    
    public boolean hasActivated() {
        return this.warpStatus != WarpedStatus.NOTACTIVATED;
    }
    
    public enum WarpedStatus
    {
        WARPED, 
        ACTIVATED, 
        NOTACTIVATED;
    }
}
