// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.actions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.stats.StatsTrackVisitorQuery;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.stats.StatsGetPostReachQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiMethod;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.stats.StatsGetQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractAction;

public class Stats extends AbstractAction
{
    public Stats(final VkApiClient client) {
        super(client);
    }
    
    @ApiMethod("stats.get")
    public StatsGetQuery get(final UserActor actor) {
        return new StatsGetQuery(this.getClient(), actor);
    }
    
    @ApiMethod("stats.getPostReach")
    public StatsGetPostReachQuery getPostReach(final UserActor actor, final Long ownerId, final Long... postIds) {
        return new StatsGetPostReachQuery(this.getClient(), actor, ownerId, postIds);
    }
    
    @ApiMethod("stats.getPostReach")
    public StatsGetPostReachQuery getPostReach(final UserActor actor, final Long ownerId, final List<Long> postIds) {
        return new StatsGetPostReachQuery(this.getClient(), actor, ownerId, postIds);
    }
    
    @ApiMethod("stats.getPostReach")
    public StatsGetPostReachQuery getPostReach(final UserActor actor) {
        return new StatsGetPostReachQuery(this.getClient(), actor);
    }
    
    @ApiMethod("stats.trackVisitor")
    public StatsTrackVisitorQuery trackVisitor(final UserActor actor) {
        return new StatsTrackVisitorQuery(this.getClient(), actor);
    }
}
