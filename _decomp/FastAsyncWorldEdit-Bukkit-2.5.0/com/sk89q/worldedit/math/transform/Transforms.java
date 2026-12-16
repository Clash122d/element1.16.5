// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.math.transform;

import com.google.common.base.Preconditions;
import com.sk89q.worldedit.util.Location;

public final class Transforms
{
    private Transforms() {
    }
    
    public static Location transform(final Location location, final Transform transform) {
        Preconditions.checkNotNull((Object)location);
        Preconditions.checkNotNull((Object)transform);
        return new Location(location.getExtent(), transform.apply(location.toVector()), location.getDirection());
    }
}
