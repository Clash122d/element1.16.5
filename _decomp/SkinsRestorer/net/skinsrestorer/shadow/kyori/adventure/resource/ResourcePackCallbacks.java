// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.kyori.adventure.resource;

import net.skinsrestorer.shadow.kyori.adventure.audience.Audience;
import java.util.UUID;

final class ResourcePackCallbacks
{
    static final ResourcePackCallback NO_OP;
    
    private ResourcePackCallbacks() {
    }
    
    static {
        NO_OP = ((uuid, status, audience) -> {});
    }
}
