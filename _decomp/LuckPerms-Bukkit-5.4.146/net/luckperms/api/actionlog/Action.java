// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.actionlog;

import java.util.Optional;
import java.util.UUID;
import java.time.Instant;
import net.luckperms.api.LuckPermsProvider;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.NonExtendable
public interface Action extends Comparable<Action>
{
    default Builder builder() {
        return LuckPermsProvider.get().getActionLogger().actionBuilder();
    }
    
    Instant getTimestamp();
    
    Source getSource();
    
    Target getTarget();
    
    String getDescription();
    
    public interface Builder
    {
        Builder timestamp(final Instant p0);
        
        Builder source(final UUID p0);
        
        Builder sourceName(final String p0);
        
        Builder targetType(final Target.Type p0);
        
        Builder target(final UUID p0);
        
        Builder targetName(final String p0);
        
        Builder description(final String p0);
        
        Action build();
    }
    
    @ApiStatus.NonExtendable
    public interface Target
    {
        Optional<UUID> getUniqueId();
        
        String getName();
        
        Type getType();
        
        public enum Type
        {
            USER, 
            GROUP, 
            TRACK;
        }
    }
    
    @ApiStatus.NonExtendable
    public interface Source
    {
        UUID getUniqueId();
        
        String getName();
    }
}
