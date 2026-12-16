// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.platform;

import java.time.Instant;
import java.util.Collection;
import java.util.UUID;
import java.util.Set;

public interface Platform
{
    Type getType();
    
    Set<UUID> getUniqueConnections();
    
    Collection<String> getKnownPermissions();
    
    Instant getStartTime();
    
    public enum Type
    {
        BUKKIT("Bukkit"), 
        BUNGEECORD("BungeeCord"), 
        SPONGE("Sponge"), 
        NUKKIT("Nukkit"), 
        VELOCITY("Velocity"), 
        FABRIC("Fabric"), 
        NEOFORGE("NeoForge"), 
        FORGE("Forge"), 
        STANDALONE("Standalone");
        
        private final String friendlyName;
        
        private Type(final String friendlyName) {
            this.friendlyName = friendlyName;
        }
        
        public String getFriendlyName() {
            return this.friendlyName;
        }
    }
}
