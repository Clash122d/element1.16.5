// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.connections.responses.mineskin;

import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;

@SuppressFBWarnings({ "UWF_UNWRITTEN_FIELD", "URF_UNREAD_FIELD" })
public class MineSkinErrorDelayResponse
{
    private String error;
    private Integer nextRequest;
    private Integer delay;
    
    public String getError() {
        return this.error;
    }
    
    public Integer getNextRequest() {
        return this.nextRequest;
    }
    
    public Integer getDelay() {
        return this.delay;
    }
}
