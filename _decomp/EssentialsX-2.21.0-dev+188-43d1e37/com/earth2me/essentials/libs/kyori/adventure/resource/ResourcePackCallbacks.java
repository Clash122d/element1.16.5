// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.kyori.adventure.resource;

import com.earth2me.essentials.libs.kyori.adventure.audience.Audience;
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
