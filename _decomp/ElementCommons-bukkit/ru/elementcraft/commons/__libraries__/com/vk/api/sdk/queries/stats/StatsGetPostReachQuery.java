// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.stats;

import java.util.Arrays;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.Utils;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.stats.responses.GetPostReachResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class StatsGetPostReachQuery extends AbstractQueryBuilder<StatsGetPostReachQuery, List<GetPostReachResponse>>
{
    public StatsGetPostReachQuery(final VkApiClient client, final UserActor actor, final Long ownerId, final Long... postIds) {
        super(client, "stats.getPostReach", Utils.buildParametrizedType(List.class, GetPostReachResponse.class));
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
        this.postIds(postIds);
    }
    
    public StatsGetPostReachQuery(final VkApiClient client, final UserActor actor, final Long ownerId, final List<Long> postIds) {
        super(client, "stats.getPostReach", Utils.buildParametrizedType(List.class, GetPostReachResponse.class));
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
        this.postIds(postIds);
    }
    
    public StatsGetPostReachQuery(final VkApiClient client, final UserActor actor) {
        super(client, "stats.getPostReach", Utils.buildParametrizedType(List.class, GetPostReachResponse.class));
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public StatsGetPostReachQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<StatsGetPostReachQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("post_ids")
    public StatsGetPostReachQuery postIds(final Long... value) {
        return ((AbstractQueryBuilder<StatsGetPostReachQuery, R>)this).unsafeParam("post_ids", value);
    }
    
    @ApiParam("post_ids")
    public StatsGetPostReachQuery postIds(final List<Long> value) {
        return ((AbstractQueryBuilder<StatsGetPostReachQuery, R>)this).unsafeParam("post_ids", value);
    }
    
    @Override
    protected StatsGetPostReachQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("post_ids", "owner_id", "access_token");
    }
}
