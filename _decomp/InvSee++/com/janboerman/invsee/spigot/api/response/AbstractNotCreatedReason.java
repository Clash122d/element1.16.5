// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api.response;

import java.util.Objects;
import com.janboerman.invsee.spigot.api.target.Target;

public abstract class AbstractNotCreatedReason implements NotCreatedReason
{
    private final Target target;
    
    protected AbstractNotCreatedReason(final Target target) {
        this.target = Objects.requireNonNull(target, "target cannot be null");
    }
    
    public final Target getTarget() {
        return this.target;
    }
}
