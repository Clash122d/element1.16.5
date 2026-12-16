// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.actionlog.filter;

import java.util.UUID;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Internal
public interface ActionFilterFactory
{
    ActionFilter any();
    
    ActionFilter source(final UUID p0);
    
    ActionFilter user(final UUID p0);
    
    ActionFilter group(final String p0);
    
    ActionFilter track(final String p0);
    
    ActionFilter search(final String p0);
}
