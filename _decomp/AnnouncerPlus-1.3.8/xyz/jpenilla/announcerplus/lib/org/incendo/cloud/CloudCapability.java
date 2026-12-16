// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud;

import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public interface CloudCapability
{
    String toString();
    
    @API(status = API.Status.STABLE)
    public enum StandardCapabilities implements CloudCapability
    {
        ROOT_COMMAND_DELETION;
        
        @Override
        public String toString() {
            return this.name();
        }
    }
    
    @API(status = API.Status.STABLE)
    public static final class CloudCapabilityMissingException extends RuntimeException
    {
        public CloudCapabilityMissingException(final CloudCapability capability) {
            super(String.format("Missing capability '%s'", capability));
        }
    }
}
