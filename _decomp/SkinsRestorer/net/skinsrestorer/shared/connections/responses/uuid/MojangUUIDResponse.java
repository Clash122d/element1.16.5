// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.connections.responses.uuid;

import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;

@SuppressFBWarnings({ "UWF_UNWRITTEN_FIELD", "URF_UNREAD_FIELD" })
public class MojangUUIDResponse
{
    private String name;
    private String id;
    private String error;
    private String errorMessage;
    
    public String getName() {
        return this.name;
    }
    
    public String getId() {
        return this.id;
    }
    
    public String getError() {
        return this.error;
    }
    
    public String getErrorMessage() {
        return this.errorMessage;
    }
}
