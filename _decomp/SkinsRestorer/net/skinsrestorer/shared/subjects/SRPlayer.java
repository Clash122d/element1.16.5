// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.subjects;

import java.util.UUID;

public interface SRPlayer extends SRCommandSender
{
     <P> P getAs(final Class<P> playerClass);
    
    UUID getUniqueId();
    
    String getName();
    
    boolean canSee(final SRPlayer player);
}
