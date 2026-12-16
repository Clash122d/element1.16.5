// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.connections.responses.profile;

import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;

@SuppressFBWarnings({ "UWF_UNWRITTEN_FIELD", "URF_UNREAD_FIELD" })
public class MineToolsProfileResponse
{
    Raw raw;
    
    public Raw getRaw() {
        return this.raw;
    }
    
    public static class Raw
    {
        String id;
        String name;
        PropertyResponse[] properties;
        String status;
        
        public String getId() {
            return this.id;
        }
        
        public String getName() {
            return this.name;
        }
        
        public PropertyResponse[] getProperties() {
            return this.properties;
        }
        
        public String getStatus() {
            return this.status;
        }
    }
}
