// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.connections.responses.mineskin;

import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;

@SuppressFBWarnings({ "UWF_UNWRITTEN_FIELD", "URF_UNREAD_FIELD" })
public class MineSkinErrorResponse
{
    private String errorCode;
    private String error;
    
    public String getErrorCode() {
        return this.errorCode;
    }
    
    public String getError() {
        return this.error;
    }
}
