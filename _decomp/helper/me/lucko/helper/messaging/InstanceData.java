// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.messaging;

import java.util.Set;
import javax.annotation.Nonnull;

public interface InstanceData
{
    @Nonnull
    String getId();
    
    @Nonnull
    Set<String> getGroups();
}
