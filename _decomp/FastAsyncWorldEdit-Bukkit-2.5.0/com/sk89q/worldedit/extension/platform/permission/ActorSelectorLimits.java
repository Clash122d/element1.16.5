// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extension.platform.permission;

import com.sk89q.worldedit.WorldEdit;
import java.util.Optional;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.LocalConfiguration;
import com.sk89q.worldedit.regions.selector.limit.SelectorLimits;

public class ActorSelectorLimits implements SelectorLimits
{
    private final LocalConfiguration configuration;
    private final Actor actor;
    
    public ActorSelectorLimits(final LocalConfiguration configuration, final Actor actor) {
        Preconditions.checkNotNull((Object)configuration);
        Preconditions.checkNotNull((Object)actor);
        this.configuration = configuration;
        this.actor = actor;
    }
    
    @Override
    public Optional<Integer> getPolygonVertexLimit() {
        int limit;
        if (this.actor.hasPermission("worldedit.limit.unrestricted") || this.configuration.maxPolygonalPoints < 0) {
            limit = this.configuration.defaultMaxPolygonalPoints;
        }
        else if (this.configuration.defaultMaxPolygonalPoints < 0) {
            limit = this.configuration.maxPolygonalPoints;
        }
        else {
            limit = Math.min(this.configuration.defaultMaxPolygonalPoints, this.configuration.maxPolygonalPoints);
        }
        if (limit > 0) {
            return Optional.of(limit);
        }
        return Optional.empty();
    }
    
    @Override
    public Optional<Integer> getPolyhedronVertexLimit() {
        int limit;
        if (this.actor.hasPermission("worldedit.limit.unrestricted") || this.configuration.maxPolyhedronPoints < 0) {
            limit = this.configuration.defaultMaxPolyhedronPoints;
        }
        else if (this.configuration.defaultMaxPolyhedronPoints < 0) {
            limit = this.configuration.maxPolyhedronPoints;
        }
        else {
            limit = Math.min(this.configuration.defaultMaxPolyhedronPoints, this.configuration.maxPolyhedronPoints);
        }
        if (limit > 0) {
            return Optional.of(limit);
        }
        return Optional.empty();
    }
    
    public static ActorSelectorLimits forActor(final Actor actor) {
        return new ActorSelectorLimits(WorldEdit.getInstance().getConfiguration(), actor);
    }
}
