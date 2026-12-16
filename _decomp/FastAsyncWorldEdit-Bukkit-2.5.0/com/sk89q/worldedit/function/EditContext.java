// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function;

import com.google.common.base.Preconditions;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.function.pattern.Pattern;
import javax.annotation.Nullable;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.extent.Extent;

public class EditContext
{
    private Extent destination;
    @Nullable
    private Region region;
    @Nullable
    private Pattern fill;
    @Nullable
    private LocalSession session;
    
    public Extent getDestination() {
        return this.destination;
    }
    
    public void setDestination(final Extent destination) {
        Preconditions.checkNotNull((Object)destination, (Object)"destination");
        this.destination = destination;
    }
    
    @Nullable
    public Region getRegion() {
        return this.region;
    }
    
    public void setRegion(@Nullable final Region region) {
        this.region = region;
    }
    
    @Nullable
    public Pattern getFill() {
        return this.fill;
    }
    
    public void setFill(@Nullable final Pattern fill) {
        this.fill = fill;
    }
    
    @Nullable
    public LocalSession getSession() {
        return this.session;
    }
    
    public void setSession(@Nullable final LocalSession session) {
        this.session = session;
    }
}
